package sc5;

import android.content.Context;
import com.tencent.stubs.logger.Log;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import rd5.t0;

/* loaded from: classes8.dex */
public class c implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f354788d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f354789e;

    public c(d dVar, Context context) {
        this.f354788d = dVar;
        this.f354789e = context;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "msa-init-waiter";
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            ((t0) t0.f344539d).i(new b(this), "sn-msa-init-fetcher").get(10L, TimeUnit.SECONDS);
        } catch (TimeoutException unused) {
            e.d();
            Log.w("MicroMsg.MsaIdManager", "[!] asyncInit, timeout.");
        } catch (Throwable th6) {
            e.d();
            Log.e("MicroMsg.MsaIdManager", th6, "[-] asyncInit failure.");
        }
    }
}
