package l23;

import java.util.Collection;

/* loaded from: classes8.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f295344d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f295345e;

    public n(di5.l lVar, o oVar) {
        this.f295344d = lVar;
        this.f295345e = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.f295345e;
        this.f295344d.invoke(ph5.n0.r0((Collection) oVar.o().invoke(), ph5.b0.c(oVar.t().c(oVar.s()))));
    }
}
