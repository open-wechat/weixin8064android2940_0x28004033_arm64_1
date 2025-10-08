package de2;

/* loaded from: classes3.dex */
public final class d extends kotlin.jvm.internal.q implements di5.s {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f210364d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar) {
        super(5);
        this.f210364d = fVar;
    }

    @Override // di5.s
    public Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        ((Number) obj3).intValue();
        String errMsg = (String) obj4;
        xd2.b bVar = (xd2.b) obj5;
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        f fVar = this.f210364d;
        ah0.v.V(new c(zBooleanValue, bVar, fVar, iIntValue));
        com.tencent.mm.sdk.platformtools.m2.j(fVar.f210379f, "finish live result:" + zBooleanValue + ',' + bVar, null);
        return oh5.f0.f319900a;
    }
}
