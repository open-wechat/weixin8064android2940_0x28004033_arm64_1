package u21;

import java.util.HashMap;

/* loaded from: classes8.dex */
public class j implements v21.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w21.c f369142a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v21.a f369143b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f369144c;

    public j(o oVar, w21.c cVar, v21.a aVar) {
        this.f369144c = oVar;
        this.f369142a = cVar;
        this.f369143b = aVar;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        v21.a aVar = this.f369143b;
        if (aVar != null) {
            aVar.a(eVar);
        }
    }

    @Override // v21.a
    public void b(w21.e eVar) {
        ((HashMap) this.f369144c.f369158c).remove(this.f369142a.f388631a);
        v21.a aVar = this.f369143b;
        if (aVar != null) {
            aVar.b(eVar);
        }
    }
}
