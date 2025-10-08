package m42;

import com.tencent.mm.sdk.platformtools.m2;
import nt0.kc;
import wq4.lk2;

/* loaded from: classes9.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f302214d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ lk2 f302215e;

    public a0(c0 c0Var, lk2 lk2Var) {
        this.f302214d = c0Var;
        this.f302215e = lk2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iE = kc.e();
        c0 c0Var = this.f302214d;
        c0Var.f302251r = iE;
        h1.f302308a.b(c0Var.g(), c0Var.f302249p, c0Var.f302251r, c0Var.f302250q);
        if (((Boolean) ((oh5.n) c0Var.f302240g).getValue()).booleanValue()) {
            String strM = c0Var.m();
            StringBuilder sb6 = new StringBuilder("onRedDotExpose $");
            lk2 lk2Var = this.f302215e;
            sb6.append(lk2Var != null ? lk2Var.f404151x : null);
            sb6.append(" add lastRedDotExposeTime=");
            sb6.append(c0Var.f302251r);
            m2.j(strM, sb6.toString(), null);
        }
        a2.a(c0Var.j(), c0Var.f302251r, false, 2, null);
    }
}
