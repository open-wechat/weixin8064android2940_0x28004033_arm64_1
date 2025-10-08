package b1;

import j1.d5;
import j1.u2;

/* loaded from: classes6.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d5 f10841d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f10842e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(d5 d5Var, u2 u2Var) {
        super(0);
        this.f10841d = d5Var;
        this.f10842e = u2Var;
    }

    @Override // di5.a
    public Object invoke() {
        z0 z0Var = new z0();
        ((di5.l) this.f10841d.getValue()).invoke(z0Var);
        return new b0(z0Var.f10867a, z0Var.f10868b, (ji5.k) this.f10842e.getValue());
    }
}
