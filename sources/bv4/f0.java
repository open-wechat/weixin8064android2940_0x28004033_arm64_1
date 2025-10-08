package bv4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.support.feature_service.ServiceNotFoundException;
import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
public class f0 implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Class f18371d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f18372e;

    public f0(Class cls, boolean z16) {
        this.f18371d = cls;
        this.f18372e = z16;
    }

    @Override // java.util.concurrent.Callable
    public Object call() throws Throwable {
        w wVar;
        w wVar2;
        ThreadLocal threadLocal;
        Class cls = this.f18371d;
        w wVar3 = null;
        try {
            try {
                wVar2 = (w) n0.f18399b.a(cls);
                threadLocal = n0.f18411n;
                wVar = (w) threadLocal.get();
            } catch (ServiceNotFoundException e16) {
                e = e16;
                wVar = null;
            } catch (Throwable th6) {
                th = th6;
                n0.f18411n.set(wVar3);
                throw th;
            }
            try {
                threadLocal.set(wVar2);
                n0.j(wVar, wVar2, r.INITIALIZED, this.f18372e, false, false);
                threadLocal.set(wVar);
                wVar3 = wVar2;
            } catch (ServiceNotFoundException e17) {
                e = e17;
                m2.n("MicroMsg.ServiceManager", e, "[-] Fail to get feature service instance of '%s'", cls.getName());
                n0.f18411n.set(wVar);
                return wVar3;
            }
            return wVar3;
        } catch (Throwable th7) {
            th = th7;
            wVar3 = wVar;
            n0.f18411n.set(wVar3);
            throw th;
        }
    }
}
