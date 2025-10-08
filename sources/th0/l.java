package th0;

import java.util.List;
import oh5.f0;
import ph5.b0;
import ph5.p0;
import wm4.l0;
import wm4.q0;

/* loaded from: classes3.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f364391d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ oh5.l f364392e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f364393f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f364394g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(q qVar, oh5.l lVar, di5.a aVar, di5.a aVar2) {
        super(0);
        this.f364391d = qVar;
        this.f364392e = lVar;
        this.f364393f = aVar;
        this.f364394g = aVar2;
    }

    @Override // di5.a
    public Object invoke() {
        q0 q0Var = this.f364391d.L1;
        oh5.l lVar = this.f364392e;
        List listC = lVar != null ? b0.c(lVar) : p0.f327427d;
        l0 l0Var = (l0) q0Var;
        l0Var.getClass();
        l0Var.c(listC, this.f364393f, this.f364394g);
        return f0.f319900a;
    }
}
