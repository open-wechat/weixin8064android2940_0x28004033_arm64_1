package com.tencent.mm.plugin.webview.webcompt;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.s6;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.h2;
import qo4.i2;
import wq4.ex6;
import wq4.fx6;
import wq4.zr3;

/* loaded from: classes6.dex */
public final class f1 {

    /* renamed from: k */
    public static boolean f177614k;

    /* renamed from: p */
    public static i f177619p;

    /* renamed from: a */
    public final WeakReference f177622a;

    /* renamed from: b */
    public final s1 f177623b;

    /* renamed from: c */
    public boolean f177624c;

    /* renamed from: d */
    public final oh5.g f177625d;

    /* renamed from: e */
    public static final h0 f177608e = new h0(null);

    /* renamed from: f */
    public static final oh5.g f177609f = oh5.h.a(d0.f177589d);

    /* renamed from: g */
    public static final oh5.g f177610g = oh5.h.a(t.f177723d);

    /* renamed from: h */
    public static final oh5.g f177611h = oh5.h.a(c0.f177580d);

    /* renamed from: i */
    public static final oh5.g f177612i = oh5.h.a(g0.f177629d);

    /* renamed from: j */
    public static final oh5.g f177613j = oh5.h.a(e0.f177600d);

    /* renamed from: l */
    public static final q3 f177615l = new j(Looper.getMainLooper());

    /* renamed from: m */
    public static final oh5.g f177616m = oh5.h.a(b0.f177575d);

    /* renamed from: n */
    public static String f177617n = "";

    /* renamed from: o */
    public static final LinkedList f177618o = new LinkedList();

    /* renamed from: q */
    public static final String f177620q = vj0.b.D() + "webcompt_debug/";

    /* renamed from: r */
    public static final oh5.g f177621r = oh5.h.a(n.f177674d);

    public f1(WeakReference weakJsapi) {
        kotlin.jvm.internal.o.g(weakJsapi, "weakJsapi");
        this.f177622a = weakJsapi;
        this.f177623b = new s1();
        e eVarH = f177608e.h();
        eVarH.f177595a.clear();
        eVarH.f177596b.clear();
        this.f177625d = oh5.h.a(new e1(this));
    }

