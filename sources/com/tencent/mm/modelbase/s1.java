package com.tencent.mm.modelbase;

import android.os.Looper;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.autogen.events.AccountExpiredEvent;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Vector;

/* loaded from: classes10.dex */
public final class s1 implements u0, com.tencent.mm.app.l2 {

    /* renamed from: y */
    public static s1 f66667y = null;

    /* renamed from: z */
    public static int f66668z = 1;

    /* renamed from: d */
    public com.tencent.mm.network.s f66669d;

    /* renamed from: f */
    public final int f66671f;

    /* renamed from: g */
    public Vector f66672g;

    /* renamed from: h */
    public Vector f66673h;

    /* renamed from: m */
    public final com.tencent.mm.sdk.platformtools.q3 f66675m;

    /* renamed from: s */
    public final Set f66681s;

    /* renamed from: t */
    public final g2 f66682t;

    /* renamed from: u */
    public final long f66683u;

    /* renamed from: v */
    public boolean f66684v;

    /* renamed from: w */
    public final e4 f66685w;

    /* renamed from: x */
    public volatile boolean f66686x;

    /* renamed from: e */
    public x3 f66670e = null;

    /* renamed from: i */
    public final Map f66674i = new HashMap();

    /* renamed from: n */
    public boolean f66676n = false;

    /* renamed from: o */
    public Boolean f66677o = null;

    /* renamed from: p */
    public final Object f66678p = new Object();

    /* renamed from: q */
    public final au0.i f66679q = new au0.i();

    /* renamed from: r */
    public final yy0.q1 f66680r = new yy0.q1("clicfg_netscenequeue_threadpool_enable");

    public s1(g2 g2Var) {
        j2 j2Var = j2.f66566a;
        this.f66681s = j2.f66569d;
        this.f66683u = 21600000L;
        this.f66684v = false;
        this.f66685w = new e4(Looper.getMainLooper(), (d4) new u1(this), true);
        this.f66686x = false;
        this.f66671f = nl.k.f312579v1.h() ? Math.max(50, 100) : 50;
        this.f66672g = au0.x.f9260a.a();
        this.f66673h = new Vector();
        this.f66675m = new v1(this, Looper.getMainLooper());
        this.f66682t = g2Var;
        com.tencent.mm.app.x.INSTANCE.a(this);
    }

    public void a(int i16, u0 u0Var) {
        synchronized (this.f66674i) {
            Set hashSet = (Set) ((HashMap) this.f66674i).get(Integer.valueOf(i16));
            if (hashSet == null) {
                hashSet = new HashSet(16);
                ((HashMap) this.f66674i).put(Integer.valueOf(i16), hashSet);
            }
            synchronized (hashSet) {
                if (hashSet.add(u0Var)) {
                    com.tencent.mm.sdk.platformtools.i2.b(u0Var);
                }
            }
        }
    }

    public final void b(int i16, int i17, String str, n1 n1Var) {
        this.f66675m.post(new e2(this, n1Var, i16, i17, str));
        Integer numValueOf = Integer.valueOf(n1Var.getType());
        au0.f fVar = au0.f.f9194e;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        au0.g gVar = new au0.g(fVar, i16, i17, str, n1Var);
        au0.i iVar = this.f66679q;
        iVar.getClass();
        List<Object> listC = ph5.b0.c(gVar);
        try {
            at4.h hVar = (at4.h) iVar.f9182a.get(numValueOf);
            if (hVar != null) {
                hVar.notify(listC);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Mvvm.NetSceneObserverOwner", e16, "doNotify", new Object[0]);
        }
    }

    public void c(int i16) {
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.NetSceneQueue", "cancel sceneHashCode:%d", Integer.valueOf(i16));
        y1 y1Var = new y1(this, i16);
        yy0.q1 q1Var = this.f66680r;
        q1Var.getClass();
        q1Var.a(y1Var, 0L, true);
    }

    public void d(n1 n1Var) {
        if (n1Var == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.NetSceneQueue", "cancel sceneHashCode:%d", Integer.valueOf(n1Var.hashCode()));
        n1Var.cancel();
        synchronized (this.f66678p) {
            this.f66673h.remove(n1Var);
            this.f66672g.remove(n1Var);
            j2.f66566a.c(n1Var.getType());
            e();
        }
    }

    public final void e() {
        synchronized (this.f66678p) {
            au0.x.f9260a.c(this.f66672g.size(), this.f66673h.size());
        }
    }

    public void f() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneQueue", "clearRunningQueue", null);
        synchronized (this.f66678p) {
            Vector<n1> vector = this.f66672g;
            this.f66672g = au0.x.f9260a.a();
            for (n1 n1Var : vector) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneQueue", "reset::cancel scene " + n1Var.getType(), null);
                n1Var.cancel();
                n1Var.callbackErrorIfNeed(3, -1, "doScene failed clearRunningQueue");
                b(3, -1, "doScene failed clearRunningQueue", n1Var);
            }
            vector.clear();
            j2.f66566a.a();
        }
    }

