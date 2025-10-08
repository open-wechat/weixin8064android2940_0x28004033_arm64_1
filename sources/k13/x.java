package k13;

import java.util.HashMap;
import rg0.e2;

/* loaded from: classes10.dex */
public class x implements e2 {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f285601d;

    public x() {
        HashMap map = new HashMap();
        this.f285601d = map;
        map.put(77987574, new t(this));
        map.put(322041205, new u(this));
        map.put(-489849509, new v(this));
        map.put(-516605596, new w(this));
    }

    @Override // rg0.e2
    public HashMap p5() {
        return this.f285601d;
    }
}
