package t21;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public class b {

    /* renamed from: d, reason: collision with root package name */
    public static b f360299d;

    /* renamed from: a, reason: collision with root package name */
    public boolean f360300a = false;

    /* renamed from: c, reason: collision with root package name */
    public final List f360302c = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final Map f360301b = new HashMap();

    public static b b() {
        if (f360299d == null) {
            synchronized (b.class) {
                if (f360299d == null) {
                    f360299d = new b();
                }
            }
        }
        return f360299d;
    }

    public void a() {
        ((HashMap) this.f360301b).clear();
        f360299d = null;
    }

    public void c(a aVar) {
        if (this.f360300a) {
            return;
        }
        List list = this.f360302c;
        if (((ArrayList) list).contains(aVar)) {
            return;
        }
        ((ArrayList) list).add(aVar);
    }

    public void d(String str) {
        if (this.f360300a) {
            return;
        }
        h hVar = (h) ((HashMap) this.f360301b).remove(str);
        int i16 = 0;
        while (true) {
            List list = this.f360302c;
            if (i16 >= ((ArrayList) list).size()) {
                return;
            }
            a aVar = (a) ((ArrayList) list).get(i16);
            if (aVar != null) {
                aVar.o(hVar);
                i16++;
            } else {
                ((ArrayList) list).remove(i16);
            }
        }
    }

    public void e(a aVar) {
        ((ArrayList) this.f360302c).remove(aVar);
    }
}
