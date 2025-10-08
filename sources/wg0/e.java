package wg0;

import com.tencent.mm.plugin.appbrand.w9;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Modifier;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class e {

    /* renamed from: a */
    public final ConcurrentHashMap f391889a = new ConcurrentHashMap();

    /* renamed from: b */
    public d f391890b = null;

    static {
        new e();
    }

    public void a(Class cls, c cVar) {
        this.f391889a.put(cls, cVar);
        if (cVar instanceof b) {
            ((b) cVar).f();
        }
        d dVar = this.f391890b;
        if (dVar != null) {
            ((w9) dVar).f85692a.f86881c.add(cls);
        }
        m2.j("MicroMsg.ServiceHub", "register service %s %s", cls, cVar);
    }

    public a b(Class cls) {
        boolean z16;
        c cVar = (c) this.f391889a.get(cls);
        a aVar = null;
        if (cls.isInterface() || !Modifier.isAbstract(cls.getModifiers())) {
            z16 = false;
        } else {
            m2.s("MicroMsg.ServiceHub", "Did you call service by using the service implementation class ?? Use interface class instead!! Carl is warning u!", null);
            z16 = true;
        }
        if (cVar != null) {
            aVar = ((f) cVar).f391891d;
        } else {
            m2.e("MicroMsg.ServiceHub", "Service(%s) not found!!! ", cls);
            if (z16) {
                m2.e("MicroMsg.ServiceHub", "This error must cause by using implementation class to call service! Use interface instead! Understand?", null);
            }
        }
        d dVar = this.f391890b;
        if (dVar != null) {
            ((w9) dVar).f85692a.getClass();
        }
        return aVar;
    }

    public void c(Class cls) {
        c cVar = (c) this.f391889a.remove(cls);
        if (cVar instanceof b) {
            ((b) cVar).b();
        }
        d dVar = this.f391890b;
        if (dVar != null) {
            ((w9) dVar).f85692a.getClass();
        }
    }
}
