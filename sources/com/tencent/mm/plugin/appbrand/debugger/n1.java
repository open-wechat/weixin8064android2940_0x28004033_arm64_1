package com.tencent.mm.plugin.appbrand.debugger;

import android.util.ArraySet;
import com.tencent.mm.plugin.appbrand.utils.w2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.dr6;
import wq4.es6;
import wq4.fs6;
import wq4.gs6;
import wq4.hr6;
import wq4.ir6;
import wq4.vr6;
import wq4.wr6;

/* loaded from: classes8.dex */
public class n1 {

    /* renamed from: m, reason: collision with root package name */
    public static final Map f73379m;

    /* renamed from: a, reason: collision with root package name */
    public x1 f73380a;

    /* renamed from: b, reason: collision with root package name */
    public a1 f73381b;

    /* renamed from: c, reason: collision with root package name */
    public l2 f73382c;

    /* renamed from: h, reason: collision with root package name */
    public long f73387h;

    /* renamed from: l, reason: collision with root package name */
    public Future f73391l;

    /* renamed from: d, reason: collision with root package name */
    public final u2 f73383d = new u2(100);

    /* renamed from: e, reason: collision with root package name */
    public boolean f73384e = false;

    /* renamed from: f, reason: collision with root package name */
    public final ArraySet f73385f = new ArraySet();

    /* renamed from: g, reason: collision with root package name */
    public boolean f73386g = false;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f73388i = new LinkedList();

    /* renamed from: j, reason: collision with root package name */
    public int f73389j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f73390k = 0;

    static {
        HashMap map = new HashMap();
        f73379m = map;
        map.put("publishHandler", new String[]{"String", "String", "String"});
        map.put("invokeHandler", new String[]{"String", "String", "Number"});
    }

