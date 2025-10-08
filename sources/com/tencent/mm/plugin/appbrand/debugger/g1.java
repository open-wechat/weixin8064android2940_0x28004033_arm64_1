package com.tencent.mm.plugin.appbrand.debugger;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.widget.ImageView;
import android.widget.TextView;
import com.eclipsesource.mmv8.V8Inspector;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.AppBrandNetWorkReqHeaderReceivedEvent;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.utils.w2;
import com.tencent.mm.plugin.appbrand.we;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.as6;
import wq4.cs6;
import wq4.ds6;
import wq4.fr6;
import wq4.hr6;
import wq4.jr6;
import wq4.mr6;
import wq4.nd3;
import wq4.od3;
import wq4.pr6;
import wq4.qr6;
import wq4.tr6;
import wq4.ur6;
import wq4.xr6;

/* loaded from: classes8.dex */
public class g1 implements com.tencent.mm.plugin.appbrand.jsruntime.t, com.tencent.mm.plugin.appbrand.profile.b {

    /* renamed from: d */
    public a1 f73325d;

    /* renamed from: e */
    public String f73326e;

    /* renamed from: f */
    public Activity f73327f;

    /* renamed from: g */
    public x1 f73328g;

    /* renamed from: i */
    public com.tencent.luggage.sdk.jsapi.component.service.x f73330i;

    /* renamed from: m */
    public l2 f73331m;

    /* renamed from: h */
    public final n1 f73329h = new n1();

    /* renamed from: n */
    public boolean f73332n = false;

    /* renamed from: o */
    public boolean f73333o = false;

    /* renamed from: p */
    public final ia1.o0 f73334p = new e1(this);