    public boolean g(n1 n1Var) {
        return h(n1Var, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x0120, code lost:
    
        r2 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean h(com.tencent.mm.modelbase.n1 r9, int r10) {
        /*
            Method dump skipped, instructions count: 497
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelbase.s1.h(com.tencent.mm.modelbase.n1, int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i(final com.tencent.mm.modelbase.n1 r20, int r21) {
        /*
            Method dump skipped, instructions count: 675
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelbase.s1.i(com.tencent.mm.modelbase.n1, int):void");
    }

    public final void j(final n1 n1Var, int i16, int i17, int i18) {
        int iDoScene;
        com.tencent.mm.network.s sVar;
        u0 queueCallback = n1Var.getQueueCallback();
        au0.x xVar = au0.x.f9260a;
        if (queueCallback == null) {
            queueCallback = this;
        }
        if (xVar.e()) {
            synchronized (n1Var) {
                if (queueCallback instanceof s1) {
                    queueCallback = new au0.q(n1Var, queueCallback);
                }
            }
        }
        n1Var.setOnSceneEnd(queueCallback);
        if (n1Var.isCanceled() || (sVar = this.f66669d) == null) {
            iDoScene = 0;
        } else {
            iDoScene = n1Var.doScene(sVar, queueCallback);
            if (iDoScene >= 0) {
                Object[] objArr = new Object[7];
                objArr[0] = Integer.valueOf(i16);
                objArr[1] = Integer.valueOf(i17);
                objArr[2] = Integer.valueOf(i18);
                objArr[3] = Integer.valueOf(this.f66672g.size());
                objArr[4] = Integer.valueOf(this.f66673h.size());
                objArr[5] = Integer.valueOf(iDoScene);
                com.tencent.mm.network.s sVar2 = this.f66669d;
                objArr[6] = Integer.valueOf(sVar2 == null ? 0 : sVar2.hashCode());
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneQueue", "On doscene  mmcgi type:%d hash[%d,%d] run:%d wait:%d ret:%d autoauth:%d", objArr);
                n1Var.setHasCallbackToQueue(false);
                return;
            }
        }
        Object[] objArr2 = new Object[8];
        objArr2[0] = Integer.valueOf(i16);
        objArr2[1] = Integer.valueOf(i17);
        objArr2[2] = Integer.valueOf(i18);
        objArr2[3] = Boolean.valueOf(n1Var.isCanceled());
        objArr2[4] = Integer.valueOf(this.f66672g.size());
        objArr2[5] = Integer.valueOf(this.f66673h.size());
        objArr2[6] = Integer.valueOf(iDoScene);
        com.tencent.mm.network.s sVar3 = this.f66669d;
        objArr2[7] = Integer.valueOf(sVar3 != null ? sVar3.hashCode() : 0);
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneQueue", "doscene mmcgi Failed type:%d hash[%d,%d] cancel[%b] run:%d wait:%d ret:%d autoauth:%d", objArr2);
        n1Var.setOnSceneEnd(null);
        synchronized (this.f66678p) {
            this.f66672g.remove(n1Var);
            j2.f66566a.c(i16);
        }
        if (n1Var.isCanceled()) {
            return;
        }
        this.f66675m.post(new Runnable() { // from class: com.tencent.mm.modelbase.s1$$b
            @Override // java.lang.Runnable
            public final void run() {
                this.f66692d.onSceneEnd(3, -1, "doScene failed", n1Var);
            }
        });
    }

    public void k() {
        com.tencent.mm.network.s sVar = this.f66669d;
        if (sVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneQueue", "flushPushLog autoAuth  == null", null);
        } else {
            sVar.e0();
        }
    }

    public com.tencent.mm.network.s l() {
        return this.f66669d;
    }

    public String m() {
        com.tencent.mm.network.s sVar = this.f66669d;
        return sVar != null ? sVar.s0() : Platform.UNKNOWN;
    }

    public boolean n() {
        com.tencent.mm.network.s sVar = this.f66669d;
        if (sVar != null) {
            return sVar.W();
        }
        return true;
    }

    public int o() {
        com.tencent.mm.network.s sVar;
        try {
            sVar = this.f66669d;
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneQueue", "exception:%s", c4.c(e16));
        }
        if (sVar != null && sVar.j1() != null) {
            return this.f66669d.j1().sg();
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneQueue", "[arthurdan.getNetworkStatus] Notice!!! autoAuth and autoAuth.getNetworkEvent() is null!!!!", null);
        return w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a) ? 6 : 0;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneQueue", "onAppBackground", null);
        this.f66676n = false;
        this.f66677o = Boolean.FALSE;
        vs4.c.f385905a = false;
        com.tencent.mm.network.s sVar = this.f66669d;
        if (sVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneQueue", "setForeground autoAuth  == null", null);
        } else {
            sVar.J(false);
        }
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneQueue", "onAppForeground", null);
        this.f66676n = true;
        this.f66677o = Boolean.TRUE;
        vs4.c.f385905a = true;
        com.tencent.mm.network.s sVar = this.f66669d;
        if (sVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneQueue", "setForeground autoAuth  == null", null);
        } else {
            sVar.J(true);
        }
        w(false);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        n1Var.setHasCallbackToQueue(true);
        synchronized (this.f66678p) {
            this.f66672g.remove(n1Var);
            j2.f66566a.c(n1Var.getType());
        }
        Object[] objArr = new Object[9];
        objArr[0] = Integer.valueOf(n1Var.getType());
        objArr[1] = Integer.valueOf(n1Var.hashCode());
        objArr[2] = Integer.valueOf(n1Var.getMMReqRespHash());
        objArr[3] = Integer.valueOf(this.f66672g.size());
        objArr[4] = Integer.valueOf(this.f66673h.size());
        com.tencent.mm.network.s sVar = this.f66669d;
        objArr[5] = Integer.valueOf(sVar != null ? sVar.hashCode() : 0);
        objArr[6] = Integer.valueOf(i16);
        objArr[7] = Integer.valueOf(i17);
        objArr[8] = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneQueue", "onSceneEnd mmcgi type:%d hash[%d,%d] run:%d wait:%d autoauth:%d [%d,%d,%s]", objArr);
        if (i16 == 4 && (i17 == -100 || i17 == -2023)) {
            AccountExpiredEvent accountExpiredEvent = new AccountExpiredEvent();
            dl.c cVar = accountExpiredEvent.f51309g;
            cVar.f212452a = i16;
            cVar.f212453b = i17;
            cVar.f212454c = str;
            accountExpiredEvent.e();
        }
        x(2);
        b(i16, i17, str, n1Var);
        if (this.f66684v && this.f66672g.isEmpty() && this.f66673h.isEmpty()) {
            e4 e4Var = this.f66685w;
            long j16 = this.f66683u;
            e4Var.c(j16, j16);
        }
    }

    public void p(int i16, androidx.lifecycle.y yVar, au0.e eVar) {
        if (i16 == -1) {
            throw new IllegalArgumentException("BROADCAST TYPE Not support, use add addSceneEndListener");
        }
        this.f66679q.a(i16, yVar, at4.g.MainThread, eVar);
    }

    public void q(int i16, androidx.lifecycle.y yVar, u0 u0Var) {
        if (i16 == -1) {
            throw new IllegalArgumentException("BROADCAST TYPE Not support, use add addSceneEndListener");
        }
        this.f66679q.a(i16, yVar, at4.g.MainThread, new au0.j(u0Var));
    }

    public void r(int i16, u0 u0Var) {
        if (i16 == -1) {
            throw new IllegalArgumentException("BROADCAST TYPE Not support, use add removeSceneEndListener");
        }
        au0.i iVar = this.f66679q;
        Integer numValueOf = Integer.valueOf(i16);
        au0.j jVar = new au0.j(u0Var);
        iVar.getClass();
        synchronized (iVar.f9182a) {
            at4.h hVar = (at4.h) iVar.f9182a.get(numValueOf);
            if (hVar != null) {
                hVar.removeObserver(jVar);
                if (!hVar.hasObserver()) {
                    iVar.f9182a.remove(numValueOf);
                }
            }
        }
    }

    public void s(int i16, u0 u0Var) {
        synchronized (this.f66674i) {
            try {
                Set set = (Set) ((HashMap) this.f66674i).get(Integer.valueOf(i16));
                if (set != null) {
                    synchronized (set) {
                        if (set.remove(u0Var)) {
                            com.tencent.mm.sdk.platformtools.i2.c(u0Var);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public void t() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneQueue", "reset", null);
        com.tencent.mm.network.s sVar = this.f66669d;
        if (sVar != null) {
            sVar.reset();
        }
        f();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneQueue", "clearWaitingQueue", null);
        synchronized (this.f66678p) {
            Vector vector = this.f66673h;
            au0.x xVar = au0.x.f9260a;
            this.f66673h = new Vector();
            Iterator it = vector.iterator();
            while (it.hasNext()) {
                n1 n1Var = (n1) it.next();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneQueue", "reset::cancel scene " + n1Var.getType(), null);
                n1Var.cancel();
                n1Var.callbackErrorIfNeed(3, -1, "doScene failed clearRunningQueue");
                b(3, -1, "doScene failed clearWaitingQueue", n1Var);
            }
            vector.clear();
            e();
        }
        au0.i iVar = this.f66679q;
        synchronized (iVar.f9182a) {
            iVar.f9182a.clear();
        }
    }

    public void u() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneQueue", "resetDispatcher", null);
        com.tencent.mm.network.s sVar = this.f66669d;
        if (sVar != null) {
            sVar.reset();
            this.f66669d = null;
        }
    }

    public void v(com.tencent.mm.network.s sVar) {
        this.f66669d = sVar;
        sVar.addMMNetCommonCallback(new x1(this));
        sVar.J(this.f66676n);
        StringBuilder sb6 = new StringBuilder("#autoAuth, cost=");
        long applicationStartMillisTime = com.tencent.mm.app.z.f51270a.getApplicationStartMillisTime();
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis() - applicationStartMillisTime);
        sb6.append("ms");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneQueue", sb6.toString(), null);
        x(1);
    }

    public void w(boolean z16) {
        this.f66684v = z16;
        e4 e4Var = this.f66685w;
        if (!z16) {
            e4Var.d();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneQueue", "the working process is ready to be killed", null);
        long j16 = this.f66683u;
        e4Var.c(j16, j16);
    }

    public final void x(int i16) {
        synchronized (this.f66678p) {
            if (this.f66673h.size() > 0) {
                n1 n1Var = (n1) this.f66673h.get(0);
                if (i16 == 1) {
                    n1Var.trackState().g(1);
                }
                int priority = n1Var.getPriority();
                for (int i17 = 1; i17 < this.f66673h.size(); i17++) {
                    n1 n1Var2 = (n1) this.f66673h.get(i17);
                    if (i16 == 1) {
                        n1Var2.trackState().g(1);
                    }
                    if (n1Var2.getPriority() > priority) {
                        if (this.f66672g.size() < this.f66671f) {
                            priority = n1Var2.getPriority();
                            n1Var = n1Var2;
                        }
                    }
                }
                this.f66673h.remove(n1Var);
                n1Var.trackState().g(i16 != 1 ? i16 != 2 ? i16 != 3 ? 200 : 203 : 202 : 201);
                e();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneQueue", "waiting2running waitingQueue_size = " + this.f66673h.size(), null);
                i(n1Var, 0);
            }
        }
    }
}
