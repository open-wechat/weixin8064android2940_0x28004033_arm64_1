package ev0;

import oh5.f0;

/* loaded from: classes11.dex */
public final class p extends kotlin.jvm.internal.q implements di5.s {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f224113d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(t tVar) {
        super(5);
        this.f224113d = tVar;
    }

    @Override // di5.s
    public Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        long jLongValue = ((Number) obj3).longValue();
        long jLongValue2 = ((Number) obj4).longValue();
        int iIntValue3 = ((Number) obj5).intValue();
        g gVar = t.A;
        a0 a0VarA = this.f224113d.a();
        a0VarA.f224093g = iIntValue;
        a0VarA.f224094h = iIntValue2;
        a0VarA.f224095i = jLongValue;
        a0VarA.f224096j = jLongValue2;
        a0VarA.f224097k = iIntValue3;
        return f0.f319900a;
    }
}
