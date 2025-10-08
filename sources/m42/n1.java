package m42;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.kk2;

/* loaded from: classes9.dex */
public final class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f302366d;

    public n1(v1 v1Var) {
        this.f302366d = v1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v1 v1Var = this.f302366d;
        v1Var.a().f();
        v1Var.b().f();
        v1Var.c().f();
        kk2 kk2VarA = h1.f302308a.a(v1Var.f302410i);
        v1Var.f302411j = kk2VarA.getInteger(2);
        v1Var.f302412k = kk2VarA.getInteger(1);
        v1Var.f302413l = kk2VarA.getInteger(0);
        m2.j(v1Var.f302406e, "init lastExistTime=" + v1Var.f302411j + ",lastClickWithRedDotTime=" + v1Var.f302412k + ",lastRedDotExposeTime=" + v1Var.f302413l + ",snsClickWithRedDot=" + v1Var.a().d() + ",snsClickWithoutRedDot=" + v1Var.b().d() + ",snsRedDotExposeSeq=" + v1Var.c().d(), null);
    }
}
