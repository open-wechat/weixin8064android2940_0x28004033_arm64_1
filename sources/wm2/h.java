package wm2;

/* loaded from: classes2.dex */
public final class h extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f393601d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(n nVar) {
        super(4);
        this.f393601d = nVar;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        String title = (String) obj;
        String link = (String) obj2;
        int iIntValue = ((Number) obj3).intValue();
        int iIntValue2 = ((Number) obj4).intValue();
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(link, "link");
        n.e(this.f393601d, link, title, iIntValue, iIntValue2, null, 16, null);
        return oh5.f0.f319900a;
    }
}
