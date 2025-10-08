package m42;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.kk2;

/* loaded from: classes9.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f302396d;

    public u(c0 c0Var) {
        this.f302396d = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c0 c0Var = this.f302396d;
        c0Var.c().f();
        c0Var.e().f();
        c0Var.j().f();
        kk2 kk2VarA = h1.f302308a.a(c0Var.g());
        c0Var.f302249p = kk2VarA.getInteger(2);
        c0Var.f302250q = kk2VarA.getInteger(1);
        c0Var.f302251r = kk2VarA.getInteger(0);
        m2.j(c0Var.m(), "init leftEntrancePath=" + c0Var.f302237d + " rightEntrancePath=" + c0Var.f302238e + " tabKey=" + c0Var.f302239f + " lastExistTime=" + c0Var.f302249p + '(' + c0Var.g() + "),lastClickWithRedDotTime=" + c0Var.f302250q + ",lastRedDotExposeTime=" + c0Var.f302251r + ",clickWithRedDot=" + c0Var.c().d() + ",clickWithoutRedDot=" + c0Var.e().d() + ",redDotExposeSeq=" + c0Var.j().d(), null);
    }
}
