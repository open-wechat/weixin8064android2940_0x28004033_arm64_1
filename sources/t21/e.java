package t21;

/* loaded from: classes8.dex */
public class e implements v21.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f360314a;

    public e(h hVar) {
        this.f360314a = hVar;
    }

    @Override // v21.c
    public void a(w21.e eVar) {
        c cVar;
        if (eVar == null || (cVar = this.f360314a.f360317a) == null) {
            return;
        }
        String str = cVar.f360309g;
    }

    @Override // v21.c
    public void b(w21.c cVar) {
        h hVar = this.f360314a;
        hVar.f360326j = true;
        hVar.f360323g = cVar;
        c cVar2 = hVar.f360317a;
        if (cVar2 != null) {
            String str = cVar2.f360309g;
        }
    }
}
