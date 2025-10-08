package xe5;

import com.tencent.tinker.loader.TinkerRuntimeException;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.tinker.loader.shareutil.ShareDexDiffPatchInfo;
import com.tencent.tinker.loader.shareutil.ShareElfFile;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/* loaded from: classes11.dex */
public abstract class e extends c {

    /* renamed from: a, reason: collision with root package name */
    public static final ArrayList f422949a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f422950b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f422951c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f422952d = ShareTinkerInternals.isVmArt();

    public static boolean c(String str) {
        HashMap map = f422951c;
        map.clear();
        ArrayList arrayList = f422950b;
        boolean z16 = false;
        if (!arrayList.isEmpty() && f422952d) {
            Iterator it = arrayList.iterator();
            ShareDexDiffPatchInfo shareDexDiffPatchInfo = null;
            File file = null;
            while (it.hasNext()) {
                ShareDexDiffPatchInfo shareDexDiffPatchInfo2 = (ShareDexDiffPatchInfo) it.next();
                File file2 = new File(str + shareDexDiffPatchInfo2.realName);
                if (ShareConstants.CLASS_N_PATTERN.matcher(file2.getName()).matches()) {
                    map.put(shareDexDiffPatchInfo2, file2);
                }
                if (shareDexDiffPatchInfo2.rawName.startsWith(ShareConstants.TEST_DEX_NAME)) {
                    shareDexDiffPatchInfo = shareDexDiffPatchInfo2;
                    file = file2;
                }
            }
            if (shareDexDiffPatchInfo != null) {
                map.put(ShareTinkerInternals.changeTestDexToClassN(shareDexDiffPatchInfo, map.size() + 1), file);
            }
            File file3 = new File(str, ShareConstants.CLASS_N_APK_NAME);
            if (file3.exists()) {
                Iterator it5 = map.keySet().iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        z16 = true;
                        break;
                    }
                    ShareDexDiffPatchInfo shareDexDiffPatchInfo3 = (ShareDexDiffPatchInfo) it5.next();
                    if (!SharePatchFileUtil.verifyDexFileMd5(file3, shareDexDiffPatchInfo3.rawName, shareDexDiffPatchInfo3.destMd5InArt)) {
                        ShareTinkerLog.e("Tinker.DexDiffPatchInternal", "verify dex file md5 error, entry name; %s, file len: %d", shareDexDiffPatchInfo3.rawName, Long.valueOf(file3.length()));
                        break;
                    }
                }
                if (!z16) {
                    SharePatchFileUtil.safeDeleteFile(file3);
                }
            }
            if (z16) {
                Iterator it6 = map.values().iterator();
                while (it6.hasNext()) {
                    SharePatchFileUtil.safeDeleteFile((File) it6.next());
                }
            }
        }
        return z16;
    }

    public static boolean d(ZipFile zipFile, ZipEntry zipEntry, File file, ShareDexDiffPatchInfo shareDexDiffPatchInfo) throws Throwable {
        ZipOutputStream zipOutputStream;
        BufferedInputStream bufferedInputStream;
        String str = f422952d ? shareDexDiffPatchInfo.destMd5InArt : shareDexDiffPatchInfo.destMd5InDvm;
        String str2 = shareDexDiffPatchInfo.rawName;
        boolean z16 = shareDexDiffPatchInfo.isJarMode;
        if (!SharePatchFileUtil.isRawDexFile(str2) || !z16) {
            return c.a(zipFile, zipEntry, file, str, true);
        }
        int i16 = 0;
        boolean zVerifyDexFileMd5 = false;
        while (i16 < 2 && !zVerifyDexFileMd5) {
            i16++;
            ShareTinkerLog.i("Tinker.DexDiffPatchInternal", "try Extracting " + file.getPath(), new Object[0]);
            BufferedInputStream bufferedInputStream2 = null;
            try {
                if (file.exists()) {
                    file.delete();
                }
                zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
                try {
                    if (ShareTinkerInternals.isNewerOrEqualThanVersion(33, true)) {
                        file.setReadOnly();
                    }
                    bufferedInputStream = new BufferedInputStream(zipFile.getInputStream(zipEntry));
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
                zipOutputStream = null;
            }
            try {
                byte[] bArr = new byte[4096];
                zipOutputStream.putNextEntry(new ZipEntry(ShareConstants.DEX_IN_JAR));
                for (int i17 = bufferedInputStream.read(bArr); i17 != -1; i17 = bufferedInputStream.read(bArr)) {
                    zipOutputStream.write(bArr, 0, i17);
                }
                zipOutputStream.closeEntry();
                se5.a.a(bufferedInputStream);
                se5.a.a(zipOutputStream);
                zVerifyDexFileMd5 = SharePatchFileUtil.verifyDexFileMd5(file, str);
                ShareTinkerLog.i("Tinker.DexDiffPatchInternal", "isExtractionSuccessful: %b", Boolean.valueOf(zVerifyDexFileMd5));
                if (!zVerifyDexFileMd5 && (!file.delete() || file.exists())) {
                    ShareTinkerLog.e("Tinker.DexDiffPatchInternal", "Failed to delete corrupted dex " + file.getPath(), new Object[0]);
                }
            } catch (Throwable th8) {
                th = th8;
                bufferedInputStream2 = bufferedInputStream;
                se5.a.a(bufferedInputStream2);
                se5.a.a(zipOutputStream);
                throw th;
            }
        }
        return zVerifyDexFileMd5;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01bd A[PHI: r15
  0x01bd: PHI (r15v2 java.io.File) = (r15v1 java.io.File), (r15v3 java.io.File) binds: [B:102:0x0184, B:156:0x01bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean e(android.content.Context r16, java.io.File r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xe5.e.e(android.content.Context, java.io.File, java.lang.String):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.io.InputStream, java.lang.Object, java.util.zip.ZipInputStream] */
    /* JADX WARN: Type inference failed for: r5v15, types: [oe5.a] */
    /* JADX WARN: Type inference failed for: r5v16, types: [oe5.a] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.OutputStream, java.lang.Object, java.util.zip.ZipOutputStream] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.BufferedOutputStream, java.io.OutputStream, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v8, types: [oe5.a] */
    public static void f(ZipFile zipFile, ZipFile zipFile2, ZipEntry zipEntry, ZipEntry zipEntry2, ShareDexDiffPatchInfo shareDexDiffPatchInfo, File file) throws Throwable {
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2;
        ?? zipOutputStream;
        ZipEntry nextEntry;
        BufferedInputStream bufferedInputStream3 = null;
        try {
            BufferedInputStream bufferedInputStream4 = new BufferedInputStream(zipFile.getInputStream(zipEntry));
            if (zipEntry2 != null) {
                try {
                    bufferedInputStream2 = new BufferedInputStream(zipFile2.getInputStream(zipEntry2));
                } catch (Throwable th6) {
                    th = th6;
                    bufferedInputStream = null;
                    bufferedInputStream3 = bufferedInputStream4;
                    se5.a.a(bufferedInputStream3);
                    se5.a.a(bufferedInputStream);
                    throw th;
                }
            } else {
                bufferedInputStream2 = null;
            }
            try {
                if (ShareTinkerInternals.isNewerOrEqualThanVersion(33, true)) {
                    file.setReadOnly();
                }
                boolean zIsRawDexFile = SharePatchFileUtil.isRawDexFile(shareDexDiffPatchInfo.rawName);
                if (!zIsRawDexFile || shareDexDiffPatchInfo.isJarMode) {
                    try {
                        if (file.exists()) {
                            file.delete();
                        }
                        zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
                    } catch (Throwable th7) {
                        th = th7;
                    }
                    try {
                        zipOutputStream.putNextEntry(new ZipEntry(ShareConstants.DEX_IN_JAR));
                        if (zIsRawDexFile) {
                            new oe5.a(bufferedInputStream4, bufferedInputStream2).a(zipOutputStream);
                        } else {
                            try {
                                ?? zipInputStream = new ZipInputStream(bufferedInputStream4);
                                do {
                                    try {
                                        nextEntry = zipInputStream.getNextEntry();
                                        if (nextEntry == null) {
                                            break;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        bufferedInputStream3 = zipInputStream;
                                        se5.a.a(bufferedInputStream3);
                                        throw th;
                                    }
                                } while (!ShareConstants.DEX_IN_JAR.equals(nextEntry.getName()));
                                if (nextEntry == null) {
                                    throw new TinkerRuntimeException("can't recognize zip dex format file:" + file.getAbsolutePath());
                                }
                                new oe5.a(zipInputStream, bufferedInputStream2).a(zipOutputStream);
                                se5.a.a(zipInputStream);
                            } catch (Throwable th9) {
                                th = th9;
                            }
                        }
                        zipOutputStream.closeEntry();
                        se5.a.a(zipOutputStream);
                    } catch (Throwable th10) {
                        th = th10;
                        bufferedInputStream3 = zipOutputStream;
                        se5.a.a(bufferedInputStream3);
                        throw th;
                    }
                } else {
                    ?? aVar = new oe5.a(bufferedInputStream4, bufferedInputStream2);
                    try {
                        ?? bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                        try {
                            aVar.a(bufferedOutputStream);
                            se5.a.a(bufferedOutputStream);
                        } catch (Throwable th11) {
                            th = th11;
                            bufferedInputStream3 = bufferedOutputStream;
                            se5.a.a(bufferedInputStream3);
                            throw th;
                        }
                    } catch (Throwable th12) {
                        th = th12;
                    }
                }
                se5.a.a(bufferedInputStream4);
                se5.a.a(bufferedInputStream2);
            } catch (Throwable th13) {
                bufferedInputStream3 = bufferedInputStream4;
                bufferedInputStream = bufferedInputStream2;
                th = th13;
                se5.a.a(bufferedInputStream3);
                se5.a.a(bufferedInputStream);
                throw th;
            }
        } catch (Throwable th14) {
            th = th14;
            bufferedInputStream = null;
        }
    }

    public static boolean g(File file, af5.b bVar) throws InterruptedException {
        boolean z16;
        ArrayList arrayList = f422949a;
        if (arrayList.isEmpty()) {
            return true;
        }
        ArrayList arrayList2 = f422950b;
        int size = arrayList2.size() * 30;
        if (size > 120) {
            size = 120;
        }
        ShareTinkerLog.i("Tinker.DexDiffPatchInternal", "raw dex count: %d, dex opt dex count: %d, final wait times: %d", Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), Integer.valueOf(size));
        int i16 = 0;
        while (i16 < size) {
            i16++;
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z16 = true;
                    break;
                }
                File file2 = (File) it.next();
                if (!SharePatchFileUtil.isLegalFile(file2) && !SharePatchFileUtil.shouldAcceptEvenIfIllegal(file2)) {
                    ShareTinkerLog.e("Tinker.DexDiffPatchInternal", "parallel dex optimizer file %s is not exist, just wait %d times", file2.getName(), Integer.valueOf(i16));
                    z16 = false;
                    break;
                }
            }
            if (!z16) {
                try {
                    Thread.sleep(10000L);
                } catch (InterruptedException e16) {
                    ShareTinkerLog.e("Tinker.DexDiffPatchInternal", "thread sleep InterruptedException e:" + e16, new Object[0]);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            File file3 = (File) it5.next();
            ShareTinkerLog.i("Tinker.DexDiffPatchInternal", "check dex optimizer file exist: %s, size %d", file3.getPath(), Long.valueOf(file3.length()));
            if (!SharePatchFileUtil.isLegalFile(file3) && !SharePatchFileUtil.shouldAcceptEvenIfIllegal(file3)) {
                ShareTinkerLog.e("Tinker.DexDiffPatchInternal", "final parallel dex optimizer file %s is not exist, return false", file3.getName());
                arrayList3.add(file3);
            }
        }
        if (!arrayList3.isEmpty()) {
            bVar.f2947e.b(file, arrayList3, new TinkerRuntimeException(ShareConstants.CHECK_DEX_OAT_EXIST_FAIL));
            return false;
        }
        Iterator it6 = arrayList.iterator();
        Throwable th6 = null;
        while (it6.hasNext()) {
            File file4 = (File) it6.next();
            if (!SharePatchFileUtil.shouldAcceptEvenIfIllegal(file4)) {
                ShareTinkerLog.i("Tinker.DexDiffPatchInternal", "check dex optimizer file format: %s, size %d", file4.getName(), Long.valueOf(file4.length()));
                try {
                    if (ShareElfFile.getFileTypeByMagic(file4) == 1) {
                        try {
                            se5.a.a(new ShareElfFile(file4));
                        } catch (Throwable th7) {
                            th6 = th7;
                            ShareTinkerLog.e("Tinker.DexDiffPatchInternal", "final parallel dex optimizer file %s is not elf format, return false", file4.getName());
                            arrayList3.add(file4);
                        }
                    }
                } catch (IOException unused) {
                }
            }
        }
        if (arrayList3.isEmpty()) {
            return true;
        }
        bVar.f2947e.b(file, arrayList3, th6 == null ? new TinkerRuntimeException(ShareConstants.CHECK_DEX_OAT_FORMAT_FAIL) : new TinkerRuntimeException(ShareConstants.CHECK_DEX_OAT_FORMAT_FAIL, th6));
        return false;
    }
}
