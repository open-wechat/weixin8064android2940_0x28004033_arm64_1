package e2;

import java.util.Map;

/* loaded from: classes12.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ o1 f218002d;

    /* renamed from: e */
    public final /* synthetic */ Map f218003e;

    /* renamed from: f */
    public final /* synthetic */ int f218004f;

    /* renamed from: g */
    public final /* synthetic */ int f218005g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(o1 o1Var, Map map, int i16, int i17) {
        super(2);
        this.f218002d = o1Var;
        this.f218003e = map;
        this.f218004f = i16;
        this.f218005g = i17;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f218004f | 1;
        c2.a(this.f218002d, this.f218003e, (j1.o) obj, i16, this.f218005g);
        return oh5.f0.f319900a;
    }
}