    public final void a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.f73381b.f73194u) {
            if (!this.f73386g || jCurrentTimeMillis - this.f73387h >= 32) {
                this.f73387h = jCurrentTimeMillis;
                if (x8.L0(this.f73388i)) {
                    return;
                }
                this.f73386g = true;
                int iCurrentTimeMillis = (int) (16 - (System.currentTimeMillis() - this.f73381b.f73182i));
                if (iCurrentTimeMillis <= 0) {
                    iCurrentTimeMillis = 16;
                }
                Set set = com.tencent.mm.plugin.appbrand.utils.s0.f85295a;
                zc1.k0.a().b(new q1(this), iCurrentTimeMillis);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0112  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.webkit.ValueCallback, int[], java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r6v41, types: [com.tencent.mm.plugin.appbrand.jsruntime.c0, com.tencent.mm.plugin.appbrand.jsruntime.t] */
    /* JADX WARN: Type inference failed for: r6v51, types: [com.tencent.luggage.sdk.jsapi.component.service.x, com.tencent.mm.plugin.appbrand.t8] */
    /* JADX WARN: Type inference failed for: r6v69, types: [com.tencent.mm.plugin.appbrand.jsruntime.c0, com.tencent.mm.plugin.appbrand.jsruntime.t] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(java.util.LinkedList r27) {
        /*
            Method dump skipped, instructions count: 1534
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.debugger.n1.b(java.util.LinkedList):void");
    }

    public void c(long j16, String str) {
        com.tencent.luggage.sdk.jsapi.component.service.x xVar;
        ArraySet arraySet = this.f73385f;
        boolean z16 = false;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has(d4.COL_ID)) {
                int i16 = jSONObject.getInt(d4.COL_ID);
                if (arraySet.contains(Integer.valueOf(i16))) {
                    String str2 = String.format(Locale.ENGLISH, "ProfileGlobal.onInspectMessage('%s')", w2.a(str));
                    arraySet.remove(Integer.valueOf(i16));
                    a1 a1Var = this.f73381b;
                    if (a1Var == null || (xVar = a1Var.f73174a) == null || xVar.getJsRuntime() == null) {
                        m2.s("MicroMsg.RemoteDebugMsgMrg", "onInspectorMsg null", null);
                    } else {
                        this.f73381b.f73174a.getJsRuntime().evaluateJavascript(str2, null);
                        z16 = true;
                    }
                }
            }
        } catch (JSONException e16) {
            m2.e("MicroMsg.RemoteDebugMsgMrg", "sendInspectorMsg  e:%s", e16);
        }
        if (z16) {
            return;
        }
        dr6 dr6Var = new dr6();
        dr6Var.f397558d = j16;
        dr6Var.f397559e = str;
        h(y1.e(dr6Var, this.f73381b, "chromeDevtoolsResult"));
    }

    public void d(wr6 wr6Var, hr6 hr6Var) {
        if (y1.c(this.f73381b, hr6Var, wr6Var.f413663d, this.f73382c, this)) {
            a1 a1Var = this.f73381b;
            int i16 = wr6Var.f413664e;
            int i17 = wr6Var.f413665f;
            synchronized (a1Var) {
                int i18 = a1Var.f73178e;
                if (i18 >= i16 && i18 <= i17) {
                    a1Var.f73178e = i17;
                }
            }
            int i19 = wr6Var.f413664e;
            int i26 = wr6Var.f413665f;
            synchronized (this) {
                LinkedList linkedList = new LinkedList();
                Iterator it = this.f73381b.f73190q.iterator();
                while (it.hasNext()) {
                    i1 i1Var = (i1) it.next();
                    ir6 ir6Var = i1Var.f73345b;
                    if (ir6Var == null) {
                        linkedList.add(i1Var);
                    } else {
                        int i27 = ir6Var.f401834d;
                        if (i27 >= i19 && i27 <= i26) {
                            linkedList.add(i1Var);
                        }
                    }
                }
                this.f73381b.f73190q.removeAll(linkedList);
            }
        }
    }

    public void e(gs6 gs6Var, hr6 hr6Var) {
        int i16;
        if (y1.c(this.f73381b, hr6Var, gs6Var.f400258d, this.f73382c, this)) {
            b(gs6Var.f400259e);
            a1 a1Var = this.f73381b;
            int i17 = gs6Var.f400260f;
            synchronized (a1Var) {
                if (a1Var.f73178e < i17) {
                    a1Var.f73178e = i17;
                }
            }
            synchronized (this) {
                LinkedList linkedList = new LinkedList();
                Iterator it = this.f73381b.f73190q.iterator();
                while (it.hasNext()) {
                    i1 i1Var = (i1) it.next();
                    ir6 ir6Var = i1Var.f73345b;
                    if (ir6Var == null) {
                        linkedList.add(i1Var);
                    } else {
                        int i18 = ir6Var.f401834d;
                        a1 a1Var2 = this.f73381b;
                        synchronized (a1Var2) {
                            i16 = a1Var2.f73178e;
                        }
                        if (i18 <= i16) {
                            linkedList.add(i1Var);
                        }
                    }
                }
                this.f73381b.f73190q.removeAll(linkedList);
            }
        }
    }

    public void f() {
        m2.j("MicroMsg.RemoteDebugMsgMrg", "quit", null);
        es6 es6Var = new es6();
        es6Var.f398489d = this.f73381b.f73175b;
        this.f73380a.b(y1.b(1004, es6Var));
    }

    public final void g() {
        this.f73381b.e(4);
        kd1.c cVar = this.f73380a.f73416a;
        if (cVar == null) {
            m2.s("MicroMsg.RemoteDebugSocket", "client is null", null);
        } else {
            cVar.f288426f.a(1000, "quit", false);
        }
    }

    public void h(LinkedList linkedList) {
        a1 a1Var = this.f73381b;
        if (!(a1Var.f73180g.f73205c == 3)) {
            synchronized (a1Var.f73194u) {
                if (System.currentTimeMillis() - this.f73381b.f73182i > 16 && !this.f73386g) {
                }
                this.f73388i.addAll(linkedList);
                a();
                return;
            }
        }
        synchronized (this) {
            i(linkedList, true, false);
        }
    }

    public final synchronized void i(LinkedList linkedList, boolean z16, boolean z17) {
        if (x8.L0(linkedList)) {
            return;
        }
        vr6 vr6Var = new vr6();
        a1 a1Var = this.f73381b;
        vr6Var.f412776d = a1Var.f73175b;
        vr6Var.f412778f = a1Var.a();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            vr6Var.f412777e.add(((i1) it.next()).f73345b);
        }
        hr6 hr6VarB = y1.b(1006, vr6Var);
        if (!this.f73381b.c() || z17) {
            linkedList.size();
            this.f73380a.b(hr6VarB);
        }
        if (z16) {
            synchronized (this) {
                if (!x8.L0(linkedList)) {
                    this.f73381b.f73190q.addAll(linkedList);
                }
            }
        }
        this.f73382c.getClass();
        a1 a1Var2 = this.f73381b;
        a1Var2.getClass();
        a1Var2.f73182i = System.currentTimeMillis();
        a1Var2.f();
        if (!this.f73381b.c()) {
            this.f73389j = 0;
        }
        z0 z0Var = new z0();
        z0Var.f73425a = hr6VarB.computeSize();
        z0Var.f73426b = System.currentTimeMillis();
        ((HashMap) this.f73381b.f73191r).put(hr6VarB.f400991e, z0Var);
    }

    public void j() {
        m2.j("MicroMsg.RemoteDebugMsgMrg", "onClose", null);
        Future future = this.f73391l;
        if (future != null) {
            future.cancel(false);
        }
    }

    public void k(int i16, int i17) {
        m2.j("MicroMsg.RemoteDebugMsgMrg", "sync minSeq %d, maxSeq %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 > i17) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        u2 u2Var = this.f73383d;
        if (u2Var.get(Integer.valueOf(i16)) != null && jCurrentTimeMillis - ((Long) u2Var.get(Integer.valueOf(i16))).longValue() < 3000) {
            m2.j("MicroMsg.RemoteDebugMsgMrg", "sync too fast!", null);
            return;
        }
        u2Var.put(Integer.valueOf(i16), Long.valueOf(jCurrentTimeMillis));
        fs6 fs6Var = new fs6();
        fs6Var.f399355d = this.f73381b.f73175b;
        fs6Var.f399356e = i16;
        fs6Var.f399357f = i17;
        this.f73380a.b(y1.b(1005, fs6Var));
        a1 a1Var = this.f73381b;
        a1Var.getClass();
        a1Var.f73185l = System.currentTimeMillis();
    }

    public synchronized void l() {
        if (this.f73381b.c()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList linkedList = new LinkedList();
        Iterator it = this.f73381b.f73190q.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            i1 i1Var = (i1) it.next();
            if (jCurrentTimeMillis - i1Var.f73344a > 5000) {
                i1Var.f73344a = System.currentTimeMillis();
                linkedList.add(i1Var);
                i16 += i1Var.f73346c;
                if (i16 >= 65536 || linkedList.size() > 800) {
                    m2.j("MicroMsg.RemoteDebugMsgMrg", "try2ReSendMsg size %d", Integer.valueOf(linkedList.size()));
                    synchronized (this) {
                        i(linkedList, false, false);
                        linkedList.clear();
                        break;
                    }
                }
            }
        }
        if (!x8.L0(linkedList)) {
            m2.j("MicroMsg.RemoteDebugMsgMrg", "try2ReSendMsg size %d", Integer.valueOf(linkedList.size()));
            synchronized (this) {
                i(linkedList, false, false);
            }
        }
    }
}
