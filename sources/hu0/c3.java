package hu0;

import android.content.Context;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashSet;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

@cv4.b
/* loaded from: classes7.dex */
public class c3 extends ug0.o {

    /* renamed from: q */
    public com.tencent.mm.modelbase.k0 f264881q;

    /* renamed from: m */
    public h1 f264877m = null;

    /* renamed from: n */
    public volatile boolean f264878n = false;

    /* renamed from: o */
    public w1 f264879o = null;

    /* renamed from: p */
    public boolean f264880p = false;

    /* renamed from: r */
    public long f264882r = 0;

    /* renamed from: s */
    public final q3 f264883s = new a3(this, Looper.getMainLooper());

    /* renamed from: t */
    public final com.tencent.mm.modelbase.u0 f264884t = new b3(this);

    public static v Ca() {
        if (rg0.j1.a()) {
            return (v) ug0.g.B3((ug0.o) bv4.n0.c(c3.class), v.class);
        }
        return null;
    }

    public static c1 Fa() {
        if (rg0.j1.a()) {
            return (c1) ug0.g.B3((ug0.o) bv4.n0.c(c3.class), c1.class);
        }
        return null;
    }

    public static c3 Ia() {
        return (c3) bv4.n0.c(c3.class);
    }

    public static h1 Ka() {
        h1 h1Var;
        c3 c3VarIa = Ia();
        synchronized (c3VarIa) {
            if (c3VarIa.f264877m == null) {
                if (rg0.j1.b().n()) {
                    c3VarIa.f264877m = new h1(rg0.j1.u().h(), Ma());
                    c3VarIa.f264878n = true;
                } else {
                    String str = com.tencent.mm.storage.z2.f184811a + rj.k.g(("mm" + new Random().nextLong()).getBytes()) + "/";
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreCdnTransport", "hy: cdn temp path: %s", str);
                    c3VarIa.f264877m = new h1(str, Ma());
                    c3VarIa.f264878n = false;
                }
            }
            h1Var = c3VarIa.f264877m;
        }
        return h1Var;
    }

    public static w1 Ma() {
        c3 c3VarIa = Ia();
        if (c3VarIa.f264879o == null) {
            synchronized (c3VarIa) {
                if (c3VarIa.f264879o == null) {
                    c3VarIa.f264879o = new w1();
                }
            }
        }
        return c3VarIa.f264879o;
    }

    @Override // ug0.o
    public void Ba() {
        this.f264881q = null;
        synchronized (this) {
            h1 h1Var = this.f264877m;
            if (h1Var != null) {
                h1Var.e();
                this.f264878n = false;
                this.f264877m = null;
            }
        }
        synchronized (this) {
            w1 w1Var = this.f264879o;
            if (w1Var != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportService", "release", null);
                ConcurrentHashMap concurrentHashMap = w1Var.f265154o;
                if (concurrentHashMap != null) {
                    concurrentHashMap.clear();
                }
                rg0.j1.n().f345592b.s(379, w1Var);
                w1Var.f265150h.dead();
                w1Var.f265149g.d();
                this.f264879o = null;
            }
        }
        this.f264882r = 0L;
        this.f264883s.removeCallbacksAndMessages(null);
        rg0.j1.d().s(379, this.f264884t);
    }

    public void Na(int i16) {
        this.f264882r = 0L;
        this.f264883s.removeMessages(1);
        rg0.j1.d().g(new j2(i16));
    }

    @Override // ug0.o
    public String aa() {
        return "MicroMsg.SubCoreCdnTransport";
    }

    @Override // ug0.o
    public void ga(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        set.add(v.class);
        set.add(c1.class);
    }

    @Override // ug0.o
    public void ma(Context context) {
        synchronized (this) {
            try {
                if (!this.f264878n) {
                    synchronized (this) {
                        h1 h1Var = this.f264877m;
                        if (h1Var != null) {
                            h1Var.e();
                            this.f264878n = false;
                            this.f264877m = null;
                        }
                    }
                }
            } catch (Throwable th6) {
                throw th6;
            }
        }
        if (this.f264879o == null) {
            Ma();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreCdnTransport", "summersafecdn onAccountPostReset new CdnTransportService hash[%s]", Integer.valueOf(this.f264879o.hashCode()));
        }
        rg0.j1.d().a(379, this.f264884t);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreCdnTransport", "onAccountPostReset, tryToGetCdnDns", null);
        Na(1);
    }
}
