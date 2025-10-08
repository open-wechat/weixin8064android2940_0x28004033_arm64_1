package v0;

import java.util.Map;

/* loaded from: classes12.dex */
public final class b4 implements w3 {

    /* renamed from: a, reason: collision with root package name */
    public final Map f377391a;

    /* renamed from: b, reason: collision with root package name */
    public final int f377392b;

    /* renamed from: c, reason: collision with root package name */
    public final int f377393c;

    /* renamed from: d, reason: collision with root package name */
    public v f377394d;

    /* renamed from: e, reason: collision with root package name */
    public v f377395e;

    public b4(Map keyframes, int i16, int i17) {
        kotlin.jvm.internal.o.g(keyframes, "keyframes");
        this.f377391a = keyframes;
        this.f377392b = i16;
        this.f377393c = i17;
    }

    @Override // v0.q3
    public boolean a() {
        return false;
    }

    @Override // v0.q3
    public v b(v initialValue, v targetValue, v initialVelocity) {
        kotlin.jvm.internal.o.g(initialValue, "initialValue");
        kotlin.jvm.internal.o.g(targetValue, "targetValue");
        kotlin.jvm.internal.o.g(initialVelocity, "initialVelocity");
        return e(f(initialValue, targetValue, initialVelocity), initialValue, targetValue, initialVelocity);
    }

    @Override // v0.w3
    public int c() {
        return this.f377393c;
    }

    @Override // v0.w3
    public int d() {
        return this.f377392b;
    }

    @Override // v0.q3
    public v e(long j16, v initialValue, v targetValue, v initialVelocity) {
        kotlin.jvm.internal.o.g(initialValue, "initialValue");
        kotlin.jvm.internal.o.g(targetValue, "targetValue");
        kotlin.jvm.internal.o.g(initialVelocity, "initialVelocity");
        long jG = ji5.p.g((j16 / 1000000) - c(), 0L, d());
        if (jG <= 0) {
            return initialVelocity;
        }
        v vVarA = t3.a(this, jG - 1, initialValue, targetValue, initialVelocity);
        v vVarA2 = t3.a(this, jG, initialValue, targetValue, initialVelocity);
        if (this.f377394d == null) {
            this.f377394d = initialValue.c();
            this.f377395e = initialValue.c();
        }
        int iB = vVarA.b();
        for (int i16 = 0; i16 < iB; i16++) {
            v vVar = this.f377395e;
            if (vVar == null) {
                kotlin.jvm.internal.o.o("velocityVector");
                throw null;
            }
            vVar.e(i16, (vVarA.a(i16) - vVarA2.a(i16)) * 1000.0f);
        }
        v vVar2 = this.f377395e;
        if (vVar2 != null) {
            return vVar2;
        }
        kotlin.jvm.internal.o.o("velocityVector");
        throw null;
    }

    @Override // v0.q3
    public long f(v vVar, v vVar2, v vVar3) {
        return v3.a(this, vVar, vVar2, vVar3);
    }

    @Override // v0.q3
    public v g(long j16, v initialValue, v targetValue, v initialVelocity) {
        kotlin.jvm.internal.o.g(initialValue, "initialValue");
        kotlin.jvm.internal.o.g(targetValue, "targetValue");
        kotlin.jvm.internal.o.g(initialVelocity, "initialVelocity");
        int iG = (int) ji5.p.g((j16 / 1000000) - c(), 0L, d());
        Integer numValueOf = Integer.valueOf(iG);
        Map map = this.f377391a;
        if (map.containsKey(numValueOf)) {
            return (v) ((oh5.l) ph5.c1.g(map, Integer.valueOf(iG))).f319907d;
        }
        int i16 = this.f377392b;
        if (iG >= i16) {
            return targetValue;
        }
        if (iG <= 0) {
            return initialValue;
        }
        g0 g0Var = h0.f377467a;
        v vVar = initialValue;
        int i17 = 0;
        for (Map.Entry entry : map.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            oh5.l lVar = (oh5.l) entry.getValue();
            if (iG > iIntValue && iIntValue >= i17) {
                vVar = (v) lVar.f319907d;
                g0Var = (g0) lVar.f319908e;
                i17 = iIntValue;
            } else if (iG < iIntValue && iIntValue <= i16) {
                targetValue = (v) lVar.f319907d;
                i16 = iIntValue;
            }
        }
        float fA = g0Var.a((iG - i17) / (i16 - i17));
        if (this.f377394d == null) {
            this.f377394d = initialValue.c();
            this.f377395e = initialValue.c();
        }
        int iB = vVar.b();
        for (int i18 = 0; i18 < iB; i18++) {
            v vVar2 = this.f377394d;
            if (vVar2 == null) {
                kotlin.jvm.internal.o.o("valueVector");
                throw null;
            }
            float fA2 = vVar.a(i18);
            float fA3 = targetValue.a(i18);
            v2 v2Var = p3.f377572a;
            vVar2.e(i18, (fA2 * (1 - fA)) + (fA3 * fA));
        }
        v vVar3 = this.f377394d;
        if (vVar3 != null) {
            return vVar3;
        }
        kotlin.jvm.internal.o.o("valueVector");
        throw null;
    }
}
