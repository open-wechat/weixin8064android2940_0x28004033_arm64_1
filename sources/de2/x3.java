package de2;

/* loaded from: classes3.dex */
public final class x3 extends kotlin.jvm.internal.q implements di5.s {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210564d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(k4 k4Var) {
        super(5);
        this.f210564d = k4Var;
    }

    @Override // di5.s
    public Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).intValue();
        ((Number) obj3).intValue();
        String errMsg = (String) obj4;
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        com.tencent.mm.sdk.platformtools.m2.j(this.f210564d.f210430f, "close live result:" + zBooleanValue, null);
        return oh5.f0.f319900a;
    }
}
