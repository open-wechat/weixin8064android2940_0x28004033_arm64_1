package p23;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Surface;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLiveConstants;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes8.dex */
public final class r0 implements j23.e0, o23.a, j23.k {

    /* renamed from: a */
    public final Context f323880a;

    /* renamed from: b */
    public final String f323881b;

    /* renamed from: c */
    public final HandlerThread f323882c;

    /* renamed from: d */
    public final di5.a f323883d;

    /* renamed from: e */
    public final di5.l f323884e;

    /* renamed from: f */
    public MBBuildConfig f323885f;

    /* renamed from: g */
    public final HashSet f323886g;

    /* renamed from: h */
    public final Handler f323887h;

    /* renamed from: i */
    public final Handler f323888i;

    /* renamed from: j */
    public final HashMap f323889j;

    /* renamed from: k */
    public final HashMap f323890k;

    /* renamed from: l */
    public final HashMap f323891l;

    /* renamed from: m */
    public int f323892m;

    /* renamed from: n */
    public int f323893n;

    /* renamed from: o */
    public final ph5.q f323894o;

    /* renamed from: p */
    public boolean f323895p;

    /* renamed from: q */
    public final String f323896q;

    /* renamed from: r */
    public y33.n f323897r;

    /* renamed from: s */
    public final m23.c f323898s;

    /* renamed from: t */
    public final String f323899t;

    /* renamed from: u */
    public e4 f323900u;

