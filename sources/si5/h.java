package si5;

import ph5.r0;
import ti5.t0;
import ti5.v0;
import ti5.x1;

/* loaded from: classes14.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f356702d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jk5.c0 f356703e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, jk5.c0 c0Var) {
        super(0);
        this.f356702d = iVar;
        this.f356703e = c0Var;
    }

    @Override // di5.a
    public Object invoke() {
        i iVar = this.f356702d;
        di5.l lVar = iVar.f356710b;
        v0 v0Var = iVar.f356709a;
        wi5.t tVar = new wi5.t((ti5.m) lVar.invoke(v0Var), i.f356707g, t0.f364912h, ti5.h.f364885e, ph5.b0.c(v0Var.h().f()), x1.f364928a, false, this.f356703e);
        tVar.u0(new a(this.f356703e, tVar), r0.f327433d, null);
        return tVar;
    }
}
