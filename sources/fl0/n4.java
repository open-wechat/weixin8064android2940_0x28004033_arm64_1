package fl0;

/* loaded from: classes11.dex */
public final class n4 implements o0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ xg.b f231124a;

    public n4(xg.b bVar) {
        this.f231124a = bVar;
    }

    @Override // o0.a
    public Object apply(Object obj) {
        return Double.valueOf(bh.i.p((((Number) obj).doubleValue() * 3600000) / this.f231124a.f423250n, 2));
    }
}
