package xe5;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.SystemClock;
import com.tencent.tinker.loader.TinkerRuntimeException;
import com.tencent.tinker.loader.shareutil.ShareBsDiffPatchInfo;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.ShareSecurityCheck;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes11.dex */
public abstract class g extends c {
    public static boolean c(af5.b bVar, ShareSecurityCheck shareSecurityCheck, Context context, String str, File file, boolean z16, ze5.a aVar) throws IOException {
        ZipFile zipFile;
        ZipFile zipFile2;
        ZipFile zipFile3;
        long j16;
        String str2;
        InputStream inputStream;
        InputStream inputStream2;
        InputStream inputStream3;
        boolean z17;
        boolean z18;
        boolean z19 = true;
        if (!ShareTinkerInternals.isTinkerEnabledForNativeLib(bVar.f2952j)) {
            ShareTinkerLog.w("Tinker.BsDiffPatchInternal", "patch recover, library is not enabled", new Object[0]);
            return true;
        }
        String str3 = shareSecurityCheck.getMetaContentMap().get(ShareConstants.SO_META_FILE);
        if (str3 == null) {
            ShareTinkerLog.w("Tinker.BsDiffPatchInternal", "patch recover, library is not contained", new Object[0]);
            return true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String str4 = str + "/lib/";
        ArrayList arrayList = new ArrayList();
        ShareBsDiffPatchInfo.parseDiffPatchInfo(str3, arrayList);
        if (arrayList.isEmpty()) {
            ShareTinkerLog.w("Tinker.BsDiffPatchInternal", "extract patch list is empty! type:%s:", ShareTinkerInternals.getTypeString(5));
        } else {
            File file2 = new File(str4);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            af5.b bVarC = af5.b.c(context);
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            if (applicationInfo != null) {
                try {
                    zipFile2 = new ZipFile(applicationInfo.sourceDir);
                    try {
                        zipFile3 = new ZipFile(file);
                    } catch (Throwable th6) {
                        th = th6;
                        zipFile = null;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    zipFile = null;
                    zipFile2 = null;
                }
                try {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ShareBsDiffPatchInfo shareBsDiffPatchInfo = (ShareBsDiffPatchInfo) it.next();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (shareBsDiffPatchInfo.path.equals("")) {
                            str2 = shareBsDiffPatchInfo.name;
                        } else {
                            str2 = shareBsDiffPatchInfo.path + "/" + shareBsDiffPatchInfo.name;
                        }
                        String str5 = shareBsDiffPatchInfo.f202160md5;
                        if (SharePatchFileUtil.checkIfMd5Valid(str5)) {
                            Iterator it5 = it;
                            StringBuilder sb6 = new StringBuilder();
                            j16 = jElapsedRealtime;
                            sb6.append(shareBsDiffPatchInfo.path);
                            sb6.append("/");
                            sb6.append(shareBsDiffPatchInfo.name);
                            File file3 = new File(str4 + sb6.toString());
                            if (!file3.exists()) {
                                file3.getParentFile().mkdirs();
                            } else if (str5.equals(SharePatchFileUtil.getMD5(file3))) {
                                ShareTinkerLog.w("Tinker.BsDiffPatchInternal", "bsdiff file %s is already exist, and md5 match, just continue", file3.getPath());
                                z17 = false;
                                z18 = true;
                                z19 = z18;
                                it = it5;
                                jElapsedRealtime = j16;
                            } else {
                                ShareTinkerLog.w("Tinker.BsDiffPatchInternal", "have a mismatch corrupted dex " + file3.getPath(), new Object[0]);
                                file3.delete();
                            }
                            String str6 = shareBsDiffPatchInfo.patchMd5;
                            ZipEntry entry = zipFile3.getEntry(str2);
                            if (entry == null) {
                                ShareTinkerLog.w("Tinker.BsDiffPatchInternal", "patch entry is null. path:" + str2, new Object[0]);
                                bVarC.f2947e.a(file, file3, shareBsDiffPatchInfo.name, 5);
                            } else if (str6.equals("0")) {
                                if (!c.a(zipFile3, entry, file3, str5, false)) {
                                    ShareTinkerLog.w("Tinker.BsDiffPatchInternal", "Failed to extract file " + file3.getPath(), new Object[0]);
                                    bVarC.f2947e.a(file, file3, shareBsDiffPatchInfo.name, 5);
                                }
                                z17 = false;
                                z18 = true;
                                z19 = z18;
                                it = it5;
                                jElapsedRealtime = j16;
                            } else if (SharePatchFileUtil.checkIfMd5Valid(str6)) {
                                ZipEntry entry2 = zipFile2.getEntry(str2);
                                if (entry2 == null) {
                                    ShareTinkerLog.w("Tinker.BsDiffPatchInternal", "apk entry is null. path:" + str2, new Object[0]);
                                    bVarC.f2947e.a(file, file3, shareBsDiffPatchInfo.name, 5);
                                } else {
                                    String str7 = shareBsDiffPatchInfo.rawCrc;
                                    String strValueOf = String.valueOf(entry2.getCrc());
                                    if (strValueOf.equals(str7)) {
                                        try {
                                            inputStream3 = zipFile2.getInputStream(entry2);
                                            try {
                                                inputStream = zipFile3.getInputStream(entry);
                                            } catch (Throwable th8) {
                                                th = th8;
                                                inputStream2 = inputStream3;
                                                inputStream = null;
                                            }
                                        } catch (Throwable th9) {
                                            th = th9;
                                            inputStream = null;
                                            inputStream2 = null;
                                        }
                                        try {
                                            ((af5.b.c(context).f2949g == null || !z16) ? new ue5.b() : af5.b.c(context).f2949g).a(inputStream3, inputStream, file3);
                                            se5.a.a(inputStream3);
                                            se5.a.a(inputStream);
                                            if (SharePatchFileUtil.verifyFileMd5(file3, str5)) {
                                                String path = file3.getPath();
                                                z17 = false;
                                                z18 = true;
                                                ShareTinkerLog.w("Tinker.BsDiffPatchInternal", "success recover bsdiff file: %s, use time: %d", path, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                                                z19 = z18;
                                                it = it5;
                                                jElapsedRealtime = j16;
                                            } else {
                                                ShareTinkerLog.w("Tinker.BsDiffPatchInternal", "Failed to recover diff file " + file3.getPath(), new Object[0]);
                                                bVarC.f2947e.a(file, file3, shareBsDiffPatchInfo.name, 5);
                                                SharePatchFileUtil.safeDeleteFile(file3);
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            inputStream2 = inputStream3;
                                            se5.a.a(inputStream2);
                                            se5.a.a(inputStream);
                                            throw th;
                                        }
                                    } else {
                                        ShareTinkerLog.e("Tinker.BsDiffPatchInternal", "apk entry %s crc is not equal, expect crc: %s, got crc: %s", str2, str7, strValueOf);
                                        bVarC.f2947e.a(file, file3, shareBsDiffPatchInfo.name, 5);
                                    }
                                }
                            } else {
                                ShareTinkerLog.w("Tinker.BsDiffPatchInternal", "meta file md5 mismatch, type:%s, name: %s, md5: %s", ShareTinkerInternals.getTypeString(5), shareBsDiffPatchInfo.name, str6);
                                bVarC.f2947e.d(file, c.b(5));
                            }
                        } else {
                            ShareTinkerLog.w("Tinker.BsDiffPatchInternal", "meta file md5 mismatch, type:%s, name: %s, md5: %s", ShareTinkerInternals.getTypeString(5), shareBsDiffPatchInfo.name, shareBsDiffPatchInfo.f202160md5);
                            bVarC.f2947e.d(file, c.b(5));
                            j16 = jElapsedRealtime;
                        }
                        SharePatchFileUtil.closeZip(zipFile2);
                        SharePatchFileUtil.closeZip(zipFile3);
                        z19 = false;
                    }
                    j16 = jElapsedRealtime;
                    SharePatchFileUtil.closeZip(zipFile2);
                    SharePatchFileUtil.closeZip(zipFile3);
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - j16;
                    aVar.getClass();
                    ShareTinkerLog.i("Tinker.BsDiffPatchInternal", "recover lib result:%b, cost:%d", Boolean.valueOf(z19), Long.valueOf(jElapsedRealtime2));
                    return z19;
                } catch (Throwable th11) {
                    th = th11;
                    zipFile = zipFile3;
                    try {
                        throw new TinkerRuntimeException("patch " + ShareTinkerInternals.getTypeString(5) + " extract failed (" + th.getMessage() + ").", th);
                    } catch (Throwable th12) {
                        SharePatchFileUtil.closeZip(zipFile2);
                        SharePatchFileUtil.closeZip(zipFile);
                        throw th12;
                    }
                }
            }
            ShareTinkerLog.w("Tinker.BsDiffPatchInternal", "applicationInfo == null!!!!", new Object[0]);
            z19 = false;
        }
        j16 = jElapsedRealtime;
        long jElapsedRealtime22 = SystemClock.elapsedRealtime() - j16;
        aVar.getClass();
        ShareTinkerLog.i("Tinker.BsDiffPatchInternal", "recover lib result:%b, cost:%d", Boolean.valueOf(z19), Long.valueOf(jElapsedRealtime22));
        return z19;
    }
}