    public static final void a(f1 f1Var, i2 i2Var, j0 j0Var) {
        f1Var.getClass();
        i2Var.a(j0Var.f177644d + "_END", System.currentTimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:180:0x0317  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final oh5.l b(com.tencent.mm.plugin.webview.webcompt.f1 r25, lf0.g r26, wq4.zr3 r27) throws java.io.IOException, com.tencent.mm.plugin.webview.webcompt.i0 {
        /*
            Method dump skipped, instructions count: 913
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.webcompt.f1.b(com.tencent.mm.plugin.webview.webcompt.f1, lf0.g, wq4.zr3):oh5.l");
    }

    public static oh5.l j(Object obj, f1 f1Var, zr3 zr3Var, String str, int i16, f fVar, d dVar, int i17, Object obj2) throws IOException, i0 {
        oh5.l lVar;
        f fVar2 = (i17 & 16) != 0 ? f.f177602d : fVar;
        d dVar2 = (i17 & 32) != 0 ? d.f177583d : dVar;
        Objects.toString(obj);
        try {
            if (obj instanceof r6) {
                lVar = new oh5.l(((r6) obj).o(), s6.b((r6) obj, null, 1, null));
            } else if (obj instanceof URL) {
                String string = obj.toString();
                Charset charset = wk5.c.f393260a;
                InputStream inputStreamOpenStream = ((URL) obj).openStream();
                try {
                    kotlin.jvm.internal.o.d(inputStreamOpenStream);
                    byte[] bArrC = ai5.a.c(inputStreamOpenStream);
                    ai5.b.a(inputStreamOpenStream, null);
                    lVar = new oh5.l(string, new String(bArrC, charset));
                    f1Var.f177623b.a(b.f177559i);
                } finally {
                }
            } else {
                lVar = new oh5.l("", "");
            }
            f1Var.f177623b.a(b.B);
            f177608e.h().f177596b.add(new g(wk5.i0.v((String) lVar.f319907d, f177620q, "", false, 4, null), fVar2, dVar2));
            return lVar;
        } catch (Exception e16) {
            if (obj instanceof URL) {
                f1Var.f177623b.a(b.f177560m);
            }
            f1Var.f177623b.a(b.C);
            f1Var.f177623b.a(b.f177562o);
            String name = zr3Var.f416346d;
            kotlin.jvm.internal.o.f(name, "name");
            throw new i0(i16, name, "load " + str + " fail:" + obj + ", " + e16);
        }
    }

    public final void c(com.tencent.mm.plugin.appbrand.jsruntime.r rVar, zr3 zr3Var, long j16, boolean z16) {
        StringBuilder sb6 = new StringBuilder("WeixinWebCompt.config({resume:");
        sb6.append(z16);
        sb6.append(", debug:");
        boolean z17 = false;
        if (l1.a().f("debug")) {
            z17 = l1.a().getBoolean("debug", false);
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        sb6.append(z17);
        sb6.append(", iframeUrlPattern:'");
        sb6.append((String) ((oh5.n) f177610g).getValue());
        sb6.append("', configFinishTs:");
        sb6.append(j16);
        sb6.append(", bizReportId:");
        sb6.append(zr3Var.f416351i);
        sb6.append(", options:");
        sb6.append(zr3Var.f416352m);
        sb6.append("})");
        h(rVar, sb6.toString());
        m2.j("MicroMsg.WebComponent", "WeixinWebCompt.config:" + zr3Var.f416352m, null);
    }

    public final void d(String appId, String url, zr3 webCompt, i2 performanceHelper, boolean z16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(webCompt, "webCompt");
        kotlin.jvm.internal.o.g(performanceHelper, "performanceHelper");
        l(performanceHelper, j0.f177638e);
        this.f177623b.a(b.f177567t);
        String str = webCompt.f416346d;
        m2.j("MicroMsg.WebComponent", "createJsContext " + str, null);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = u0.f177746d;
        h2 h2Var = h2.f293122d;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
        int i16 = kotlinx.coroutines.q0.J0;
        kotlinx.coroutines.l.d(h2Var, o0Var.plus(new n0(kotlinx.coroutines.p0.f293213d, this, h0Var)), null, new t0(z16, this, performanceHelper, webCompt, str, appId, url, h0Var, null), 2, null);
    }

    public final void e(String webCompt, String event, String str) {
        kotlin.jvm.internal.o.g(webCompt, "webCompt");
        kotlin.jvm.internal.o.g(event, "event");
        if (x8.K0(event)) {
            m2.s("MicroMsg.WebComponent", "dispatch event is null", null);
            return;
        }
        ah0.v.V(new v0(this, webCompt, event, str));
        this.f177623b.a(b.N);
    }

    public final com.tencent.mm.plugin.appbrand.jsruntime.r f(String webCompt) {
        kotlin.jvm.internal.o.g(webCompt, "webCompt");
        k0 k0Var = (k0) k().get(webCompt);
        if (k0Var != null) {
            return k0Var.a();
        }
        return null;
    }

    public final void g(String webCompt, String errMsg, String str, int i16, int i17) {
        String str2;
        kotlin.jvm.internal.o.g(webCompt, "webCompt");
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        k0 k0Var = (k0) k().get(webCompt);
        if (k0Var != null) {
            ex6 ex6Var = new ex6();
            ex6Var.f398597d = errMsg;
            ex6Var.f398598e = str;
            ex6Var.f398599f = i16;
            ex6Var.f398600g = i17;
            gj4.m mVar = (gj4.m) this.f177622a.get();
            if (mVar == null || (str2 = mVar.f247424b) == null) {
                str2 = "";
            }
            ex6Var.f398601h = str2;
            ex6Var.f398602i = k0Var.f177656h;
            ex6Var.f398603m = k0Var.f177655g;
            ex6Var.f398604n = webCompt;
            ex6Var.f398605o = ((Number) ((oh5.n) f177608e.j().f177634b).getValue()).intValue();
            ex6Var.f398606p = k0Var.f177658j;
            ex6Var.f398607q = k0Var.f177659k;
            this.f177623b.a(b.L);
            com.tencent.mm.ipcinvoker.wx_extension.x xVar = (com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class);
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66574a = ex6Var;
            lVar.f66575b = new fx6();
            lVar.f66576c = "/cgi-bin/mmbiz-bin/webcompt/reportjserr";
            lVar.f66577d = 2914;
            lVar.f66578e = 0;
            lVar.f66579f = 0;
            ((z30.i) xVar).aa(lVar.a(), new w0(this));
        }
    }

    public final void h(com.tencent.mm.plugin.appbrand.jsruntime.r rVar, String str) {
        ((com.tencent.mm.plugin.appbrand.jsruntime.n) rVar).evaluateJavascript(str, null);
    }

    public final Object i(String str, String str2, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        this.f177623b.a(b.f177571x);
        m2.j("MicroMsg.WebComponent", "start geta8key:" + str, null);
        com.tencent.mm.plugin.webview.permission.d dVar = new com.tencent.mm.plugin.webview.permission.d();
        gj4.m mVar = (gj4.m) this.f177622a.get();
        String str3 = mVar != null ? (String) mVar.f247429g.get("srcUsername") : null;
        if (str3 == null) {
            str3 = "";
        }
        dVar.f173332f = str3;
        a1 a1Var = new a1(nVar, dVar, this, str2);
        synchronized (dVar) {
            synchronized (dVar) {
                dVar.t(str, false, -1, a1Var);
            }
            Object objA = nVar.a();
            uh5.a aVar = uh5.a.f373049d;
            return objA;
        }
        Object objA2 = nVar.a();
        uh5.a aVar2 = uh5.a.f373049d;
        return objA2;
    }

    public final l0 k() {
        return (l0) ((oh5.n) this.f177625d).getValue();
    }

    public final void l(i2 i2Var, j0 j0Var) {
        i2Var.a(j0Var.f177644d + "_START", System.currentTimeMillis());
    }

    public final String m(c cVar) {
        Map map = cVar.f177579c;
        gj4.m mVar = (gj4.m) this.f177622a.get();
        String str = mVar != null ? mVar.f247424b : null;
        if (str == null) {
            str = "";
        }
        map.put("User-agent", str);
        String string = new lf0.g(map).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        StringBuilder sb6 = new StringBuilder("{clientVersion:");
        String CLIENT_VERSION = com.tencent.mm.sdk.platformtools.z.f182622g;
        kotlin.jvm.internal.o.f(CLIENT_VERSION, "CLIENT_VERSION");
        sb6.append(a.c(CLIENT_VERSION));
        sb6.append(",headers:");
        sb6.append(string);
        sb6.append(",fullUrl:");
        sb6.append(a.c(cVar.f177578b));
        sb6.append('}');
        return sb6.toString();
    }
}
