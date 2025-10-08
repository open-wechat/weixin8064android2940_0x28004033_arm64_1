package px2;

import android.os.Looper;
import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.wcdb.core.Database;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import wq4.w06;
import wq4.x06;

/* loaded from: classes6.dex */
public final class j2 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public boolean f331731d;

    /* renamed from: e */
    public final ConcurrentLinkedQueue f331732e;

    /* renamed from: f */
    public boolean f331733f;

    /* renamed from: g */
    public String f331734g;

    /* renamed from: h */
    public int f331735h;

    /* renamed from: i */
    public final int f331736i;

    /* renamed from: m */
    public final boolean f331737m;

    /* renamed from: n */
    public final Map f331738n;

    /* renamed from: o */
    public final Map f331739o;

    /* renamed from: p */
    public final Map f331740p;

    /* renamed from: q */
    public final Map f331741q;

    /* renamed from: r */
    public final Map f331742r;

    /* renamed from: s */
    public Collection f331743s;

    /* renamed from: t */
    public long f331744t;

    /* renamed from: u */
    public long f331745u;

    /* renamed from: v */
    public final i2 f331746v;

    public j2(Looper looper) {
        kotlin.jvm.internal.o.g(looper, "looper");
        this.f331732e = new ConcurrentLinkedQueue();
        this.f331733f = true;
        this.f331734g = "4G";
        this.f331736i = 3;
        this.f331737m = true;
        this.f331738n = new LinkedHashMap();
        this.f331739o = new LinkedHashMap();
        this.f331740p = new LinkedHashMap();
        this.f331741q = new LinkedHashMap();
        this.f331742r = new LinkedHashMap();
        this.f331746v = new i2(looper, this);
    }

    public final void a() {
        i2 i2Var = this.f331746v;
        if (i2Var.hasMessages(1)) {
            return;
        }
        i2Var.sendEmptyMessageDelayed(1, 300L);
    }

    public final void b() {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f331732e;
        if (concurrentLinkedQueue.isEmpty()) {
            m2.j("HandOff.StatusManager", "message queue is empty, set queueWorking = false", null);
            this.f331731d = false;
            return;
        }
        try {
            String str = (String) ph5.n0.U(concurrentLinkedQueue);
            kotlin.jvm.internal.o.d(str);
            i(str);
        } catch (Exception e16) {
            m2.n("HandOff.StatusManager", e16, "", new Object[0]);
            this.f331731d = false;
        }
    }

    public final void c() {
        ((LinkedHashMap) this.f331738n).clear();
        ((LinkedHashMap) this.f331739o).clear();
        ((LinkedHashMap) this.f331740p).clear();
        ((LinkedHashMap) this.f331741q).clear();
        ((LinkedHashMap) this.f331742r).clear();
    }

    public final void d(HandOff handOff) {
        kotlin.jvm.internal.o.g(handOff, "handOff");
        m2.j("HandOff.StatusManager", "del " + handOff.getId(), null);
        Map map = this.f331741q;
        if (!map.containsKey(handOff.getKey())) {
            map.put(handOff.getKey(), Boolean.TRUE);
            this.f331742r.put(handOff.getKey(), handOff.getId());
        }
        this.f331738n.remove(handOff.getKey());
        this.f331739o.remove(handOff.getKey());
        this.f331740p.put(handOff.getKey(), handOff);
        a();
    }

    public final void e(Collection handOffList) {
        kotlin.jvm.internal.o.g(handOffList, "handOffList");
        try {
            String strC = w4.c(a3.f181960a);
            kotlin.jvm.internal.o.f(strC, "getFormatedNetType(...)");
            this.f331734g = strC;
            this.f331744t = rg0.j1.u().d().t(y2.USERINFO_HANDOFF_SEQ_LONG_SYNC, 0L);
        } catch (Exception e16) {
            m2.n("HandOff.StatusManager", e16, "restoreFromBallInfoList fail, exp:%s", e16);
            this.f331744t = 0L;
        }
        rg0.j1.n().f345592b.s(251, this);
        rg0.j1.n().f345592b.a(251, this);
        l0.f331752d.x7();
    }

    public final void f() {
        if (this.f331731d) {
            return;
        }
        m2.j("HandOff.StatusManager", "launch queue, set queueWorking = true", null);
        this.f331731d = true;
        b();
    }

    public final void g() {
        boolean z16 = true;
        int i16 = this.f331735h + 1;
        this.f331735h = i16;
        int i17 = this.f331736i;
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f331732e;
        if (i16 >= i17) {
            concurrentLinkedQueue.poll();
            this.f331735h = 0;
        }
        m2.j("HandOff.StatusManager", "send handoff failed, retry: " + this.f331735h, null);
        int iO = rg0.j1.d().o();
        if (iO != 4 && iO != 6) {
            z16 = false;
        }
        if (z16) {
            if (!this.f331733f) {
                m2.j("HandOff.StatusManager", "network become available, send all list", null);
                String strC = w4.c(a3.f181960a);
                kotlin.jvm.internal.o.f(strC, "getFormatedNetType(...)");
                this.f331734g = strC;
                l0.f331752d.x7();
            }
            b();
        } else {
            m2.j("HandOff.StatusManager", "network unavailable, clear message queue and retry after 30s", null);
            concurrentLinkedQueue.clear();
            this.f331746v.sendEmptyMessageDelayed(2, 30000L);
        }
        this.f331733f = z16;
    }

    public final void h(int i16, Collection collection) {
        this.f331732e.add(new nx2.k(i16, collection, 0L, 4, null).a(vn.w0.k(), this.f331734g, 1000));
        f();
    }

    public final void i(String str) {
        boolean z16;
        boolean z17;
        boolean zY = nt0.w1.y();
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f331732e;
        if (zY) {
            m2.j("HandOff.StatusManager", "device is ex device, don't send handoff: " + str, null);
            concurrentLinkedQueue.poll();
            b();
            return;
        }
        if (!vs4.c.a() && !(z17 = this.f331737m)) {
            m2.j("HandOff.StatusManager", "debugger: " + vs4.c.a() + ", handoff enabled: " + z17 + ", don't send handoff: " + str, null);
            concurrentLinkedQueue.poll();
            b();
            return;
        }
        this.f331745u = this.f331744t;
        String strV = str;
        while (true) {
            z16 = false;
            if (!wk5.n0.A(strV, "<![CSEQ]>", false, 2, null)) {
                break;
            }
            strV = wk5.i0.v(strV, "<![CSEQ]>", String.valueOf(this.f331745u), false, 4, null);
            if (this.f331745u == Database.DictDefaultMatchValue) {
                this.f331745u = 0L;
            }
            this.f331745u++;
        }
        m2.j("HandOff.StatusManager", "send handoff: " + strV, null);
        HashSet hashSet = com.tencent.mm.modelsimple.h1.f67197g;
        if (!rg0.j1.b().m()) {
            m2.e("MicroMsg.NetSceneStatusNotify", "sendHandOffSyncCmd fail due to account has not initialized", null);
        } else if (!x8.K0(strV)) {
            rg0.j1.n().f345592b.g(new com.tencent.mm.modelsimple.h1(nt0.w1.s(), 11, "HandOffMaster", strV));
            z16 = true;
        }
        if (z16) {
            return;
        }
        g();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        if (scene.getReqResp() instanceof com.tencent.mm.modelbase.o) {
            com.tencent.mm.network.v0 reqResp = scene.getReqResp();
            kotlin.jvm.internal.o.e(reqResp, "null cannot be cast to non-null type com.tencent.mm.modelbase.CommReqResp");
            if (((com.tencent.mm.modelbase.o) reqResp).f66620a.f66594a instanceof x06) {
                com.tencent.mm.network.v0 reqResp2 = scene.getReqResp();
                kotlin.jvm.internal.o.e(reqResp2, "null cannot be cast to non-null type com.tencent.mm.modelbase.CommReqResp");
                com.tencent.mm.protobuf.f fVar = ((com.tencent.mm.modelbase.o) reqResp2).f66620a.f66594a;
                kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.StatusNotifyRequest");
                w06 w06Var = ((x06) fVar).f413896m;
                if (w06Var == null || !kotlin.jvm.internal.o.b(w06Var.f413041d, "HandOffMaster")) {
                    return;
                }
                if (i16 == 0 && i17 == 0) {
                    this.f331732e.poll();
                    this.f331735h = 0;
                    this.f331744t = this.f331745u;
                    rg0.j1.u().d().x(y2.USERINFO_HANDOFF_SEQ_LONG_SYNC, Long.valueOf(this.f331744t));
                    m2.j("HandOff.StatusManager", "send handoff succeed, check next message", null);
                    b();
                    return;
                }
                m2.e("HandOff.StatusManager", "send handoff fail, errType:" + i16 + ", errCode:" + i17, null);
                g();
            }
        }
    }
}
