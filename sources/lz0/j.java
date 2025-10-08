package lz0;

import java.util.Map;

/* loaded from: classes10.dex */
public class j implements f65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f301443a;

    public j(m mVar) {
        this.f301443a = mVar;
    }

    @Override // f65.e
    public String a() {
        return "Vending.LOGIC";
    }

    @Override // a65.a
    public Object call(Object obj) {
        h65.b bVar = (h65.b) obj;
        h hVar = this.f301443a.f301446a;
        int iIntValue = ((Integer) bVar.a(0)).intValue();
        Map map = (Map) bVar.a(1);
        map.put("launchScene", Integer.valueOf(hVar.f430116o.a("enter_scene", 1)));
        e65.u.a(((e65.q) e65.u.f(Integer.valueOf(iIntValue), map)).u(hVar.f301440q.f275196b));
        return null;
    }
}
