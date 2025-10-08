package ri;

import android.os.Handler;
import com.tencent.matrix.trace.core.AppMethodBeat;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class u extends g0 implements qi.d {

    /* renamed from: e */
    public Handler f346088e;

    /* renamed from: f */
    public Handler f346089f;

    /* renamed from: g */
    public final li.c f346090g;

    /* renamed from: h */
    public final s f346091h = new s(this);

    /* renamed from: i */
    public final t f346092i = new t(this);

    /* renamed from: m */
    public final boolean f346093m;

    public u(li.c cVar) {
        this.f346090g = cVar;
        this.f346093m = cVar.f298247d;
    }

    @Override // qi.d
    public void b(String str, long j16, long j17) {
        if (this.f346090g.f298251h) {
            vi.j.e("Matrix.AnrTracer", "[dispatchEnd] beginNs:%s endNs:%s cost:%sms", Long.valueOf(j16), Long.valueOf(j17), Long.valueOf((j17 - j16) / 1000000));
        }
        s sVar = this.f346091h;
        sVar.f346085d.a();
        this.f346088e.removeCallbacks(sVar);
        this.f346089f.removeCallbacks(this.f346092i);
    }

    @Override // qi.d
    public void c(String str) {
        ni.e eVarMaskIndex = AppMethodBeat.getInstance().maskIndex("AnrTracer#dispatchBegin");
        s sVar = this.f346091h;
        sVar.f346085d = eVarMaskIndex;
        if (this.f346090g.f298251h) {
            vi.j.e("Matrix.AnrTracer", "* [dispatchBegin] index:%s", Integer.valueOf(sVar.f346085d.f311516a));
        }
        this.f346088e.postDelayed(sVar, 5000L);
        this.f346089f.postDelayed(this.f346092i, 2000L);
    }

    @Override // ri.g0
    public void d() {
        super.d();
        if (this.f346093m) {
            ni.k kVar = ni.k.f311530q;
            synchronized (kVar.f311537i) {
                ((HashMap) kVar.f311537i).put(this, new ni.g(this));
            }
            this.f346088e = new Handler(vi.g.a().getLooper());
            this.f346089f = new Handler(vi.g.a().getLooper());
        }
    }

    @Override // ri.g0
    public void f() {
        super.f();
        if (this.f346093m) {
            ni.k.d(this);
            this.f346091h.f346085d.a();
            this.f346088e.removeCallbacksAndMessages(null);
            this.f346089f.removeCallbacksAndMessages(null);
        }
    }

    @Override // qi.d
    public boolean isValid() {
        return true;
    }
}
