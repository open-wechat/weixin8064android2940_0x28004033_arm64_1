package t21;

/* loaded from: classes8.dex */
public class f implements v21.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f360315a;

    public f(h hVar) {
        this.f360315a = hVar;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        c cVar;
        if (eVar == null || (cVar = this.f360315a.f360317a) == null) {
            return;
        }
        String str = cVar.f360309g;
    }

    @Override // v21.a
    public void b(w21.e eVar) {
        h hVar = this.f360315a;
        hVar.f360325i = false;
        hVar.f360322f = null;
        c cVar = hVar.f360317a;
        if (cVar != null) {
            String str = cVar.f360309g;
        }
    }
}
