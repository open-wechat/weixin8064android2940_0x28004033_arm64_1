package pg;

import android.app.Application;
import com.tencent.matrix.lifecycle.g0;
import com.tencent.matrix.lifecycle.q;
import com.tencent.matrix.lifecycle.supervisor.d0;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class d {

    /* renamed from: c, reason: collision with root package name */
    public static volatile d f326956c;

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f326957a;

    /* renamed from: b, reason: collision with root package name */
    public final Application f326958b;

    public d(Application application, xh.c cVar, HashSet hashSet, q qVar, b bVar) {
        this.f326958b = application;
        this.f326957a = hashSet;
        g0.a(application, qVar);
        d0.f34247k.c(application, qVar.f34188a);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((xh.b) it.next()).c(this.f326958b, cVar);
        }
    }

    public static boolean c() {
        return f326956c != null;
    }

    public static d d() {
        if (f326956c != null) {
            return f326956c;
        }
        throw new RuntimeException("you must init Matrix sdk first");
    }

    public xh.b a(Class cls) {
        String name = cls.getName();
        Iterator it = this.f326957a.iterator();
        while (it.hasNext()) {
            xh.b bVar = (xh.b) it.next();
            if (bVar.getClass().getName().equals(name)) {
                return bVar;
            }
        }
        return null;
    }

    public xh.b b(String str) {
        Iterator it = this.f326957a.iterator();
        while (it.hasNext()) {
            xh.b bVar = (xh.b) it.next();
            if (bVar.b().equals(str)) {
                return bVar;
            }
        }
        return null;
    }
}
