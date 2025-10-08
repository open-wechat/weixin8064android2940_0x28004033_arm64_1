package com.tencent.mm.mm7zip.impl;

import com.tencent.mm.mm7zip.ArchiveFormat;
import com.tencent.mm.mm7zip.IInArchive;
import com.tencent.mm.mm7zip.IOutArchive;
import com.tencent.mm.mm7zip.IOutCreateCallback;
import com.tencent.mm.mm7zip.IOutItemBase;
import com.tencent.mm.mm7zip.ISequentialOutStream;
import com.tencent.mm.mm7zip.SevenZipException;
import java.io.PrintStream;

/* loaded from: classes11.dex */
public class OutArchiveImpl<T extends IOutItemBase> implements IOutArchive<T> {
    private ArchiveFormat archiveFormat;
    private boolean closed;
    private Boolean headerEncryption;
    private IInArchive inArchive;
    private long jbindingSession;
    private long sevenZipArchiveInstance;
    private boolean trace;
    private PrintStream tracePrintStream;
    private int compressionLevel = -1;
    private int threadCount = -1;

    private void doUpdateItems(ISequentialOutStream iSequentialOutStream, int i16, IOutCreateCallback<?> iOutCreateCallback) throws SevenZipException {
        applyFeatures();
        nativeUpdateItems(iSequentialOutStream, i16, iOutCreateCallback);
    }

    private void ensureOpened() throws SevenZipException {
        if (this.closed) {
            throw new SevenZipException("OutArchive closed");
        }
        IInArchive iInArchive = this.inArchive;
        if (iInArchive != null) {
            ((InArchiveImpl) iInArchive).ensureOpened();
        }
    }

    private native void nativeClose();

    private native void nativeUpdateItems(ISequentialOutStream iSequentialOutStream, int i16, Object obj);

    private final void traceMessage(String str) {
        if (this.trace) {
            PrintStream printStream = this.tracePrintStream;
            if (printStream == null) {
                System.out.println(str);
            } else {
                printStream.println(str);
            }
        }
    }

    public void applyFeatures() throws SevenZipException {
        ensureOpened();
        int i16 = this.compressionLevel;
        if (i16 != -1) {
            nativeSetLevel(i16);
        }
        Boolean bool = this.headerEncryption;
        if (bool != null) {
            nativeSetHeaderEncryption(bool.booleanValue());
        }
        int i17 = this.threadCount;
        if (i17 >= 0) {
            nativeSetMultithreading(i17);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        if (this.inArchive != null) {
            return;
        }
        nativeClose();
    }

    @Override // com.tencent.mm.mm7zip.IOutCreateArchive
    public void createArchive(ISequentialOutStream iSequentialOutStream, int i16, IOutCreateCallback<? extends T> iOutCreateCallback) throws SevenZipException {
        ensureOpened();
        doUpdateItems(iSequentialOutStream, i16, iOutCreateCallback);
    }

    public void featureSetHeaderEncryption(boolean z16) {
        this.headerEncryption = Boolean.valueOf(z16);
    }

    public void featureSetLevel(int i16) {
        this.compressionLevel = i16;
    }

    public void featureSetThreadCount(int i16) {
        this.threadCount = i16;
    }

    @Override // com.tencent.mm.mm7zip.IOutCreateArchive, com.tencent.mm.mm7zip.IOutUpdateArchive
    public ArchiveFormat getArchiveFormat() {
        return this.archiveFormat;
    }

    @Override // com.tencent.mm.mm7zip.IOutUpdateArchive
    public IInArchive getConnectedInArchive() {
        return this.inArchive;
    }

    @Override // com.tencent.mm.mm7zip.IOutArchiveBase
    public PrintStream getTracePrintStream() {
        return this.tracePrintStream;
    }

    @Override // com.tencent.mm.mm7zip.IOutArchiveBase
    public boolean isTrace() {
        return this.trace;
    }

    public native void nativeSetHeaderEncryption(boolean z16);

    public native void nativeSetLevel(int i16);

    public native void nativeSetMultithreading(int i16);

    public native void nativeSetSolidSpec(String str);

    public void setArchiveFormat(ArchiveFormat archiveFormat) {
        this.archiveFormat = archiveFormat;
    }

    public void setInArchive(IInArchive iInArchive) {
        this.inArchive = iInArchive;
    }

    @Override // com.tencent.mm.mm7zip.IOutArchiveBase
    public void setTrace(boolean z16) {
        this.trace = z16;
    }

    @Override // com.tencent.mm.mm7zip.IOutArchiveBase
    public void setTracePrintStream(PrintStream printStream) {
        this.tracePrintStream = printStream;
    }

    @Override // com.tencent.mm.mm7zip.IOutUpdateArchive
    public void updateItems(ISequentialOutStream iSequentialOutStream, int i16, IOutCreateCallback<T> iOutCreateCallback) throws SevenZipException {
        ensureOpened();
        doUpdateItems(iSequentialOutStream, i16, iOutCreateCallback);
    }
}
