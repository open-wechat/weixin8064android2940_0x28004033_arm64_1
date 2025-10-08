package bv4;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.support.feature_service.ServiceNotFoundException;
import java.util.concurrent.Callable;
import v55.u0;

/* loaded from: classes11.dex */
public class o implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f18417d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Class f18418e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Throwable f18419f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f18420g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w f18421h;

    public o(w wVar, y yVar, Class cls, Throwable th6, boolean z16) {
        this.f18421h = wVar;
        this.f18417d = yVar;
        this.f18418e = cls;
        this.f18419f = th6;
        this.f18420g = z16;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        Class cls = this.f18418e;
        try {
            w wVar = (w) this.f18417d.a(cls);
            wVar.setLastCallerStack(this.f18419f);
            n0.j(this.f18421h, wVar, r.INITIALIZED, false, this.f18420g, true);
            return null;
        } catch (ServiceNotFoundException e16) {
            m2.n("MicroMsg.FeatureService", e16, "Depended service '%s' of '%s' was not registered on current process: '%s'.", cls.getName(), this.f18421h.getClass().getName(), u0.a(a3.f181960a));
            return null;
        }
    }
}
