package u21;

import com.google.android.gms.iid.InstanceID;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class i implements v21.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t21.h f369131a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v21.c f369132b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f369133c;

    public i(o oVar, t21.h hVar, v21.c cVar) {
        this.f369133c = oVar;
        this.f369131a = hVar;
        this.f369132b = cVar;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        v21.c cVar = this.f369132b;
        if (cVar != null) {
            cVar.a(eVar);
        }
    }

    @Override // v21.a
    public void b(w21.e eVar) {
        String strA = eVar.f388635a.a("SID");
        w21.c cVar = new w21.c();
        w21.b bVar = eVar.f388635a;
        cVar.f388631a = bVar.a("SID");
        bVar.a(InstanceID.ERROR_TIMEOUT);
        cVar.f388632b = this.f369131a;
        ((HashMap) this.f369133c.f369159d).put(strA, cVar);
        v21.c cVar2 = this.f369132b;
        if (cVar2 != null) {
            cVar2.b(cVar);
        }
    }
}
