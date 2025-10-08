package h1;

import java.util.Map;

/* loaded from: classes12.dex */
public final class i2 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ Map f257501d;

    /* renamed from: e */
    public final /* synthetic */ x2 f257502e;

    /* renamed from: f */
    public final /* synthetic */ x0.y1 f257503f;

    /* renamed from: g */
    public final /* synthetic */ boolean f257504g;

    /* renamed from: h */
    public final /* synthetic */ y0.o f257505h;

    /* renamed from: i */
    public final /* synthetic */ boolean f257506i;

    /* renamed from: m */
    public final /* synthetic */ di5.p f257507m;

    /* renamed from: n */
    public final /* synthetic */ float f257508n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(Map map, x2 x2Var, x0.y1 y1Var, boolean z16, y0.o oVar, boolean z17, o1 o1Var, di5.p pVar, float f16) {
        super(3);
        this.f257501d = map;
        this.f257502e = x2Var;
        this.f257503f = y1Var;
        this.f257504g = z16;
        this.f257505h = oVar;
        this.f257506i = z17;
        this.f257507m = pVar;
        this.f257508n = f16;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        v1.t composed = (v1.t) obj;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(composed, "$this$composed");
        j1.y0 y0Var = (j1.y0) ((j1.o) obj2);
        y0Var.U(43594985);
        Map map = this.f257501d;
        if (!(!map.isEmpty())) {
            throw new IllegalArgumentException("You must have at least one anchor.".toString());
        }
        if (!(ph5.n0.O(map.values()).size() == map.size())) {
            throw new IllegalArgumentException("You cannot have two anchors mapped to the same state.".toString());
        }
        i3.f fVar = (i3.f) y0Var.i(androidx.compose.ui.platform.m2.f6320e);
        x2 x2Var = this.f257502e;
        x2Var.getClass();
        if (((Map) ((j1.p4) x2Var.f257884i).getValue()).isEmpty()) {
            Float fA = j2.a(map, x2Var.c());
            if (fA == null) {
                throw new IllegalArgumentException("The initial value must have an associated anchor.".toString());
            }
            ((j1.p4) x2Var.f257880e).setValue(fA);
            ((j1.p4) x2Var.f257882g).setValue(fA);
        }
        Map map2 = this.f257501d;
        x2 x2Var2 = this.f257502e;
        j1.c2.d(map2, x2Var2, new f2(x2Var2, map2, null, fVar, this.f257507m, this.f257508n, null), y0Var, 8);
        v1.p pVar = v1.p.f377778d;
        boolean zBooleanValue = ((Boolean) ((j1.p4) x2Var.f257879d).getValue()).booleanValue();
        x0.n1 state = x2Var.f257891p;
        boolean z16 = this.f257504g;
        y0.o oVar = this.f257505h;
        h2 h2Var = new h2(x2Var, null);
        boolean z17 = this.f257506i;
        x0.y0 y0Var2 = new x0.y0(null);
        kotlin.jvm.internal.o.g(state, "state");
        x0.y1 orientation = this.f257503f;
        kotlin.jvm.internal.o.g(orientation, "orientation");
        v1.t tVarC = x0.m1.c(pVar, new x0.z0(state), x0.a1.f418629d, orientation, z16, oVar, new x0.b1(zBooleanValue), y0Var2, h2Var, z17);
        y0Var.o(false);
        return tVarC;
    }
}
