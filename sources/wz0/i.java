package wz0;

import java.util.HashMap;
import rg0.e2;

/* loaded from: classes15.dex */
public class i implements e2 {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f418228d;

    public i() {
        HashMap map = new HashMap();
        this.f418228d = map;
        map.put(-1872696962, new a(this));
        map.put(-313516977, new b(this));
        map.put(1645886351, new c(this));
        map.put(-1036953041, new d(this));
        map.put(-1522427828, new e(this));
        map.put(1873815456, new f(this));
        map.put(-41553133, new g(this));
        map.put(-649442569, new h(this));
    }

    @Override // rg0.e2
    public HashMap p5() {
        return this.f418228d;
    }
}
