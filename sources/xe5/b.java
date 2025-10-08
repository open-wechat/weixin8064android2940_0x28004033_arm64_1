package xe5;

import android.content.Context;
import com.tencent.tinker.loader.TinkerRuntimeException;
import com.tencent.tinker.loader.shareutil.ShareArkHotDiffPatchInfo;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.ShareSecurityCheck;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.zip.ZipFile;

/* loaded from: classes11.dex */
public abstract class b extends c {

    /* renamed from: a, reason: collision with root package name */
    public static final ArrayList f422944a = new ArrayList();

    public static boolean c(af5.b bVar, ShareSecurityCheck shareSecurityCheck, Context context, String str, File file) throws Throwable {
        ZipFile zipFile;
        String str2;
        String str3 = shareSecurityCheck.getMetaContentMap().get(ShareConstants.ARKHOT_META_FILE);
        if (str3 == null) {
            return true;
        }
        String str4 = str + "/arkHot/";
        ArrayList arrayList = f422944a;
        arrayList.clear();
        ShareArkHotDiffPatchInfo.parseDiffPatchInfo(str3, arrayList);
        af5.b bVarC = af5.b.c(context);
        ZipFile zipFile2 = null;
        try {
            try {
                zipFile = new ZipFile(file);
                try {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ShareArkHotDiffPatchInfo shareArkHotDiffPatchInfo = (ShareArkHotDiffPatchInfo) it.next();
                        String str5 = shareArkHotDiffPatchInfo.path;
                        if (str5.equals("")) {
                            str2 = shareArkHotDiffPatchInfo.name;
                        } else {
                            str2 = str5 + "/" + shareArkHotDiffPatchInfo.name;
                        }
                        String str6 = shareArkHotDiffPatchInfo.patchMd5;
                        if (!SharePatchFileUtil.checkIfMd5Valid(str6)) {
                            bVarC.f2947e.d(file, c.b(8));
                            break;
                        }
                        File file2 = new File(str4 + shareArkHotDiffPatchInfo.name);
                        if (!file2.exists()) {
                            file2.getParentFile().mkdirs();
                        } else if (!str6.equals(SharePatchFileUtil.getMD5(file2))) {
                            file2.delete();
                        }
                        if (!c.a(zipFile, zipFile.getEntry(str2), file2, str6, false)) {
                            bVarC.f2947e.a(file, file2, shareArkHotDiffPatchInfo.name, 8);
                            break;
                        }
                    }
                    SharePatchFileUtil.closeZip(zipFile);
                    return true;
                } catch (IOException e16) {
                    e = e16;
                    zipFile2 = zipFile;
                    throw new TinkerRuntimeException("patch " + ShareTinkerInternals.getTypeString(8) + " extract failed (" + e.getMessage() + ").", e);
                } catch (Throwable th6) {
                    th = th6;
                    SharePatchFileUtil.closeZip(zipFile);
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
                zipFile = zipFile2;
            }
        } catch (IOException e17) {
            e = e17;
        }
    }
}
