package hm1;

import java.util.HashMap;
import rg0.e2;

/* loaded from: classes13.dex */
public class h implements e2 {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f263325d;

    public h() {
        HashMap map = new HashMap();
        this.f263325d = map;
        map.put(-413725576, new a(this));
        map.put(1001361087, new b(this));
        map.put(-396134930, new c(this));
        map.put(-763460244, new d(this));
        map.put(1625122074, new e(this));
        map.put(1256916790, new f(this));
        map.put(-125184475, new g(this));
    }

    @Override // rg0.e2
    public HashMap p5() {
        return this.f263325d;
    }
}
