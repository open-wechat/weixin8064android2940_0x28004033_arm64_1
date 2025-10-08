package gd1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ i0 f237549d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(i0 i0Var) {
        super(2);
        this.f237549d = i0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        i0 i0Var = this.f237549d;
        m2.j(i0Var.f237557g, "progressCallback, finished: " + jLongValue + ", total: " + jLongValue2, null);
        di5.p pVar = i0Var.f237556f;
        if (pVar != null) {
            pVar.invoke(Long.valueOf(jLongValue), Long.valueOf(jLongValue2));
        }
        u uVar = i0Var.f237558h;
        if (jLongValue >= jLongValue2) {
            y.f237591a.d(uVar);
        } else {
            y.f237591a.e(uVar);
        }
        return oh5.f0.f319900a;
    }
}