    public r0(Context context, String instanceName, HandlerThread stateThread, di5.a tryBindServiceCb, di5.l destroyCb) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(stateThread, "stateThread");
        kotlin.jvm.internal.o.g(tryBindServiceCb, "tryBindServiceCb");
        kotlin.jvm.internal.o.g(destroyCb, "destroyCb");
        this.f323880a = context;
        this.f323881b = instanceName;
        this.f323882c = stateThread;
        this.f323883d = tryBindServiceCb;
        this.f323884e = destroyCb;
        this.f323886g = new HashSet();
        this.f323887h = new Handler(Looper.getMainLooper());
        this.f323888i = new Handler(stateThread.getLooper());
        this.f323889j = new HashMap();
        this.f323890k = new HashMap();
        this.f323891l = new HashMap();
        this.f323893n = 1;
        this.f323894o = new ph5.q(16);
        this.f323896q = wk5.n0.o0(instanceName, "-", instanceName);
        this.f323898s = new m23.c(instanceName);
        this.f323899t = "MBBizClient_" + wk5.n0.o0(instanceName, "-", instanceName).concat(wk5.p0.z0(wk5.n0.l0(instanceName, "-", ""), 5));
    }

    public static final void m(r0 r0Var) {
        String str = r0Var.f323899t;
        m2.j(str, "cleanup", null);
        r0Var.f323895p = false;
        r0Var.f323885f = null;
        StringBuilder sb6 = new StringBuilder("pendingTaskRemove ");
        ph5.q qVar = r0Var.f323894o;
        sb6.append(qVar.size());
        m2.j(str, sb6.toString(), null);
        qVar.clear();
        r0Var.f323891l.clear();
        r0Var.x(new a(r0Var));
        r0Var.f323886g.clear();
        r0Var.f323882c.quit();
        r0Var.f323884e.invoke(r0Var.f323881b);
    }

    public void A(MBBuildConfig config) {
        kotlin.jvm.internal.o.g(config, "config");
        if (config.f139140t) {
            y33.n nVar = new y33.n(this.f323896q, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, TXLiveConstants.PUSH_EVT_ROOM_IN_FAILED, null);
            String str = nVar.f429395b;
            kotlin.jvm.internal.o.g(str, "<set-?>");
            config.f139129f = str;
            this.f323897r = nVar;
        }
        String str2 = com.tencent.mm.app.z.f51272c;
        kotlin.jvm.internal.o.f(str2, "getProcessName(...)");
        config.f139130g = str2;
        y(new n0(this));
        w(new o0(this, config));
    }

    @Override // o23.a
    public void a(int i16, String msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        y(new u(this, i16, msg));
    }

    @Override // o23.a
    public void b() {
        z(new y(this));
    }

    @Override // o23.a
    public void c(int i16) {
        w(new n(this, i16));
    }

    @Override // o23.a
    public void d(String event, String data, String privateData, int i16) throws IllegalAccessException, InstantiationException {
        l23.c0 c0Var;
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(privateData, "privateData");
        MBBuildConfig mBBuildConfig = this.f323885f;
        if (mBBuildConfig == null || (c0Var = (l23.c0) mBBuildConfig.f139135o.get(event)) == null) {
            return;
        }
        l23.b0 b0VarQ = ((l23.b0) c0Var).q();
        b0VarQ.f295323a = mBBuildConfig.b();
        b0VarQ.o(this.f323898s);
        b0VarQ.f295325c = privateData;
        b0VarQ.f295320d = new f(this, i16);
        l23.a0 a0Var = new l23.a0(data);
        if (b0VarQ.n()) {
            this.f323887h.post(new g(b0VarQ, a0Var));
        } else {
            b0VarQ.s(a0Var);
        }
    }

    @Override // o23.a
    public void e(String envId, String msg) {
        kotlin.jvm.internal.o.g(envId, "envId");
        kotlin.jvm.internal.o.g(msg, "msg");
        y(new w(this, msg, envId));
    }

    @Override // o23.a
    public void f(int i16, int i17, int i18, int i19, int i26, int i27) {
        w(new q(this, i16, i17, i18, i19, i26));
    }

    @Override // o23.a
    public void g(boolean z16) {
        y(new t(this, z16));
    }

    @Override // o23.a
    public void h(int i16, int i17, int i18, int i19, int i26, int i27) {
        w(new j(this, i16, i17, i18, i19, i26));
    }

    @Override // o23.a
    public void i(String logStr) {
        kotlin.jvm.internal.o.g(logStr, "logStr");
        y(new x(this, logStr));
    }

    @Override // o23.a
    public String k(String event, String data, String privateData) {
        l23.c0 c0Var;
        String strA;
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(privateData, "privateData");
        MBBuildConfig mBBuildConfig = this.f323885f;
        if (mBBuildConfig == null || (c0Var = (l23.c0) mBBuildConfig.f139135o.get(event)) == null) {
            return "{\"errMsg\":\"Not handled\", \"errCode\": -1}";
        }
        l23.d0 d0Var = (l23.d0) c0Var;
        d0Var.f295323a = mBBuildConfig.b();
        d0Var.o(this.f323898s);
        d0Var.f295325c = privateData;
        l23.a0 a0Var = new l23.a0(data);
        if (d0Var.n()) {
            og.h hVar = new og.h(new h(d0Var, a0Var));
            this.f323887h.post(hVar);
            strA = ((l23.a0) hVar.b()).a();
        } else {
            strA = d0Var.q(a0Var).a();
        }
        d0Var.f295323a = null;
        return strA;
    }

    @Override // o23.a
    public void l(int i16, float[] left, float[] top, float[] width, float[] height) {
        kotlin.jvm.internal.o.g(left, "left");
        kotlin.jvm.internal.o.g(top, "top");
        kotlin.jvm.internal.o.g(width, "width");
        kotlin.jvm.internal.o.g(height, "height");
        w(new o(this, i16, left, top, width, height));
    }

    public void n() {
        w(new c(this));
    }

    public void o(String event, String data) {
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(data, "data");
        w(new d(this, event, data));
    }

    @Override // o23.a
    public void onCreated() {
        z(new r(this));
    }

    @Override // o23.a
    public void onDestroy() {
        z(new s(this));
    }

    @Override // o23.a
    public void p(int i16, boolean z16) {
        w(new l(this, i16, z16));
    }

    public void q(String script, di5.l lVar) {
        kotlin.jvm.internal.o.g(script, "script");
        w(new e(this, lVar, script));
    }

    public void r() {
        w(new z(this));
    }

    public void s(int i16, Surface surface, int i17, int i18) {
        kotlin.jvm.internal.o.g(surface, "surface");
        w(new b0(this, i16, i17, i18, surface));
    }

    public void t(int i16, int i17, int i18, long j16, int[] pointerIds, float[] x16, float[] y16) {
        kotlin.jvm.internal.o.g(pointerIds, "pointerIds");
        kotlin.jvm.internal.o.g(x16, "x");
        kotlin.jvm.internal.o.g(y16, "y");
        w(new f0(this, i16, i17, i18, j16, pointerIds, x16, y16));
    }

    public void u(j23.q listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        y(new g0(this, listener));
    }

    public void v() {
        w(new h0(this));
    }

    public final void w(di5.a aVar) {
        if (this.f323893n == 16) {
            return;
        }
        this.f323888i.post(new i0(this, aVar));
    }

    public final void x(di5.a aVar) {
        this.f323887h.post(new k0(aVar));
    }

    public final void y(di5.a aVar) {
        if (this.f323893n == 16) {
            return;
        }
        this.f323888i.post(new k0(aVar));
    }

    public final void z(di5.a aVar) {
        if (this.f323893n == 16) {
            return;
        }
        this.f323888i.post(new j0(this, aVar));
    }
}
