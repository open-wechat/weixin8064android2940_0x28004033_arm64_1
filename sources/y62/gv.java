package y62;

import android.content.Context;
import wq4.mu1;

/* loaded from: classes.dex */
public final class gv implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ mu1 f430768a;

    /* renamed from: b */
    public final /* synthetic */ String f430769b;

    /* renamed from: c */
    public final /* synthetic */ iv f430770c;

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.h0 f430771d;

    /* renamed from: e */
    public final /* synthetic */ Context f430772e;

    public gv(mu1 mu1Var, String str, iv ivVar, kotlin.jvm.internal.h0 h0Var, Context context) {
        this.f430768a = mu1Var;
        this.f430769b = str;
        this.f430770c = ivVar;
        this.f430771d = h0Var;
        this.f430772e = context;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC, yc2.i4.E, "2", null, 4, null);
            mu1 mu1Var = this.f430768a;
            String str2 = mu1Var != null ? mu1Var.f405163d : null;
            if (mu1Var != null) {
                String str3 = this.f430769b;
                if (!(str3 == null || str3.length() == 0)) {
                    if (!(str2 == null || str2.length() == 0)) {
                        iv ivVar = this.f430770c;
                        ld2.u.p(ivVar, null, null, new fv(this.f430772e, ivVar, str2, this.f430771d, this.f430768a, null), 3, null);
                    }
                }
            }
        } else {
            com.tencent.mm.ui.widget.dialog.g0 g0Var = (com.tencent.mm.ui.widget.dialog.g0) this.f430771d.f292782d;
            if (g0Var != null) {
                g0Var.dismiss();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f430770c.f430932m, "showAlertDialog click bOk:" + z16, null);
    }
}
