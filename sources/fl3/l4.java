package fl3;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerPatchDemoUI;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;
import wq4.c96;

/* loaded from: classes9.dex */
public final class l4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ RepairerPatchDemoUI f231415d;

    /* renamed from: e */
    public final /* synthetic */ c96 f231416e;

    public l4(RepairerPatchDemoUI repairerPatchDemoUI, c96 c96Var) {
        this.f231415d = repairerPatchDemoUI;
        this.f231416e = c96Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        c96 c96Var;
        yj.c cVar;
        RepairerPatchDemoUI repairerPatchDemoUI = this.f231415d;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        repairerPatchDemoUI.getClass();
        String strQ = null;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo;
            kotlin.jvm.internal.o.d(applicationInfo);
            str = applicationInfo.sourceDir;
        } catch (Exception unused) {
            str = null;
        }
        if (str != null) {
            z7 z7VarA = z7.a(str);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
            if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
                yj.b bVarB = yj.b.b(str);
                strQ = (bVarB == null || (cVar = bVarB.f437125b) == null) ? com.tencent.mm.vfs.w6.q(str) : cVar.f437126d;
            }
        }
        c96 c96Var2 = this.f231416e;
        if ((c96Var2 == null || !c96Var2.f396248h.equals(strQ)) && ((c96Var = this.f231416e) == null || c96Var.f396257t != 4)) {
            return;
        }
        c96 c96Var3 = this.f231416e;
        if (c96Var3 != null && c96Var3.f396257t == 4) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f231415d.e, "checkTinkerBoostInstall, HdiffApk, oldApkMd5 is equal?: %s\uff0c dialogInfo.newApkPath = %s, oldApkMd5  = %s.", Boolean.valueOf(wk5.i0.n(c96Var3.f396248h, strQ, true)), this.f231416e.f396245e, strQ);
        }
        if (com.tencent.mm.vfs.w6.k(this.f231416e.f396245e) && yj.b.a(this.f231416e.f396245e)) {
            ((rd5.t0) rd5.t0.f344539d).B(new h4(this.f231415d, this.f231416e));
        } else {
            ((ma4.e) bv4.n0.c(ma4.e.class)).getClass();
            ((rd5.t0) rd5.t0.f344539d).B(new k4(this.f231415d, this.f231416e));
        }
    }
}
