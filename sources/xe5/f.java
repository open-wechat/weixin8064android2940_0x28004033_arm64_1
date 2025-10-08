package xe5;

import android.content.Context;
import com.tencent.tinker.loader.TinkerRuntimeException;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.ShareResPatchInfo;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes11.dex */
public abstract class f extends c {
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v9 */
    public static boolean c(Context context, String str, File file, File file2, File file3, ShareResPatchInfo shareResPatchInfo, int i16, boolean z16) throws IOException {
        ZipFile zipFile;
        InputStream inputStream;
        InputStream inputStream2;
        InputStream inputStream3;
        InputStream inputStream4;
        File file4 = file2;
        ShareResPatchInfo shareResPatchInfo2 = shareResPatchInfo;
        long jCurrentTimeMillis = System.currentTimeMillis();
        af5.b bVarC = af5.b.c(context);
        ZipFile zipFile2 = null;
        try {
            zipFile = new ZipFile(str);
            try {
                ZipEntry entry = zipFile.getEntry(ShareConstants.RES_ARSC);
                File file5 = new File(file, ShareConstants.RES_ARSC);
                ?? r122 = 0;
                if (entry == null) {
                    try {
                        ShareTinkerLog.w("Tinker.ResDiffPatchInternal", "resources apk entry is null. path:resources.arsc", new Object[0]);
                        bVarC.f2947e.a(file3, file5, ShareConstants.RES_ARSC, i16);
                        return false;
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } else {
                    String strValueOf = String.valueOf(entry.getCrc());
                    if (!strValueOf.equals(shareResPatchInfo2.arscBaseCrc)) {
                        ShareTinkerLog.e("Tinker.ResDiffPatchInternal", "resources.arsc's crc is not equal, expect crc: %s, got crc: %s", shareResPatchInfo2.arscBaseCrc, strValueOf);
                        bVarC.f2947e.a(file3, file5, ShareConstants.RES_ARSC, i16);
                        SharePatchFileUtil.closeZip(zipFile);
                        SharePatchFileUtil.closeZip(null);
                        return false;
                    }
                    if (shareResPatchInfo2.largeModRes.isEmpty() && shareResPatchInfo2.storeRes.isEmpty()) {
                        ShareTinkerLog.i("Tinker.ResDiffPatchInternal", "no large modify or store resources, just return", new Object[0]);
                        SharePatchFileUtil.closeZip(zipFile);
                        SharePatchFileUtil.closeZip(null);
                        return true;
                    }
                    ZipFile zipFile3 = new ZipFile(file3);
                    try {
                        for (String str2 : shareResPatchInfo2.storeRes.keySet()) {
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            File file6 = new File(file4, str2);
                            SharePatchFileUtil.ensureFileDirectory(file6);
                            ZipEntry entry2 = zipFile3.getEntry(str2);
                            if (entry2 == null) {
                                ShareTinkerLog.w("Tinker.ResDiffPatchInternal", "store patch entry is null. path:" + str2, new Object[0]);
                                bVarC.f2947e.a(file3, file6, str2, i16);
                                SharePatchFileUtil.closeZip(zipFile);
                                SharePatchFileUtil.closeZip(zipFile3);
                                return false;
                            }
                            c.a(zipFile3, entry2, file6, null, false);
                            if (entry2.getSize() != file6.length()) {
                                ShareTinkerLog.w("Tinker.ResDiffPatchInternal", "resource meta file size mismatch, type:%s, name: %s, patch size: %d, file size; %d", ShareTinkerInternals.getTypeString(i16), str2, Long.valueOf(entry2.getSize()), Long.valueOf(file6.length()));
                                bVarC.f2947e.d(file3, c.b(i16));
                                SharePatchFileUtil.closeZip(zipFile);
                                SharePatchFileUtil.closeZip(zipFile3);
                                return false;
                            }
                            shareResPatchInfo2.storeRes.put(str2, file6);
                            ShareTinkerLog.w("Tinker.ResDiffPatchInternal", "success recover store file:%s, file size:%d, use time:%d", file6.getPath(), Long.valueOf(file6.length()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
                        }
                        Iterator<String> it = shareResPatchInfo2.largeModRes.iterator();
                        while (it.hasNext()) {
                            String next = it.next();
                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                            ShareResPatchInfo.LargeModeInfo largeModeInfo = shareResPatchInfo2.largeModMap.get(next);
                            if (largeModeInfo == null) {
                                Object[] objArr = new Object[2];
                                objArr[r122] = ShareTinkerInternals.getTypeString(i16);
                                objArr[1] = next;
                                ShareTinkerLog.w("Tinker.ResDiffPatchInternal", "resource not found largeModeInfo, type:%s, name: %s", objArr);
                                bVarC.f2947e.d(file3, c.b(i16));
                                SharePatchFileUtil.closeZip(zipFile);
                                SharePatchFileUtil.closeZip(zipFile3);
                                return r122;
                            }
                            File file7 = new File(file4, next);
                            largeModeInfo.file = file7;
                            SharePatchFileUtil.ensureFileDirectory(file7);
                            if (SharePatchFileUtil.checkIfMd5Valid(largeModeInfo.f202161md5)) {
                                ZipEntry entry3 = zipFile3.getEntry(next);
                                if (entry3 == null) {
                                    ShareTinkerLog.w("Tinker.ResDiffPatchInternal", "large mod patch entry is null. path:" + next, new Object[0]);
                                    bVarC.f2947e.a(file3, largeModeInfo.file, next, i16);
                                } else {
                                    ZipEntry entry4 = zipFile.getEntry(next);
                                    if (entry4 == null) {
                                        ShareTinkerLog.w("Tinker.ResDiffPatchInternal", "resources apk entry is null. path:" + next, new Object[0]);
                                        bVarC.f2947e.a(file3, largeModeInfo.file, next, i16);
                                    } else {
                                        try {
                                            inputStream2 = zipFile.getInputStream(entry4);
                                        } catch (Throwable th7) {
                                            th = th7;
                                            inputStream = null;
                                        }
                                        try {
                                            inputStream4 = zipFile3.getInputStream(entry3);
                                        } catch (Throwable th8) {
                                            th = th8;
                                            inputStream = inputStream2;
                                            inputStream2 = inputStream;
                                            inputStream3 = null;
                                            se5.a.a(inputStream2);
                                            se5.a.a(inputStream3);
                                            throw th;
                                        }
                                        try {
                                            Iterator<String> it5 = it;
                                            ((af5.b.c(context).f2949g == null || !z16) ? new ue5.b() : af5.b.c(context).f2949g).a(inputStream2, inputStream4, largeModeInfo.file);
                                            se5.a.a(inputStream2);
                                            se5.a.a(inputStream4);
                                            if (SharePatchFileUtil.verifyFileMd5(largeModeInfo.file, largeModeInfo.f202161md5)) {
                                                ShareTinkerLog.w("Tinker.ResDiffPatchInternal", "success recover large modify file:%s, file size:%d, use time:%d", largeModeInfo.file.getPath(), Long.valueOf(largeModeInfo.file.length()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis3));
                                                file4 = file2;
                                                shareResPatchInfo2 = shareResPatchInfo;
                                                it = it5;
                                                r122 = 0;
                                            } else {
                                                ShareTinkerLog.w("Tinker.ResDiffPatchInternal", "Failed to recover large modify file:%s", largeModeInfo.file.getPath());
                                                SharePatchFileUtil.safeDeleteFile(largeModeInfo.file);
                                                bVarC.f2947e.a(file3, largeModeInfo.file, next, i16);
                                            }
                                        } catch (Throwable th9) {
                                            th = th9;
                                            inputStream3 = inputStream4;
                                            se5.a.a(inputStream2);
                                            se5.a.a(inputStream3);
                                            throw th;
                                        }
                                    }
                                }
                            } else {
                                ShareTinkerLog.w("Tinker.ResDiffPatchInternal", "resource meta file md5 mismatch, type:%s, name: %s, md5: %s", ShareTinkerInternals.getTypeString(i16), next, largeModeInfo.f202161md5);
                                bVarC.f2947e.d(file3, c.b(i16));
                            }
                            SharePatchFileUtil.closeZip(zipFile);
                            SharePatchFileUtil.closeZip(zipFile3);
                            return false;
                        }
                        ShareTinkerLog.w("Tinker.ResDiffPatchInternal", "success recover all large modify and store resources use time:%d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        SharePatchFileUtil.closeZip(zipFile);
                        SharePatchFileUtil.closeZip(zipFile3);
                        return true;
                    } catch (Throwable th10) {
                        th = th10;
                        zipFile2 = zipFile3;
                    }
                }
            } catch (Throwable th11) {
                th = th11;
                zipFile2 = null;
            }
        } catch (Throwable th12) {
            th = th12;
            zipFile2 = null;
            zipFile = null;
        }
        try {
            throw new TinkerRuntimeException("patch " + ShareTinkerInternals.getTypeString(i16) + " extract failed (" + th.getMessage() + ").", th);
        } finally {
            SharePatchFileUtil.closeZip(zipFile);
            SharePatchFileUtil.closeZip(zipFile2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0354  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean d(af5.b r20, com.tencent.tinker.loader.shareutil.ShareSecurityCheck r21, android.content.Context r22, java.lang.String r23, java.io.File r24, boolean r25, ze5.a r26) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 965
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xe5.f.d(af5.b, com.tencent.tinker.loader.shareutil.ShareSecurityCheck, android.content.Context, java.lang.String, java.io.File, boolean, ze5.a):boolean");
    }
}
