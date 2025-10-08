package v61;

import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes6.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final k6 f379227a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f379228b;

    /* renamed from: c, reason: collision with root package name */
    public final x0 f379229c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicReference f379230d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicReference f379231e;

    public a0(k6 rt5) {
        kotlin.jvm.internal.o.g(rt5, "rt");
        this.f379227a = rt5;
        this.f379228b = new AtomicBoolean(false);
        this.f379229c = y0.b();
        this.f379230d = new AtomicReference(null);
        this.f379231e = new AtomicReference(null);
        rt5.M.a(new w(this));
    }

    public final void a(long j16, int i16) {
        b(true);
        this.f379228b.set(true);
        this.f379231e.set(new x(j16, i16));
        kotlinx.coroutines.l.d(this.f379229c, null, null, new z(this, j16, i16, null), 3, null);
    }

    public final void b(boolean z16) {
        m2.j("MicroMsg.AppBrand.SecuritySnapshotContext", "stop(terminate:" + z16 + ") for " + this.f379227a.f70470m, null);
        try {
            q2 q2Var = (q2) this.f379230d.get();
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            this.f379230d.set(null);
            this.f379228b.set(false);
            if (z16) {
                this.f379231e.set(null);
            }
        } catch (Throwable th6) {
            this.f379230d.set(null);
            throw th6;
        }
    }
}
