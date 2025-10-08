package rq0;

import java.util.HashMap;

/* loaded from: classes6.dex */
public final class z4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f348541d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(c5 c5Var) {
        super(0);
        this.f348541d = c5Var;
    }

    @Override // di5.a
    public Object invoke() {
        c5 c5Var = this.f348541d;
        js0.m7 m7Var = (js0.m7) c5Var.E3().O3();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.e5(m7Var, null), 3, null);
        zp0.v0 v0Var = (zp0.v0) ((oh5.n) c5Var.Q).getValue();
        dq0.f fVar = dq0.f.f215435d;
        HashMap map = new HashMap();
        map.put("KEY_PANEL_ARGS", new zp0.a(fVar, false));
        c5.z4(c5Var, v0Var, map, false, null, 12, null);
        return oh5.f0.f319900a;
    }
}
