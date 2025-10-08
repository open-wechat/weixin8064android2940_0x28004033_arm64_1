package m42;

import com.tencent.mm.sdk.platformtools.m2;
import nt0.kc;

/* loaded from: classes9.dex */
public final class t1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f302394d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f302395e;

    public t1(v1 v1Var, String str) {
        this.f302394d = v1Var;
        this.f302395e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iE = kc.e();
        v1 v1Var = this.f302394d;
        v1Var.f302413l = iE;
        h1.f302308a.b(v1Var.f302410i, v1Var.f302411j, iE, v1Var.f302412k);
        if (((Boolean) ((oh5.n) v1Var.f302405d).getValue()).booleanValue()) {
            m2.j(v1Var.f302406e, "onRedDotExpose " + this.f302395e + " add lastRedDotExposeTime=" + v1Var.f302413l, null);
        }
        a2.a(v1Var.c(), v1Var.f302413l, false, 2, null);
    }
}
