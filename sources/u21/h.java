package u21;

import com.google.android.gms.iid.InstanceID;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class h implements v21.a {

    /* renamed from: a */
    public final /* synthetic */ t21.h f369127a;

    /* renamed from: b */
    public final /* synthetic */ v21.c f369128b;

    /* renamed from: c */
    public final /* synthetic */ o f369129c;

    public h(o oVar, t21.h hVar, v21.c cVar) {
        this.f369129c = oVar;
        this.f369127a = hVar;
        this.f369128b = cVar;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        v21.c cVar = this.f369128b;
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
        cVar.f388632b = this.f369127a;
        ((HashMap) this.f369129c.f369158c).put(strA, cVar);
        v21.c cVar2 = this.f369128b;
        if (cVar2 != null) {
            cVar2.b(cVar);
        }
    }
}
