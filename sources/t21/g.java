package t21;

/* loaded from: classes8.dex */
public class g implements v21.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f360316a;

    public g(h hVar) {
        this.f360316a = hVar;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        c cVar;
        if (eVar == null || (cVar = this.f360316a.f360317a) == null) {
            return;
        }
        String str = cVar.f360309g;
    }

    @Override // v21.a
    public void b(w21.e eVar) {
        h hVar = this.f360316a;
        hVar.f360326j = false;
        hVar.f360323g = null;
        c cVar = hVar.f360317a;
        if (cVar != null) {
            String str = cVar.f360309g;
        }
    }
}
