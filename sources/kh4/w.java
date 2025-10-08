package kh4;

import android.webkit.ValueCallback;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.appbrand.v8.IJSRuntime$Config;
import com.tencent.mm.plugin.appbrand.appcache.u3;
import com.tencent.mm.plugin.appbrand.appcache.v3;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class w extends com.tencent.mm.plugin.appbrand.jsruntime.o0 implements jh4.c {
    public static final String A;
    public static final mn0.i B;

    /* renamed from: y */
    public static final n f289556y = new n(null);

    /* renamed from: z */
    public static final oh5.g f289557z = oh5.h.a(k.f289534d);

    /* renamed from: w */
    public boolean f289563w;

    /* renamed from: r */
    public final HashMap f289558r = new HashMap();

    /* renamed from: s */
    public final oh5.g f289559s = oh5.h.a(new q(this));

    /* renamed from: t */
    public final oh5.g f289560t = oh5.h.a(new v(this));

    /* renamed from: u */
    public final oh5.g f289561u = oh5.h.a(new u(this));

    /* renamed from: v */
    public final HashMap f289562v = new HashMap();

    /* renamed from: x */
    public final oh5.g f289564x = oh5.h.a(r.f289546d);

    static {
        String str = vj0.b.D() + "jsengine/pkg";
        m2.j("DEBUG_PATH", "WebCanvas debug path = " + str, null);
        A = str;
        B = new mn0.i(1);
    }

    public static void L0(w wVar, com.tencent.mm.plugin.appbrand.jsruntime.r context, String name, String str, di5.l lVar, i iVar, int i16, Object obj) {
        i iVar2;
        h0 h0Var;
        i iVar3;
        String str2;
        int i17;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: configClient");
        }
        String type = (i16 & 4) != 0 ? "unspecified" : str;
        i iVar4 = (i16 & 16) != 0 ? null : iVar;
        wVar.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(type, "type");
        if (wVar.f289563w) {
            m2.s("MicroMsg.WebJsEngine", "configClient but engine destroyed", null);
            return;
        }
        if (iVar4 == null) {
            try {
                iVar2 = new i("wx97b7aebac2183fd2", ((lh4.y) wVar).M0(type).getLong("idKey"));
            } catch (Exception e16) {
                m2.n("MicroMsg.WebJsEngine", e16, "configClient getClientInfo err", new Object[0]);
                String message = e16.getMessage();
                ql3.f.INSTANCE.c(20821, "ClientInfo", name, message != null ? wk5.i0.s(message, ',', '.', false, 4, null) : null);
                return;
            }
        } else {
            iVar2 = iVar4;
        }
        h0 h0Var2 = new h0(iVar2.f289528b, g0.f289517f);
        try {
            ((lh4.y) wVar).F.a(new k0());
            lf0.g gVarM0 = wVar.M0(type);
            h0Var2.a(new d0());
            h0Var = h0Var2;
            iVar3 = iVar2;
            str2 = "MicroMsg.WebJsEngine";
            i17 = 0;
            try {
                Q0(wVar, gVarM0, context, h0Var2, false, name, iVar2.f289527a, null, 36, null);
                h0Var.a(new e0());
                ((lh4.y) wVar).F.a(new l0());
            } catch (Exception e17) {
                e = e17;
                ((lh4.y) wVar).F.a(new i0());
                h0Var.a(new y());
                String str3 = "type=" + type + ", " + e.getMessage();
                ql3.f.INSTANCE.c(20821, iVar3.f289527a, name, str3 != null ? wk5.i0.s(str3, ',', '.', false, 4, null) : null);
                m2.n(str2, e, "configClient engineContext err", new Object[i17]);
            }
        } catch (Exception e18) {
            e = e18;
            h0Var = h0Var2;
            iVar3 = iVar2;
            str2 = "MicroMsg.WebJsEngine";
            i17 = 0;
        }
    }

    public static /* synthetic */ void Q0(w wVar, lf0.g gVar, com.tencent.mm.plugin.appbrand.jsruntime.r rVar, h0 h0Var, boolean z16, String str, String str2, di5.l lVar, int i16, Object obj) throws Exception {
        String str3;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setup");
        }
        boolean z17 = (i16 & 4) != 0 ? false : z16;
        if ((i16 & 8) != 0) {
            String string = gVar.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            str3 = string;
        } else {
            str3 = str;
        }
        wVar.P0(gVar, rVar, h0Var, z17, str3, (i16 & 16) != 0 ? "wxfedb0854e2b1820d" : str2, (i16 & 32) != 0 ? null : lVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.o0, com.tencent.mm.plugin.appbrand.jsruntime.b
    public fk.p G0(IJSRuntime$Config iJSRuntime$Config) {
        ((xr.k) ((e) bv4.n0.c(e.class))).getClass();
        com.tencent.mm.plugin.appbrand.jsruntime.n0.b();
        if (iJSRuntime$Config == null) {
            iJSRuntime$Config = new IJSRuntime$Config();
        }
        iJSRuntime$Config.f51300k = "WebPrefetcherJsEngine#";
        r6 r6Var = new r6(vj0.b.e() + "webservice/codecache");
        if (!r6Var.m()) {
            r6Var.H();
        }
        iJSRuntime$Config.f51290a = r6Var.t();
        iJSRuntime$Config.f51293d = null;
        return super.G0(iJSRuntime$Config);
    }

    public abstract lf0.g M0(String str);

    public abstract u3 N0();

    public final void O0(String target, String func, List list, di5.l callback) {
        kotlin.jvm.internal.o.g(target, "target");
        kotlin.jvm.internal.o.g(func, "func");
        kotlin.jvm.internal.o.g(callback, "callback");
        StringBuilder sb6 = new StringBuilder("invokeMethod('");
        sb6.append(func);
        sb6.append("', { target: '");
        sb6.append(target);
        sb6.append("', data: { params: ");
        sb6.append(list != null ? ph5.n0.e0(list, ",", "[", "]", 0, null, m.f289537d, 24, null) : "[]");
        sb6.append("}})");
        evaluateJavascript(sb6.toString(), new s(callback));
    }

    public final void P0(lf0.g gVar, com.tencent.mm.plugin.appbrand.jsruntime.r context, h0 clientReporter, boolean z16, String name, String appId, di5.l lVar) throws Exception {
        int i16;
        String str;
        String strS;
        h0 h0Var;
        String str2;
        int i17;
        String str3;
        String str4;
        lf0.e jSONArray;
        Integer num;
        com.tencent.mm.plugin.appbrand.jsruntime.r rVarJ0;
        kotlin.jvm.internal.o.g(gVar, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(clientReporter, "clientReporter");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(appId, "appId");
        if (this.f289563w) {
            m2.s("MicroMsg.WebJsEngine", "setup but engine destroyed", null);
            return;
        }
        String str5 = name + " :" + context.o();
        try {
        } catch (Exception e16) {
            e = e16;
            i16 = 0;
            str = str5;
            strS = null;
            h0Var = clientReporter;
            str2 = name;
            i17 = 20821;
            str3 = "MicroMsg.WebJsEngine";
            str4 = appId;
        }
        try {
            context.setJsExceptionHandler(new t(str5, clientReporter, this, context, name, appId));
            new jh4.g(str5).a(context);
            try {
                boolean zHas = gVar.has("dependencies");
                HashMap map = this.f289558r;
                if (zHas && (jSONArray = gVar.getJSONArray("dependencies")) != null) {
                    int length = jSONArray.length();
                    for (int i18 = 0; i18 < length; i18++) {
                        String string = jSONArray.getString(i18);
                        if (map.containsKey(string)) {
                            num = (Integer) map.get(string);
                        } else {
                            HashMap map2 = this.f289562v;
                            num = map2.containsKey(string) ? (Integer) map2.get(string) : null;
                        }
                        if (num != null && (rVarJ0 = J0(num.intValue())) != null) {
                            ((com.tencent.mm.plugin.appbrand.jsruntime.n) rVarJ0).C0(context, string);
                        }
                    }
                }
                try {
                    String string2 = gVar.getString(ConstantsKinda.INTENT_LITEAPP_PATH);
                    if (this.f289563w) {
                        m2.s("MicroMsg.WebJsEngine", "setup but engine destroyed", null);
                        return;
                    }
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    URL url = new URL("https://ws/lib" + string2);
                    kotlin.jvm.internal.o.d(string2);
                    ((com.tencent.mm.plugin.appbrand.jsruntime.n) context).T(url, LiteAppCenter.FRAMEWORK_TYPE_BASE + ':' + URLEncoder.encode(string2), String.valueOf(((Number) ((oh5.n) this.f289561u).getValue()).intValue()), 0, v3.a(N0(), string2), lVar != null ? new s(lVar) : null);
                    if (z16) {
                        String string3 = gVar.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                        kotlin.jvm.internal.o.f(string3, "getString(...)");
                        map.put(string3, Integer.valueOf(context.o()));
                    }
                    m2.j("MicroMsg.WebJsEngine", "client setup succ " + str5 + " from " + string2, null);
                } catch (Exception e17) {
                    clientReporter.a(new b0());
                    String message = e17.getMessage();
                    ql3.f.INSTANCE.c(20821, appId, name, message != null ? wk5.i0.s(message, ',', '.', false, 4, null) : null);
                    m2.n("MicroMsg.WebJsEngine", e17, "context setup inject script ".concat(str5), new Object[0]);
                    throw e17;
                }
            } catch (Exception e18) {
                clientReporter.a(new x());
                String message2 = e18.getMessage();
                ql3.f.INSTANCE.c(20821, appId, name, message2 != null ? wk5.i0.s(message2, ',', '.', false, 4, null) : null);
                m2.n("MicroMsg.WebJsEngine", e18, "context setup dependencies ".concat(str5), new Object[0]);
                throw e18;
            }
        } catch (Exception e19) {
            e = e19;
            h0Var = clientReporter;
            str2 = name;
            str4 = appId;
            str3 = "MicroMsg.WebJsEngine";
            str = str5;
            strS = null;
            i17 = 20821;
            i16 = 0;
            h0Var.a(new z());
            m2.n(str3, e, "context setup jsapi " + str, new Object[i16]);
            String message3 = e.getMessage();
            if (message3 != null) {
                strS = wk5.i0.s(message3, ',', '.', false, 4, null);
            }
            ql3.f.INSTANCE.c(i17, str4, str2, strS);
            throw e;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.b, com.tencent.mm.plugin.appbrand.jsruntime.n, com.tencent.mm.plugin.appbrand.jsruntime.t
    public void destroy() {
        this.f289563w = true;
        super.destroy();
    }

    @Override // jh4.c
    public void u(String eventType, String event, ValueCallback valueCallback) {
        kotlin.jvm.internal.o.g(eventType, "eventType");
        kotlin.jvm.internal.o.g(event, "event");
        if (kotlin.jvm.internal.o.b(eventType, "")) {
            m2.j("MicroMsg.WebJsEngine", "skip dispath", null);
            return;
        }
        evaluateJavascript("dispatchEvent('" + eventType + "', " + event + ')', valueCallback);
        if (wk5.i0.w(eventType, "touch", false) || kotlin.jvm.internal.o.b(eventType, "scroll")) {
            return;
        }
        kotlin.jvm.internal.o.b(eventType, StateEvent.Name.MESSAGE);
    }
}
