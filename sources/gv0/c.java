package gv0;

import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import dv0.b0;
import dv0.e2;
import dv0.f2;
import dv0.w;
import dv0.z0;
import java.lang.reflect.InvocationTargetException;
import java.util.Queue;
import nl.y;
import ql3.f;
import rg0.j1;
import rg0.m;
import tq4.ci;
import tq4.lf;
import tq4.mh;
import tq4.nh;
import vn.q;
import wq4.c20;
import wq4.d66;
import wq4.ml4;
import wq4.pk4;
import wq4.qk4;

/* loaded from: classes11.dex */
public class c extends n1 implements l0, w {

    /* renamed from: d, reason: collision with root package name */
    public final f2 f256367d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f256368e;

    /* renamed from: f, reason: collision with root package name */
    public v0 f256369f;

    /* renamed from: g, reason: collision with root package name */
    public int f256370g;

    /* renamed from: h, reason: collision with root package name */
    public int f256371h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f256372i;

    /* renamed from: m, reason: collision with root package name */
    public final ml4 f256373m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f256374n = false;

    public c(f2 f2Var, int i16, int i17, boolean z16, ml4 ml4Var) {
        this.f256367d = f2Var;
        this.f256370g = i16;
        this.f256371h = i17;
        this.f256372i = z16;
        this.f256373m = ml4Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        m2.j("MicroMsg.SyncService", "%s doScene", this);
        this.f256368e = u0Var;
        int i16 = this.f256370g;
        int i17 = this.f256371h;
        boolean z16 = nl.w.f312609a;
        nl.w.d("MicroMsg.NotifyPowerInspector", "netSyncMin: scene=" + i16 + ", selector=0x" + Integer.toBinaryString(i16));
        if (a3.q() && AppExplicitBackgroundOwner.INSTANCE.isBackground()) {
            String str = i16 + "-" + Integer.toBinaryString(i17);
            y yVar = nl.w.f312616h;
            if (yVar.b() || !nl.w.f312610b) {
                yVar.c(str);
            }
        }
        b0.f216263a = true;
        m2.j("MicroMsg.MinSyncStatusHolder", "setMinSyncRunning true", null);
        return dispatch(sVar, this.f256369f, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 138;
    }

    @Override // com.tencent.mm.modelbase.n1
    public boolean needCheckCallback() {
        return false;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        m2.j("MicroMsg.SyncService", "onGYNetEnd %s %s %s %s %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str, this);
        boolean z16 = true;
        if (v0Var == null || v0Var.getType() != 138) {
            f.INSTANCE.idkeyStat(99L, 44L, 1L, false);
            Object[] objArr = new Object[2];
            objArr[0] = this;
            objArr[1] = Integer.valueOf(v0Var == null ? -2 : v0Var.getType());
            m2.e("MicroMsg.SyncService", "%s onGYNetEnd error type:%d", objArr);
            return;
        }
        if (this.f256374n) {
            m2.e("MicroMsg.SyncService", "%s onGYNetEnd has been callback  , give up  ", this);
            return;
        }
        this.f256374n = true;
        f2.b("Check rr failed.", v0Var == this.f256369f);
        boolean z17 = (i17 == 0 && i18 == 0) ? false : true;
        b0.f216263a = false;
        m2.j("MicroMsg.MinSyncStatusHolder", "setMinSyncRunning false", null);
        boolean z18 = z17 ^ true;
        b0.f216264b = z18;
        m2.j("MicroMsg.MinSyncStatusHolder", "setMinSyncResult " + z18, null);
        f2 f2Var = this.f256367d;
        if (z17) {
            m2.e("MicroMsg.SyncService", "%s onGYNetEnd scene error Callback [%s,%s,%s ] rr:%s", this, Integer.valueOf(i17), Integer.valueOf(i18), str, v0Var);
            if (i17 != 4 || i18 != -2006) {
                f fVar = f.INSTANCE;
                fVar.c(11098, 3501, "" + this.f256370g + ";" + i17 + ";" + i18 + ";" + vs4.c.f385905a + ";" + hv0.a.a());
                fVar.idkeyStat(99L, 43L, 1L, false);
                this.f256368e.onSceneEnd(i17, i18, str, this);
                f2Var.d(this);
                return;
            }
            m2.s("MicroMsg.SyncService", "%s onGYNetEnd MM_ERR_KEYBUF_INVALID , not merge key buf", this);
            f.INSTANCE.idkeyStat(99L, 42L, 1L, false);
            z16 = false;
        }
        qk4 qk4Var = ((nh) v0Var.getRespObj()).f366640a;
        d66 d66Var = new d66();
        d66Var.f397199n = 0;
        d66Var.f397194f = this.f256370g;
        d66Var.f397193e = z16;
        d66Var.f397192d = qk4Var;
        d66Var.f397196h = this.f256372i;
        d66Var.f397195g = this.f256371h;
        ml4 ml4Var = this.f256373m;
        d66Var.f397201p = ml4Var.f405007e;
        d66Var.f397202q = ml4Var;
        f2Var.f216310h.b(d66Var, this);
    }

    public String toString() {
        return "NetSync[" + hashCode() + "]";
    }

    @Override // dv0.w
    public boolean v(Queue queue) {
        int i16;
        int i17;
        String str;
        boolean z16;
        boolean z17;
        Object[] objArr = new Object[5];
        objArr[0] = this;
        boolean z18 = true;
        objArr[1] = Integer.valueOf(this.f256370g);
        objArr[2] = Integer.valueOf(this.f256371h);
        boolean z19 = this.f256372i;
        objArr[3] = Boolean.valueOf(z19);
        objArr[4] = queue == null ? "null" : Integer.valueOf(queue.size());
        m2.j("MicroMsg.SyncService", "%s begin run scene:%s selector:%s isContinue:%s List:%s", objArr);
        String str2 = ";";
        int i18 = 7;
        int i19 = 6;
        if (queue != null) {
            if (!queue.isEmpty()) {
                if (queue.size() >= 5) {
                    f.INSTANCE.c(11098, 3590, "" + queue.size() + ";" + vs4.c.f385905a + ";" + hv0.a.a());
                }
                f.INSTANCE.idkeyStat(99L, x8.q1((Integer) f.w(queue.size(), new int[]{1, 2, 3, 4, 5, 10}, new Integer[]{60, 61, 62, 63, 64, 65, 66})), 1L, false);
            }
            boolean z26 = false;
            boolean z27 = false;
            while (!queue.isEmpty()) {
                c cVar = (c) queue.poll();
                if (cVar == null) {
                    m2.e("MicroMsg.SyncService", "NetSceneMinSync list poll value is null list.size:%d", Integer.valueOf(queue.size()));
                } else {
                    this.f256371h |= cVar.f256371h;
                    int i26 = cVar.f256370g;
                    boolean z28 = cVar.f256372i;
                    if (i26 == 3) {
                        z17 = z27;
                        z16 = z18;
                    } else {
                        z16 = z26;
                        z17 = z28 ? z18 : z27;
                    }
                    m2.j("MicroMsg.SyncService", "%s pop:%s[%s] scene:%s selector:%s iscontinue:%s hashcont:%s hasBgfg:%s", this, Integer.valueOf(queue.size()), cVar, Integer.valueOf(cVar.f256370g), Integer.valueOf(cVar.f256371h), Boolean.valueOf(z28), Boolean.valueOf(z17), Boolean.valueOf(z16));
                    i19 = i19;
                    i18 = i18;
                    z26 = z16;
                    z27 = z17;
                    str2 = str2;
                    z18 = true;
                }
            }
            i16 = i19;
            i17 = i18;
            str = str2;
            if (z26) {
                this.f256370g = 3;
            } else if (z27) {
                this.f256370g = i16;
            }
        } else {
            i16 = 6;
            i17 = 7;
            str = ";";
        }
        if (!j1.a() || m.s() || j1.u() == null || j1.u().d() == null) {
            m2.e("MicroMsg.SyncService", "%s accready:%s hold:%s accstg:%s ", this, Boolean.valueOf(j1.a()), Boolean.valueOf(m.s()), j1.u());
            return false;
        }
        long jK1 = x8.k1((Long) j1.u().d().l(8196, null), 0L);
        if (jK1 != 0) {
            j1.u().d().w(8196, 0L);
            this.f256371h = ((int) (this.f256371h | jK1)) & 95;
        }
        int i27 = this.f256370g;
        int i28 = i27 == 3 ? 1 : 0;
        if (i27 == 1010) {
            this.f256371h |= 16;
            this.f256370g = i17;
        } else if (i27 == 1011) {
            this.f256371h |= 64;
            this.f256370g = i17;
        } else if (i27 == 3) {
            this.f256371h |= 262144;
            this.f256370g = 3;
        }
        if (z19) {
            this.f256370g = i16;
        }
        z0 z0Var = new z0(false);
        this.f256369f = z0Var;
        pk4 pk4Var = ((mh) z0Var.getReqObj()).f366637a;
        pk4Var.f407414i = i28;
        pk4Var.f407410e = this.f256371h;
        pk4Var.f407412g = this.f256370g;
        byte[] bArrA = e2.f216291a.a();
        pk4Var.f407411f = yy0.j1.a(bArrA);
        pk4Var.f407409d = new c20();
        int i29 = lf.f366620a;
        pk4Var.f407413h = q.f384892a;
        if (w4.z(a3.f181960a)) {
            pk4Var.f407415m = 1L;
        }
        m2.j("MicroMsg.SyncService", "%s continueFlag:%s SyncMsgDigest:%s Selector:%d Scene:%d device:%s", this, Long.valueOf(jK1), Integer.valueOf(pk4Var.f407414i), Integer.valueOf(pk4Var.f407410e), Integer.valueOf(this.f256370g), pk4Var.f407413h);
        m2.j("MicroMsg.SyncService", "%s Req synckey %s", this, ci.d(bArrA));
        f fVar = f.INSTANCE;
        fVar.idkeyStat(99L, this.f256370g, 1L, false);
        fVar.idkeyStat(99L, 0L, 1L, false);
        fVar.idkeyStat(99L, vs4.c.f385905a ? 241L : 242L, 1L, false);
        if (j1.n().f345592b.h(this, 0)) {
            return true;
        }
        StringBuilder sb6 = new StringBuilder("");
        sb6.append(this.f256370g);
        String str3 = str;
        sb6.append(str3);
        sb6.append(vs4.c.f385905a);
        sb6.append(str3);
        sb6.append(hv0.a.a());
        fVar.c(11098, 3500, sb6.toString());
        m2.e("MicroMsg.SyncService", "%s NetSceneQueue doScene failed. ", this);
        fVar.idkeyStat(99L, 41L, 1L, false);
        return false;
    }
}
