package r11;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class h {

    /* renamed from: e */
    public static final long f341411e;

    /* renamed from: f */
    public static final long f341412f;

    /* renamed from: a */
    public final f0 f341413a;

    /* renamed from: b */
    public final AppBrandRuntime f341414b;

    /* renamed from: c */
    public final t0.b f341415c = new t0.b();

    /* renamed from: d */
    public final com.tencent.mm.plugin.appbrand.media.music.b f341416d = new c(this);

    static {
        long millis = TimeUnit.MINUTES.toMillis(10L);
        f341411e = millis;
        f341412f = millis;
    }

    public h(AppBrandRuntime appBrandRuntime) {
        this.f341414b = appBrandRuntime;
        this.f341413a = new e(this, appBrandRuntime, appBrandRuntime);
    }

    public void a(f fVar) {
        if (fVar == null || this.f341413a.f341408y.get()) {
            return;
        }
        synchronized (this.f341415c) {
            this.f341415c.put(fVar, this);
        }
    }

    public b b() {
        return this.f341413a.u();
    }

    public void c(f fVar) {
        if (fVar == null || b.DESTROYED == b()) {
            return;
        }
        synchronized (this.f341415c) {
            this.f341415c.remove(fVar);
        }
    }

    public boolean d() {
        f0 f0Var = this.f341413a;
        gt4.j jVar = f0Var.f255857e;
        if (jVar == null) {
            return false;
        }
        return ((Boolean) new q(f0Var, 1000L, Boolean.FALSE).a(new q3(jVar.getLooper()))).booleanValue();
    }
}
