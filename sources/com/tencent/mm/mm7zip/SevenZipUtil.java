package com.tencent.mm.mm7zip;

import com.tencent.mm.mm7zip.impl.RandomAccessFileInStream;
import com.tencent.mm.mm7zip.simple.ISimpleInArchiveItem;
import com.tencent.mm.mm7zip.util.FileOps;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class SevenZipUtil {

    public static class ExtractCallback implements IArchiveExtractCallback {
        private final String extractPath;
        private final IInArchive inArchive;
        private boolean hasFail = false;
        private List<String> paths = new ArrayList();

        public ExtractCallback(IInArchive iInArchive, String str) {
            this.inArchive = iInArchive;
            if (!str.endsWith("/") && !str.endsWith("\\")) {
                str = str + File.separator;
            }
            this.extractPath = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ int lambda$getStream$0(int i16, byte[] bArr) throws Throwable {
            FileOutputStream fileOutputStream;
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    File file = new File(this.extractPath + this.inArchive.getStringProperty(i16, PropID.PATH));
                    if (!this.paths.contains(file.getAbsolutePath())) {
                        FileOps.deleteFile(file.getAbsolutePath());
                    }
                    this.paths.add(file.getAbsolutePath());
                    FileOps.makeSureExist(file.getAbsolutePath(), false);
                    fileOutputStream = new FileOutputStream(file, true);
                } catch (IOException unused) {
                } catch (Throwable th6) {
                    th = th6;
                }
                try {
                    fileOutputStream.write(bArr);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                } catch (IOException unused2) {
                    fileOutputStream2 = fileOutputStream;
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.flush();
                        fileOutputStream2.close();
                    }
                    return bArr.length;
                } catch (Throwable th7) {
                    fileOutputStream2 = fileOutputStream;
                    th = th7;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.flush();
                            fileOutputStream2.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused4) {
            }
            return bArr.length;
        }

        @Override // com.tencent.mm.mm7zip.IArchiveExtractCallback
        public ISequentialOutStream getStream(final int i16, ExtractAskMode extractAskMode) {
            return new ISequentialOutStream() { // from class: com.tencent.mm.mm7zip.SevenZipUtil$ExtractCallback$$a
                @Override // com.tencent.mm.mm7zip.ISequentialOutStream
                public final int write(byte[] bArr) {
                    return this.f66252d.lambda$getStream$0(i16, bArr);
                }
            };
        }

        public boolean hasFail() {
            return this.hasFail;
        }

        @Override // com.tencent.mm.mm7zip.IArchiveExtractCallback
        public void prepareOperation(ExtractAskMode extractAskMode) {
        }

        @Override // com.tencent.mm.mm7zip.IProgress
        public void setCompleted(long j16) {
        }

        @Override // com.tencent.mm.mm7zip.IArchiveExtractCallback
        public void setOperationResult(ExtractOperationResult extractOperationResult) {
            if (extractOperationResult != ExtractOperationResult.OK) {
                this.hasFail = true;
            }
        }

        @Override // com.tencent.mm.mm7zip.IProgress
        public void setTotal(long j16) {
        }
    }

    public static int extract(String str, String str2) {
        RandomAccessFile randomAccessFile;
        IInArchive iInArchiveOpenInArchive;
        if (!FileOps.exists(str)) {
            return -1;
        }
        IInArchive iInArchive = null;
        try {
            randomAccessFile = new RandomAccessFile(new File(str), "r");
            try {
                iInArchiveOpenInArchive = SevenZip.openInArchive(null, new RandomAccessFileInStream(randomAccessFile));
            } catch (Throwable th6) {
                th = th6;
            }
            try {
                for (ISimpleInArchiveItem iSimpleInArchiveItem : iInArchiveOpenInArchive.getSimpleInterface().getArchiveItems()) {
                    FileOps.makeSureExist(new File(str2, iSimpleInArchiveItem.getPath()).getAbsolutePath(), iSimpleInArchiveItem.isFolder());
                }
                ExtractCallback extractCallback = new ExtractCallback(iInArchiveOpenInArchive, str2);
                iInArchiveOpenInArchive.extract(null, false, extractCallback);
                int i16 = extractCallback.hasFail() ? -1 : 0;
                iInArchiveOpenInArchive.close();
                randomAccessFile.close();
                return i16;
            } catch (Throwable th7) {
                th = th7;
                iInArchive = iInArchiveOpenInArchive;
                if (iInArchive != null) {
                    iInArchive.close();
                }
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
            randomAccessFile = null;
        }
    }
}
