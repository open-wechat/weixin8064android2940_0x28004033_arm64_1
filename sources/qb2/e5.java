package qb2;

/* loaded from: classes.dex */
public final class e5 extends kotlin.jvm.internal.q implements di5.s {

    /* renamed from: d, reason: collision with root package name */
    public static final e5 f334296d = new e5();

    public e5() {
        super(5);
    }

    @Override // di5.s
    public Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).intValue();
        ((Number) obj3).intValue();
        String errMsg = (String) obj4;
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveExternalHelper", "close live result:" + zBooleanValue, null);
        return oh5.f0.f319900a;
    }
}