    public g1() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        new IListener<AppBrandNetWorkReqHeaderReceivedEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.debugger.RemoteDebugJsEngine$4
            {
                this.__eventId = -1286330970;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws JSONException {
                dl.u uVar;
                AppBrandNetWorkReqHeaderReceivedEvent appBrandNetWorkReqHeaderReceivedEvent = (AppBrandNetWorkReqHeaderReceivedEvent) iEvent;
                if (appBrandNetWorkReqHeaderReceivedEvent != null && (uVar = appBrandNetWorkReqHeaderReceivedEvent.f51327g) != null && uVar.f214192c != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    g1 g1Var = this.f73161d;
                    if (g1Var.f73325d.f73180g.f73209g == 1) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("api_name", uVar.f214190a);
                            jSONObject.put("task_id", uVar.f214191b);
                            jSONObject.put("request_headers", uVar.f214192c.toString());
                            jSONObject.put(AppMeasurement.Param.TIMESTAMP, jCurrentTimeMillis);
                            n1 n1Var = g1Var.f73329h;
                            if (n1Var != null) {
                                n1Var.f73381b.f73174a.getF139120e().evaluateJavascript("typeof DebuggerConnection.onReceiveNetworkHeader === 'function' && DebuggerConnection.onReceiveNetworkHeader('" + w2.a(jSONObject.toString()) + "')", null);
                            }
                        } catch (Exception e16) {
                            m2.m("MicroMsg.RemoteDebugJsEngine", "", e16);
                        }
                    } else {
                        qr6 qr6Var = new qr6();
                        qr6Var.f408475d = uVar.f214190a;
                        qr6Var.f408476e = uVar.f214191b;
                        qr6Var.f408477f = uVar.f214192c.toString();
                        qr6Var.f408478g = jCurrentTimeMillis;
                        g1Var.Z(qr6Var, "networkDebugAPI");
                    }
                }
                return true;
            }
        }.alive();
    }

    public static void J(g1 g1Var, ds6 ds6Var, hr6 hr6Var) {
        if (y1.c(g1Var.f73325d, hr6Var, ds6Var.f397608d, g1Var.f73331m, g1Var.f73329h)) {
            m2.j("MicroMsg.RemoteDebugJsEngine", "onLogin ", null);
            ur6 ur6Var = ds6Var.f397609e;
            if (ur6Var == null) {
                m2.e("MicroMsg.RemoteDebugJsEngine", "onLogin room info is null", null);
                return;
            }
            if (ur6Var.f411915d) {
                g1Var.f73325d.getClass();
                g1Var.X();
                return;
            }
            m2.j("MicroMsg.RemoteDebugJsEngine", "joinRoom", null);
            g1Var.f73325d.e(2);
            as6 as6Var = new as6();
            a1 a1Var = g1Var.f73325d;
            as6Var.f395093d = a1Var.f73175b;
            b1 b1Var = a1Var.f73180g;
            as6Var.f395095f = b1Var.f73203a;
            as6Var.f395094e = "";
            as6Var.f395096g = b1Var.f73204b;
            g1Var.f73328g.b(y1.b(1003, as6Var));
        }
    }

    public static void u(g1 g1Var) {
        ICommLibReader iCommLibReaderZ = g1Var.f73330i.z();
        xr6 xr6Var = new xr6();
        jr6 jr6Var = new jr6();
        xr6Var.f414599e = jr6Var;
        v0 v0Var = (v0) g1Var.f73330i.H0(v0.class);
        if (v0Var != null) {
            xr6Var.f414600f = v0Var.v();
        }
        xr6Var.f414602h = g1Var.f73330i.I0().i0().f258277r.f71012md5;
        xr6Var.f414603i = 1;
        String strN = g1Var.f73330i.z().n("WAServiceMainContext.js");
        if (!x8.K0(strN)) {
            xr6Var.f414601g = rj.k.g(strN.getBytes());
        }
        jr6Var.f402655h = iCommLibReaderZ.i();
        jr6Var.f402652e = vn.q.f384894c;
        jr6Var.f402651d = vn.q.f384895d;
        jr6Var.f402654g = com.tencent.mm.sdk.platformtools.a0.a(g1Var.f73327f, com.tencent.mm.sdk.platformtools.z.f182623h);
        jr6Var.f402653f = vn.q.f384897f;
        jr6Var.f402657m = g1Var.f73327f.getResources().getDisplayMetrics().density;
        jr6Var.f402656i = g1Var.f73327f.getResources().getDisplayMetrics().widthPixels / jr6Var.f402657m;
        if (g1Var.f73330i.m0(com.tencent.luggage.sdk.jsapi.component.b.class) != null && ((com.tencent.luggage.sdk.jsapi.component.b) g1Var.f73330i.m0(com.tencent.luggage.sdk.jsapi.component.b.class)).L != null) {
            jr6Var.f402658n = ((com.tencent.luggage.sdk.jsapi.component.b) g1Var.f73330i.m0(com.tencent.luggage.sdk.jsapi.component.b.class)).L.getUserAgentString();
        }
        tr6 tr6Var = new tr6();
        g1Var.f73329h.getClass();
        tr6Var.f410996d = "WeixinJSCore";
        HashMap map = (HashMap) n1.f73379m;
        for (String str : map.keySet()) {
            if (((String[]) map.get(str)).length > 5) {
                m2.e("MicroMsg.RemoteDebugMsgMrg", "Interface method only support five arguments!", null);
            } else {
                pr6 pr6Var = new pr6();
                pr6Var.f407590d = str;
                for (int i16 = 0; i16 < ((String[]) map.get(str)).length; i16++) {
                    pr6Var.f407591e.add(((String[]) map.get(str))[i16]);
                }
                tr6Var.f410997e.add(pr6Var);
            }
        }
        xr6Var.f414598d = tr6Var;
        g1Var.Z(xr6Var, "setupContext");
    }

    public static void v(g1 g1Var) {
        String str;
        g1Var.getClass();
        m2.j("MicroMsg.RemoteDebugJsEngine", "login", null);
        g1Var.f73325d.e(1);
        cs6 cs6Var = new cs6();
        a1 a1Var = g1Var.f73325d;
        cs6Var.f396751d = a1Var.f73175b;
        synchronized (a1Var) {
            str = a1Var.f73176c;
        }
        cs6Var.f396752e = str;
        g1Var.f73328g.b(y1.b(1002, cs6Var));
    }

    public final void N() {
        if (this.f73328g == null) {
            x1 x1Var = new x1((ia1.a) this.f73330i.b(ia1.a.class));
            this.f73328g = x1Var;
            a1 a1Var = this.f73325d;
            l2 l2Var = this.f73331m;
            n1 n1Var = this.f73329h;
            n1Var.f73380a = x1Var;
            n1Var.f73381b = a1Var;
            n1Var.f73382c = l2Var;
            V8Inspector.setServer(new o1(n1Var));
        }
        this.f73332n = false;
        boolean zIsEmpty = TextUtils.isEmpty(this.f73325d.f73197x);
        ia1.o0 o0Var = this.f73334p;
        if (!zIsEmpty) {
            m2.j("MicroMsg.RemoteDebugJsEngine", "connect wsEndpoint url:%s", this.f73325d.f73197x);
            this.f73328g.a(this.f73325d.f73197x, o0Var);
            return;
        }
        if (!(this.f73325d.f73180g.f73205c == 3)) {
            this.f73328g.a("wss://wxagame.weixin.qq.com/remote/", o0Var);
            return;
        }
        this.f73328g.a("ws://localhost:" + this.f73325d.f73180g.f73206d, o0Var);
    }

    public void R(a1 a1Var, boolean z16, boolean z17) {
        String str;
        this.f73333o = z17;
        n1 n1Var = this.f73329h;
        n1Var.f73384e = z17;
        this.f73325d = a1Var;
        com.tencent.luggage.sdk.jsapi.component.service.x xVar = a1Var.f73174a;
        this.f73330i = xVar;
        this.f73327f = (Activity) xVar.getF139119d();
        l2 l2Var = new l2(this.f73327f, this.f73325d, new c1(this));
        this.f73331m = l2Var;
        ge.n nVarI0 = this.f73330i.I0();
        l2Var.f73359e = nVarI0.f70478r;
        if (l2Var.getParent() instanceof ViewGroup) {
            ((ViewGroup) l2Var.getParent()).removeView(l2Var);
        }
        we.RemoteDebugFloatView.a(nVarI0, l2Var);
        RemoteDebugMoveView remoteDebugMoveView = (RemoteDebugMoveView) LayoutInflater.from(l2Var.getContext()).inflate(R.layout.gt, (ViewGroup) null);
        l2Var.f73360f = remoteDebugMoveView;
        l2Var.f73363i = (TextView) remoteDebugMoveView.findViewById(R.id.zy);
        l2Var.f73362h = (TextView) l2Var.f73360f.findViewById(R.id.a07);
        l2Var.f73364m = (TextView) l2Var.f73360f.findViewById(R.id.a02);
        l2Var.f73365n = (TextView) l2Var.f73360f.findViewById(R.id.a04);
        l2Var.f73366o = (TextView) l2Var.f73360f.findViewById(R.id.a01);
        l2Var.f73367p = (TextView) l2Var.f73360f.findViewById(R.id.zw);
        l2Var.f73368q = (TextView) l2Var.f73360f.findViewById(R.id.a00);
        l2Var.f73370s = (ImageView) l2Var.f73360f.findViewById(R.id.zx);
        l2Var.f73369r = (ImageView) l2Var.f73360f.findViewById(R.id.a05);
        l2Var.f73371t = l2Var.f73360f.findViewById(R.id.zz);
        l2Var.d();
        TextView textView = l2Var.f73366o;
        View.OnClickListener onClickListener = l2Var.f73375x;
        textView.setOnClickListener(onClickListener);
        l2Var.f73367p.setOnClickListener(onClickListener);
        l2Var.f73365n.setOnClickListener(onClickListener);
        l2Var.postDelayed(new b2(l2Var), 100L);
        if (this.f73328g == null) {
            x1 x1Var = new x1((ia1.a) this.f73330i.b(ia1.a.class));
            this.f73328g = x1Var;
            a1 a1Var2 = this.f73325d;
            l2 l2Var2 = this.f73331m;
            n1Var.f73380a = x1Var;
            n1Var.f73381b = a1Var2;
            n1Var.f73382c = l2Var2;
            V8Inspector.setServer(new o1(n1Var));
        }
        if (z16) {
            l2 l2Var3 = this.f73331m;
            l2Var3.getClass();
            x3.h(new c2(l2Var3));
            x3.h(new f2(l2Var3));
            m2.j("MicroMsg.RemoteDebugMsgMrg", "sendClientNavigatorEvent  event:%s", "relaunched");
            fr6 fr6Var = new fr6();
            fr6Var.f399340d = "relaunched";
            n1Var.h(y1.e(fr6Var, n1Var.f73381b, "clientNavigatorEvent"));
            return;
        }
        N();
        a1 a1Var3 = this.f73325d;
        synchronized (a1Var3) {
            str = a1Var3.f73176c;
        }
        if (x8.K0(str)) {
            m2.j("MicroMsg.RemoteDebugJsEngine", "getRemoteDebugTicket", null);
            ((com.tencent.mm.plugin.appbrand.networking.c0) this.f73330i.B(com.tencent.mm.plugin.appbrand.networking.c0.class)).z0("/cgi-bin/mmbiz-bin/wxabusiness/getremotedebugticket", this.f73330i.getAppId(), new nd3(), od3.class).u(new f1(this));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void T(URL url, String str, String str2, int i16, String str3, ValueCallback valueCallback) {
        evaluateJavascript(str3, valueCallback);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void W(URL url, String str, ValueCallback valueCallback) {
        evaluateJavascript(str, valueCallback);
    }

    public final void X() {
        m2.j("MicroMsg.RemoteDebugJsEngine", "onReady", null);
        this.f73325d.e(3);
        m2.j("MicroMsg.RemoteDebugJsEngine", "clearPendingScript", null);
        Iterator it = this.f73325d.f73189p.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            evaluateJavascript((String) pair.first, (ValueCallback) pair.second);
        }
        this.f73325d.f73189p.clear();
        this.f73329h.k(this.f73325d.a(), Integer.MAX_VALUE);
        l2 l2Var = this.f73331m;
        l2Var.getClass();
        x3.h(new c2(l2Var));
        x3.h(new f2(l2Var));
    }

    public void Z(com.tencent.mm.protobuf.f fVar, String str) {
        this.f73329h.h(y1.e(fVar, this.f73325d, str));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void addJavascriptInterface(Object obj, String str) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void destroy() {
        com.tencent.luggage.sdk.jsapi.component.service.x xVar = this.f73330i;
        if (xVar == null || xVar.I0() == null || !this.f73330i.I0().f70496z || !this.f73333o) {
            this.f73329h.f();
            this.f73329h.j();
            h1 h1VarA = h1.a();
            if (h1VarA.f73338a != null) {
                h1VarA.f73338a = null;
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.c0
    public void evaluateJavascript(String str, ValueCallback valueCallback) {
        boolean z16;
        a1 a1Var = this.f73325d;
        if (a1Var == null) {
            if (valueCallback != null) {
                valueCallback.onReceiveValue("FATAL");
                return;
            }
            return;
        }
        synchronized (a1Var) {
            z16 = a1Var.f73188o;
        }
        if (z16) {
            return;
        }
        if (!this.f73325d.d()) {
            this.f73325d.f73189p.add(new Pair(str, valueCallback));
            this.f73326e = null;
            return;
        }
        mr6 mr6Var = new mr6();
        mr6Var.f405121e = this.f73325d.f73186m.incrementAndGet();
        mr6Var.f405120d = str;
        Z(mr6Var, "evaluateJavascript");
        int i16 = mr6Var.f405121e;
        g gVar = new g();
        if (x8.K0(this.f73326e)) {
            Matcher matcher = Pattern.compile("subscribeHandler\\(\"(.*)\" , ").matcher(str);
            gVar.f73320c = matcher.find() ? matcher.group(1) : "";
        } else {
            gVar.f73320c = this.f73326e;
            this.f73326e = null;
        }
        gVar.f73319b = System.currentTimeMillis();
        gVar.f73321d = str.length();
        gVar.f73318a = valueCallback;
        this.f73325d.f73193t.put(Integer.valueOf(i16), gVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.profile.b
    public void m(String str) {
        n1 n1Var = this.f73329h;
        if (n1Var == null) {
            return;
        }
        n1Var.getClass();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has(d4.COL_ID)) {
                n1Var.f73385f.add(Integer.valueOf(jSONObject.getInt(d4.COL_ID)));
            }
        } catch (JSONException e16) {
            m2.e("MicroMsg.RemoteDebugMsgMrg", "sendInspectorMsg  e:%s", e16);
        }
        V8Inspector.onReceiveData(Math.round(Math.random() * 100.0d), str);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public com.tencent.mm.plugin.appbrand.jsruntime.u r0(Class cls) {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.profile.b
    public void s(String str) {
        n1 n1Var = this.f73329h;
        if (n1Var == null) {
            return;
        }
        n1Var.c(Math.round(Math.random() * 100.0d), str);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void setJsExceptionHandler(com.tencent.mm.plugin.appbrand.jsruntime.s sVar) {
    }
}
