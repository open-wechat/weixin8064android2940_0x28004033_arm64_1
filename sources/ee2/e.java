package ee2;

/* loaded from: classes3.dex */
public final class e extends kotlin.jvm.internal.q implements di5.s {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f220608d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar) {
        super(5);
        this.f220608d = gVar;
    }

    @Override // di5.s
    public Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).intValue();
        ((Number) obj3).intValue();
        String errMsg = (String) obj4;
        xd2.b bVar = (xd2.b) obj5;
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        g gVar = this.f220608d;
        ah0.v.V(new d(zBooleanValue, bVar, gVar));
        com.tencent.mm.sdk.platformtools.m2.j(gVar.f220617g, "finish live result:" + zBooleanValue + ',' + bVar, null);
        return oh5.f0.f319900a;
    }
}
