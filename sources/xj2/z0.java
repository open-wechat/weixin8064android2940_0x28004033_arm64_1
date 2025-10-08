package xj2;

import org.json.JSONException;

/* loaded from: classes3.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k1 f424264d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(k1 k1Var) {
        super(0);
        this.f424264d = k1Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        k1 k1Var = this.f424264d;
        ek2.b0 b0Var = k1Var.f424166e;
        if (b0Var != null) {
            b0Var.x();
        }
        dk2.j jVar = (dk2.j) k1Var.e(dk2.j.class);
        k1Var.l(6, jVar != null ? jVar.B3() : 0L, true);
        return oh5.f0.f319900a;
    }
}
