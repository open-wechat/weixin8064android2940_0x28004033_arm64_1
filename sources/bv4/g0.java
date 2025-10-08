package bv4;

import com.tencent.mm.support.feature_service.ServiceDefException;
import java.util.Locale;

/* loaded from: classes11.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zq.q f18373d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Throwable f18374e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f18375f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f18376g;

    public g0(zq.q qVar, Throwable th6, r rVar, boolean z16) {
        this.f18373d = qVar;
        this.f18374e = th6;
        this.f18375f = rVar;
        this.f18376g = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        zq.q qVar = this.f18373d;
        w wVar = (w) qVar.get();
        if (wVar == null) {
            throw new ServiceDefException(String.format(Locale.ENGLISH, "fail to get instance from '%s'", qVar));
        }
        wVar.setLastCallerStack(this.f18374e);
        n0.j(null, wVar, this.f18375f, true, this.f18376g, false);
    }
}
