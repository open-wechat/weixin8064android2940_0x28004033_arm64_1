package le3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.tinker.entry.ApplicationLike;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.SharePatchInfo;
import java.io.File;

/* loaded from: classes11.dex */
public class v extends f0 {
    @Override // le3.f0
    public boolean a(Object obj) {
        return ke3.b.a("\u00e9\u00ad\u00ba\u00ba\u00bb\u00af\u00a5\u00b0\u009a\u00b6\u00a6\u00b4\u00a2\u00aa\u00e7").equals(((c0) obj).f297983b);
    }

    @Override // le3.f0
    public void b(Object obj) {
        c0 c0Var = (c0) obj;
        ApplicationLike applicationLike = com.tencent.mm.app.z.f51270a;
        if (!af5.c.c(applicationLike)) {
            m2.e(d0.f297984d, "No patch.", null);
            return;
        }
        try {
            File patchDirectory = SharePatchFileUtil.getPatchDirectory(applicationLike.getApplication());
            File file = new File(patchDirectory, SharePatchFileUtil.getPatchVersionDirectory(SharePatchInfo.readAndCheckPropertyWithLock(SharePatchFileUtil.getPatchInfoFile(patchDirectory.getAbsolutePath()), SharePatchFileUtil.getPatchInfoLockFile(patchDirectory.getAbsolutePath())).newVersion));
            r6 r6VarE = d0.e();
            b.b(new r6(file.getAbsolutePath()), r6VarE, null, null);
            d0.a(c0Var.f297982a, r6VarE.o(), true);
        } catch (Throwable th6) {
            m2.n(d0.f297984d, th6, "Explained by code.", new Object[0]);
        }
    }
}
