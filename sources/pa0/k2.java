package pa0;

import f74.k8;
import gf5.fz;
import gf5.kb0;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import vj.i9;
import vj.ka;
import vj.n8;
import vj.o8;
import vj.p8;
import vj.q8;
import vj.w8;

@cv4.b
/* loaded from: classes9.dex */
public final class k2 extends bv4.w implements p8 {

    /* renamed from: d, reason: collision with root package name */
    public kb0 f326001d;

    /* renamed from: e, reason: collision with root package name */
    public o8 f326002e = o8.f383259d;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f326003f = oh5.h.a(i2.f325978d);

    /* renamed from: g, reason: collision with root package name */
    public final CopyOnWriteArraySet f326004g = new CopyOnWriteArraySet();

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f326005h = oh5.h.a(h2.f325974d);

    public k2() {
        fz fzVarD;
        j2 j2Var = new j2(this);
        if (fa()) {
            ((k3) ((w8) bv4.n0.c(w8.class))).aa(j2Var);
            ka kaVarBa = ((k8) ((i9) bv4.n0.c(i9.class))).Ba();
            kb0 kb0VarHb = ((k8) ((i9) bv4.n0.c(i9.class))).Hb();
            this.f326001d = kb0VarHb;
            boolean z16 = false;
            if (kb0VarHb != null) {
                boolean zRa = ((z2) ((q8) bv4.n0.c(q8.class))).Ra(kb0VarHb.d().f240146e);
                if (zRa && kaVarBa.h()) {
                    sa(o8.f383261f, false, this.f326001d);
                }
                z16 = zRa;
            }
            StringBuilder sb6 = new StringBuilder("init enableTingEntryWithPlayState: ");
            sb6.append(fa());
            sb6.append(", isTypeShowPlayStateView: ");
            sb6.append(z16);
            sb6.append(", playState: ");
            sb6.append(kaVarBa);
            sb6.append(", mCurrentShowMode: ");
            sb6.append(this.f326002e);
            sb6.append(", listenType: ");
            kb0 kb0Var = this.f326001d;
            sb6.append((kb0Var == null || (fzVarD = kb0Var.d()) == null) ? null : Integer.valueOf(fzVarD.f240146e));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingDiscoverEntryService", sb6.toString(), null);
        }
    }

    public static final void aa(k2 k2Var, o8 o8Var, kb0 kb0Var) {
        fz fzVarD;
        fz fzVarD2;
        fz fzVarD3;
        fz fzVarD4;
        k2Var.getClass();
        boolean z16 = false;
        boolean zRa = ((z2) ((q8) bv4.n0.c(q8.class))).Ra((kb0Var == null || (fzVarD4 = kb0Var.d()) == null) ? 0 : fzVarD4.f240146e);
        String listenId = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingDiscoverEntryService", "switchPlayShowMode mode: " + o8Var + ", isTypeShowPlayStateView: " + zRa, null);
        if (!zRa) {
            k2Var.sa(o8.f383259d, false, null);
            k2Var.f326001d = null;
            return;
        }
        kb0 kb0Var2 = k2Var.f326001d;
        if (!kotlin.jvm.internal.o.b((kb0Var2 == null || (fzVarD3 = kb0Var2.d()) == null) ? null : fzVarD3.getListenId(), (kb0Var == null || (fzVarD2 = kb0Var.d()) == null) ? null : fzVarD2.getListenId())) {
            if (kb0Var != null && (fzVarD = kb0Var.d()) != null) {
                listenId = fzVarD.getListenId();
            }
            if (!(listenId == null || listenId.length() == 0)) {
                z16 = true;
            }
        }
        k2Var.sa(o8Var, z16, kb0Var);
        k2Var.f326001d = kb0Var;
    }

    public void da(Map data) {
        kb0 kb0Var;
        fz fzVarD;
        kotlin.jvm.internal.o.g(data, "data");
        boolean zGa = ga();
        kb0 kb0Var2 = this.f326001d;
        if (kb0Var2 != null && (fzVarD = kb0Var2.d()) != null) {
            fzVarD.getListenId();
        }
        data.put("tde_play_status", Integer.valueOf(zGa ? 1 : 0));
        if (!zGa || (kb0Var = this.f326001d) == null) {
            return;
        }
        fz fzVarD2 = kb0Var.d();
        String str = fzVarD2.hasFieldNumber(9) ? fzVarD2.f240153o : "";
        kotlin.jvm.internal.o.f(str, "getBaseListenId(...)");
        data.put("tde_play_base_listenid", str);
        String listenId = kb0Var.d().getListenId();
        kotlin.jvm.internal.o.f(listenId, "getListenId(...)");
        data.put("tde_play_listenid", listenId);
        data.put("tde_play_listenid_type", Integer.valueOf(kb0Var.d().f240146e));
    }

    public final boolean fa() {
        return ((Boolean) this.f326005h.getValue()).booleanValue();
    }

    public boolean ga() {
        o8 o8Var = this.f326002e;
        return o8Var == o8.f383260e || o8Var == o8.f383261f;
    }

    public final void ma(o8 mode, kb0 kb0Var, ka kaVar) {
        Iterator it = this.f326004g.iterator();
        while (it.hasNext()) {
            b15.n nVar = (b15.n) ((n8) it.next());
            nVar.getClass();
            kotlin.jvm.internal.o.g(mode, "mode");
            b15.q qVar = nVar.f11130a;
            qVar.f11140g = kb0Var;
            qVar.e(mode, kaVar);
        }
    }

    public final void sa(o8 o8Var, boolean z16, kb0 kb0Var) {
        Objects.toString(o8Var);
        Objects.toString(this.f326002e);
        if (this.f326002e != o8Var || z16) {
            if (o8Var == o8.f383259d) {
                this.f326002e = o8Var;
                ma(o8Var, kb0Var, null);
            } else if (fa()) {
                if (o8Var == o8.f383260e || o8Var == o8.f383261f) {
                    this.f326002e = o8Var;
                    ma(o8Var, kb0Var, ((k8) ((i9) bv4.n0.c(i9.class))).Ba());
                }
            }
        }
    }
}
