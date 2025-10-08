package u21;

import java.util.HashMap;

/* loaded from: classes8.dex */
public class k implements v21.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w21.c f369146a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v21.a f369147b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f369148c;

    public k(o oVar, w21.c cVar, v21.a aVar) {
        this.f369148c = oVar;
        this.f369146a = cVar;
        this.f369147b = aVar;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        v21.a aVar = this.f369147b;
        if (aVar != null) {
            aVar.a(eVar);
        }
    }

    @Override // v21.a
    public void b(w21.e eVar) {
        ((HashMap) this.f369148c.f369159d).remove(this.f369146a.f388631a);
        v21.a aVar = this.f369147b;
        if (aVar != null) {
            aVar.b(eVar);
        }
    }
}
