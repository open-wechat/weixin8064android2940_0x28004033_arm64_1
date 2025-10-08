package qt0;

import java.util.HashMap;
import rg0.e2;

/* loaded from: classes7.dex */
public class d1 implements e2 {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f339611d;

    public d1() {
        HashMap map = new HashMap();
        this.f339611d = map;
        map.put(-811321699, new x0(this));
        map.put(69281501, new y0(this));
        map.put(1759649657, new z0(this));
        map.put(1363113536, new a1(this));
        map.put(-1088210636, new b1(this));
        map.put(-410029822, new c1(this));
    }

    @Override // rg0.e2
    public HashMap p5() {
        return this.f339611d;
    }
}
