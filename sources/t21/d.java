package t21;

/* loaded from: classes8.dex */
public class d implements v21.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f360313a;

    public d(h hVar) {
        this.f360313a = hVar;
    }

    @Override // v21.c
    public void a(w21.e eVar) {
        c cVar;
        if (eVar == null || (cVar = this.f360313a.f360317a) == null) {
            return;
        }
        String str = cVar.f360309g;
    }

    @Override // v21.c
    public void b(w21.c cVar) {
        h hVar = this.f360313a;
        hVar.f360325i = true;
        hVar.f360322f = cVar;
        c cVar2 = hVar.f360317a;
        if (cVar2 != null) {
            String str = cVar2.f360309g;
        }
    }
}
