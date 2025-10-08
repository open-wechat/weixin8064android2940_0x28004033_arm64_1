package lz0;

import java.util.Map;

/* loaded from: classes10.dex */
public class k implements f65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f301444a;

    public k(m mVar) {
        this.f301444a = mVar;
    }

    @Override // f65.e
    public String a() {
        return "Vending.LOGIC";
    }

    @Override // a65.a
    public Object call(Object obj) {
        Map map = (Map) obj;
        h hVar = this.f301444a.f301446a;
        map.put("launchScene", Integer.valueOf(hVar.f430116o.a("enter_scene", 1)));
        e65.u.a(((e65.q) e65.u.e(map)).u(hVar.f301440q.f275198d));
        return null;
    }
}
