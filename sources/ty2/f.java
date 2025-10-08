package ty2;

import android.os.Looper;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.ipcall.model.p;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public abstract class f extends b implements a {

    /* renamed from: f */
    public boolean f368060f = false;

    /* renamed from: g */
    public final q3 f368061g = new q3(Looper.getMainLooper());

    /* renamed from: h */
    public e f368062h = null;

    @Override // ty2.a
    public void a(int i16, Object obj, int i17, int i18) {
        m2.j("MicroMsg.BaseIPCallTimerService", "timer request failed, type: %d, isLoop: %b, interval: %d", Integer.valueOf(i16), Boolean.valueOf(this.f368060f), Integer.valueOf(k()));
        n1 n1Var = (n1) obj;
        m(n1Var);
        e eVar = this.f368062h;
        if (eVar != null) {
            p pVar = (p) eVar;
            if (pVar.i(i16, n1Var, i17, i18)) {
                m2.j("MicroMsg.IPCallSvrLogic", "onTimerFailed different room ignore", null);
            } else if (i16 == 2) {
                pVar.j(false);
            } else if (i16 == 5) {
                pVar.e(false);
            }
        }
        if (l()) {
            p();
        } else if (this.f368060f) {
            this.f368061g.postDelayed(new d(this), k());
        }
    }

    @Override // ty2.a
    public void b(int i16, Object obj, int i17, int i18) {
        m2.j("MicroMsg.BaseIPCallTimerService", "timer request success!, type: %d, isLoop: %b, interval: %d", Integer.valueOf(i16), Boolean.valueOf(this.f368060f), Integer.valueOf(k()));
        n1 n1Var = (n1) obj;
        n(n1Var);
        e eVar = this.f368062h;
        if (eVar != null) {
            p pVar = (p) eVar;
            if (pVar.i(i16, n1Var, i17, i18)) {
                m2.j("MicroMsg.IPCallSvrLogic", "onTimerSuccess different room ignore", null);
            } else if (i16 == 2) {
                pVar.j(true);
            } else if (i16 == 5) {
                pVar.e(true);
            }
        }
        if (this.f368060f) {
            this.f368061g.postDelayed(new c(this), k());
        }
    }

    @Override // ty2.b
    public void c() {
        super.c();
    }

    @Override // ty2.b
    public void f() {
        this.f368056d = this;
        super.f();
    }

    @Override // ty2.b
    public void j(g gVar) {
        super.j(gVar);
        this.f368060f = true;
        e();
    }

    public abstract int k();

    public abstract boolean l();

    public abstract void m(n1 n1Var);

    public abstract void n(n1 n1Var);

    public abstract void o();

    public void p() {
        this.f368060f = false;
        o();
        e();
    }
}
