package mg0;

/* loaded from: classes6.dex */
public class d extends c {

    /* renamed from: b, reason: collision with root package name */
    public final c f304855b;

    public d(kg0.a aVar) {
        this.f304854a = aVar;
        if (aVar.c().endsWith(".json")) {
            this.f304855b = new ng0.b(aVar);
        } else {
            this.f304855b = new og0.d(aVar);
        }
    }

    @Override // mg0.c
    public boolean a() {
        return this.f304855b.a();
    }

    @Override // mg0.c
    public boolean b() {
        return this.f304855b.b();
    }

    @Override // mg0.c
    public a c(of0.b bVar) {
        return this.f304855b.c(bVar);
    }

    @Override // mg0.c
    public void d() {
        this.f304855b.d();
    }
}
