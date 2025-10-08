package xj2;

import org.json.JSONException;

/* loaded from: classes3.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k1 f424261d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(k1 k1Var) {
        super(0);
        this.f424261d = k1Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        k1 k1Var = this.f424261d;
        ek2.b0 b0Var = k1Var.f424166e;
        if (b0Var != null) {
            b0Var.x();
        }
        dk2.j jVar = (dk2.j) k1Var.e(dk2.j.class);
        k1Var.l(5, jVar != null ? jVar.B3() : 0L, true);
        return oh5.f0.f319900a;
    }
}
