package nm1;

import gm1.t0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes13.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f312729d;

    /* renamed from: e */
    public final /* synthetic */ d f312730e;

    public c(d dVar, ArrayList arrayList) {
        this.f312730e = dVar;
        this.f312729d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map map = (Map) t0.ga().a("key_share_user_info_map");
        if (map == null) {
            map = new HashMap();
        }
        map.put(this.f312730e.f312731d, this.f312729d);
        t0.ga().b("key_share_user_info_map", map);
    }
}
