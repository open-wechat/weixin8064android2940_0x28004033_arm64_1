package vu0;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import wu0.d;
import xu0.j;

/* loaded from: classes14.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final d f386186a;

    /* renamed from: b, reason: collision with root package name */
    public j f386187b;

    /* renamed from: c, reason: collision with root package name */
    public final Executor f386188c;

    /* renamed from: d, reason: collision with root package name */
    public final Map f386189d = Collections.synchronizedMap(new HashMap());

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f386190e = new HashMap();

    public b(d dVar) {
        this.f386186a = dVar;
        this.f386187b = dVar.f417277l;
        this.f386188c = dVar.f417278m;
        ((com.tencent.mm.modelimage.loader.impr.a) dVar.f417272g).f66975a = dVar.f417274i;
    }

    public void a(av0.b bVar) {
        c cVar;
        HashMap map = this.f386190e;
        if (map == null || bVar == null || (cVar = bVar.f9512e) == null) {
            return;
        }
        map.remove(Integer.valueOf(cVar.f386192b));
    }

    public void b(c cVar) {
        Integer numValueOf = Integer.valueOf(cVar.f386192b);
        Map map = this.f386189d;
        map.remove(numValueOf);
        map.size();
    }
}
