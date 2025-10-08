package p23;

import android.os.Handler;
import android.os.Looper;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.u3;
import java.util.HashMap;
import java.util.List;
import q23.h1;

/* loaded from: classes8.dex */
public final class a1 implements o23.b, j23.x {

    /* renamed from: a, reason: collision with root package name */
    public final MBBuildConfig f323778a;

    /* renamed from: b, reason: collision with root package name */
    public final j23.w f323779b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.l f323780c;

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f323781d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f323782e;

    /* renamed from: f, reason: collision with root package name */
    public h1 f323783f;

    /* renamed from: g, reason: collision with root package name */
    public final Handler f323784g;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f323785h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f323786i;

    public a1(MBBuildConfig config, j23.w delegate, di5.l instanceToClientMgr, di5.l markHookBiz) {
        kotlin.jvm.internal.o.g(config, "config");
        kotlin.jvm.internal.o.g(delegate, "delegate");
        kotlin.jvm.internal.o.g(instanceToClientMgr, "instanceToClientMgr");
        kotlin.jvm.internal.o.g(markHookBiz, "markHookBiz");
        this.f323778a = config;
        this.f323779b = delegate;
        this.f323780c = instanceToClientMgr;
        this.f323781d = markHookBiz;
        this.f323782e = oh5.h.a(new v0(this));
        this.f323784g = new Handler(Looper.getMainLooper());
        this.f323785h = new HashMap();
        this.f323786i = new HashMap();
    }

    @Override // o23.a
    public void a(int i16, String msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // o23.a
    public void b() {
        this.f323779b.b();
    }

    @Override // o23.a
    public synchronized void c(int i16) {
        u3 u3Var;
        this.f323779b.getClass();
        String str = (String) this.f323786i.remove(Integer.valueOf(i16));
        if (str != null && (u3Var = (u3) ((oh5.l) this.f323780c.invoke(str)).f319908e) != null) {
            u3Var.x8(str, i16);
        }
        this.f323785h.remove(Integer.valueOf(i16));
    }

    @Override // o23.a
    public void d(String event, String data, String privateData, int i16) throws IllegalAccessException, InstantiationException {
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(privateData, "privateData");
        MBBuildConfig mBBuildConfig = this.f323778a;
        l23.c0 c0Var = (l23.c0) mBBuildConfig.f139135o.get(event);
        if (c0Var != null) {
            l23.b0 b0VarQ = ((l23.b0) c0Var).q();
            b0VarQ.f295323a = mBBuildConfig.b();
            b0VarQ.o((m23.c) ((oh5.n) this.f323782e).getValue());
            b0VarQ.f295320d = new s0(this, i16);
            l23.a0 a0Var = new l23.a0(data);
            if (b0VarQ.n()) {
                this.f323784g.post(new t0(b0VarQ, a0Var));
            } else {
                b0VarQ.s(a0Var);
            }
        }
    }

    @Override // o23.a
    public void e(String envId, String msg) {
        kotlin.jvm.internal.o.g(envId, "envId");
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f323779b.e(envId, msg);
    }

    @Override // o23.a
    public synchronized void f(int i16, int i17, int i18, int i19, int i26, int i27) {
        oh5.f0 f0Var;
        String str = (String) this.f323786i.get(Integer.valueOf(i16));
        if (str != null) {
            u3 u3Var = (u3) ((oh5.l) this.f323780c.invoke(str)).f319908e;
            if (u3Var != null) {
                u3Var.Af(str, i16, i17, i18, i19, i26, i27);
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
            }
        }
        List list = (List) this.f323785h.get(Integer.valueOf(i16));
        if (list != null) {
            list.add(new z0(this, i16, i17, i18, i19, i26, i27));
        }
    }

    @Override // o23.a
    public void g(boolean z16) {
    }

    @Override // o23.a
    public synchronized void h(int i16, int i17, int i18, int i19, int i26, int i27) {
        this.f323779b.getClass();
        this.f323785h.put(Integer.valueOf(i16), ph5.c0.k(new w0(this, i16, i17, i18, i19, i26, i27)));
    }

    @Override // o23.a
    public void i(String logStr) {
        kotlin.jvm.internal.o.g(logStr, "logStr");
    }

    @Override // o23.a
    public String k(String event, String data, String privateData) {
        String strA;
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(privateData, "privateData");
        MBBuildConfig mBBuildConfig = this.f323778a;
        l23.c0 c0Var = (l23.c0) mBBuildConfig.f139135o.get(event);
        if (c0Var == null) {
            return "{\"errMsg\":\"Not handled\", \"errCode\": -1}";
        }
        l23.d0 d0Var = (l23.d0) c0Var;
        d0Var.f295323a = mBBuildConfig.b();
        d0Var.o((m23.c) ((oh5.n) this.f323782e).getValue());
        l23.a0 a0Var = new l23.a0(data);
        if (d0Var.n()) {
            og.h hVar = new og.h(new u0(d0Var, a0Var));
            this.f323784g.post(hVar);
            strA = ((l23.a0) hVar.b()).a();
        } else {
            strA = d0Var.q(a0Var).a();
        }
        d0Var.f295323a = null;
        return strA;
    }

    @Override // o23.a
    public synchronized void l(int i16, float[] left, float[] top, float[] width, float[] height) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(left, "left");
        kotlin.jvm.internal.o.g(top, "top");
        kotlin.jvm.internal.o.g(width, "width");
        kotlin.jvm.internal.o.g(height, "height");
        String str = (String) this.f323786i.get(Integer.valueOf(i16));
        if (str != null) {
            u3 u3Var = (u3) ((oh5.l) this.f323780c.invoke(str)).f319908e;
            if (u3Var != null) {
                u3Var.e9(str, i16, left, top, width, height);
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
            }
        }
        List list = (List) this.f323785h.get(Integer.valueOf(i16));
        if (list != null) {
            list.add(new y0(this, i16, left, top, width, height));
        }
    }

    @Override // o23.a
    public void onCreated() {
        this.f323779b.onCreated();
    }

    @Override // o23.a
    public void onDestroy() {
        this.f323779b.onDestroy();
    }

    @Override // o23.a
    public synchronized void p(int i16, boolean z16) {
        oh5.f0 f0Var;
        this.f323779b.i(i16);
        String str = (String) this.f323786i.get(Integer.valueOf(i16));
        if (str != null) {
            u3 u3Var = (u3) ((oh5.l) this.f323780c.invoke(str)).f319908e;
            if (u3Var != null) {
                u3Var.A7(str, i16, z16);
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
            }
        }
        List list = (List) this.f323785h.get(Integer.valueOf(i16));
        if (list != null) {
            list.add(new x0(this, i16, z16));
        }
    }
}
