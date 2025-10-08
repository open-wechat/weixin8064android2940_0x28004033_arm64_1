package com.tencent.mm.plugin.webview.webcompt;

import android.os.Bundle;
import android.webkit.JavascriptInterface;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gj4.y2;
import gj4.z2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import kotlinx.coroutines.h2;
import qo4.i2;
import wq4.cx6;
import wq4.dx6;

/* loaded from: classes6.dex */
public final class r1 {

    /* renamed from: a, reason: collision with root package name */
    public final f1 f177705a;

    /* renamed from: b, reason: collision with root package name */
    public final String f177706b;

    /* renamed from: c, reason: collision with root package name */
    public JsapiPermissionWrapper f177707c;

    /* renamed from: d, reason: collision with root package name */
    public final gj4.e f177708d;

    public r1(f1 webComponent, String webComptName) {
        kotlin.jvm.internal.o.g(webComponent, "webComponent");
        kotlin.jvm.internal.o.g(webComptName, "webComptName");
        this.f177705a = webComponent;
        this.f177706b = webComptName;
        this.f177708d = new m1(this);
    }

    public static final void a(r1 r1Var, String str) {
        com.tencent.mm.plugin.appbrand.jsruntime.r rVarF = r1Var.f177705a.f(r1Var.f177706b);
        if (rVarF != null) {
            ((com.tencent.mm.plugin.appbrand.jsruntime.n) rVarF).evaluateJavascript(str, null);
        }
    }

    public static final void b(r1 r1Var, String str) {
        gj4.m mVar;
        q3 q3Var;
        WeakReference weakReference = r1Var.f177705a.f177622a;
        if (weakReference == null || (mVar = (gj4.m) weakReference.get()) == null) {
            return;
        }
        JsapiPermissionWrapper jsapiPermissionWrapper = r1Var.f177707c;
        if (jsapiPermissionWrapper == null) {
            kotlin.jvm.internal.o.o("jsPerm");
            throw null;
        }
        Bundle bundle = new Bundle();
        bundle.putString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, r1Var.f177706b);
        gj4.e eVar = r1Var.f177708d;
        boolean zJ9 = false;
        y2 y2Var = (y2) ((LinkedList) z2.b("[" + str + "]", false, mVar.f247440r)).remove(0);
        if (y2Var != null) {
            try {
                zJ9 = mVar.f247435m.j9(mVar.f247442t);
            } catch (Exception e16) {
                m2.s("MicroMsg.JsApiHandler", "isBusy, ex = " + e16.getMessage(), null);
            }
            m2.j("MicroMsg.JsApiHandler", "checkIsMsgQueueBusy isBusy = " + zJ9, null);
            if (zJ9 && (q3Var = mVar.f247428f) != null) {
                y2Var.f247560e = bundle;
                y2Var.f247561f = jsapiPermissionWrapper;
                y2Var.f247562g = eVar;
                q3Var.post(new gj4.m2(mVar, y2Var));
                return;
            }
        }
        if (mVar.f247430h) {
            return;
        }
        mVar.l(y2Var, jsapiPermissionWrapper, bundle, eVar);
    }

    @JavascriptInterface
    public final void cgi(String callbackId, String request) {
        kotlin.jvm.internal.o.g(callbackId, "callbackId");
        kotlin.jvm.internal.o.g(request, "request");
        s1 s1Var = this.f177705a.f177623b;
        if (s1Var != null) {
            s1Var.a(b.f177554J);
        }
        com.tencent.mm.ipcinvoker.wx_extension.x xVar = (com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        cx6 cx6Var = new cx6();
        cx6Var.f396870d = request;
        lVar.f66574a = cx6Var;
        lVar.f66575b = new dx6();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/webcompt/webcomptcommcgi";
        lVar.f66577d = 2936;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        ((z30.i) xVar).aa(lVar.a(), new n1(this, callbackId));
    }

    @JavascriptInterface
    public final void errReport(String errMsg, String errStack, int i16, int i17) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        kotlin.jvm.internal.o.g(errStack, "errStack");
        this.f177705a.g(this.f177706b, errMsg, errStack, i16, i17);
    }

    @JavascriptInterface
    public final void idkey(long j16, long j17, long j18) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(j16, j17, j18);
    }

    @JavascriptInterface
    public final void idkeyList(String list) {
        kotlin.jvm.internal.o.g(list, "list");
        lf0.e eVar = new lf0.e(list);
        LinkedList linkedList = new LinkedList();
        int length = eVar.length();
        for (int i16 = 0; i16 < length; i16++) {
            lf0.e eVarA = eVar.a(i16);
            linkedList.add(new IDKey(eVarA.getLong(0), eVarA.getLong(1), eVarA.getLong(2)));
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.j(new ArrayList(linkedList), false, false);
    }

    @JavascriptInterface
    public final void invoke(String message) {
        kotlin.jvm.internal.o.g(message, "message");
        if (message.length() == 0) {
            return;
        }
        if (x3.e()) {
            b(this, message);
        } else {
            x3.h(new o1(this, message));
        }
    }

    @JavascriptInterface
    public final void kv(int i16, String data) {
        kotlin.jvm.internal.o.g(data, "data");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(i16, data);
    }

    @JavascriptInterface
    public final void log(int i16, String tag, String msg) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str = "webCompt[" + tag + ']';
        if (i16 == 2) {
            m2.j(str, msg, null);
            return;
        }
        if (i16 == 3) {
            m2.s(str, msg, null);
        } else if (i16 == 4) {
            m2.e(str, msg, null);
        } else {
            if (i16 != 5) {
                return;
            }
            m2.f(str, msg, null);
        }
    }

    @JavascriptInterface
    public final String performance(String frontEndPerformance) {
        String string;
        i2 i2Var;
        kotlin.jvm.internal.o.g(frontEndPerformance, "frontEndPerformance");
        f1 f1Var = this.f177705a;
        f1Var.getClass();
        String webCompt = this.f177706b;
        kotlin.jvm.internal.o.g(webCompt, "webCompt");
        k0 k0Var = (k0) f1Var.k().get(webCompt);
        if (k0Var == null || (i2Var = k0Var.f177660l) == null) {
            string = "";
        } else {
            StringBuilder sb6 = new StringBuilder();
            List<j0> listI = ph5.c0.i(j0.f177639f, j0.f177641h, j0.f177642i, j0.f177640g);
            LinkedList linkedList = new LinkedList();
            for (j0 j0Var : listI) {
                String str = j0Var.f177644d + "_START";
                long j16 = i2Var.f338522a;
                linkedList.add(String.valueOf(i2Var.b(str, j16) - j16));
                linkedList.add(String.valueOf(i2Var.b(j0Var.f177644d + "_END", j16) - j16));
            }
            sb6.append(ph5.n0.e0(linkedList, ",", null, ",", 0, null, null, 58, null) + wk5.i0.q("0,", (9 - listI.size()) * 2));
            sb6.append(frontEndPerformance);
            string = sb6.toString();
            m2.j("MicroMsg.WebComponent", "performance: " + string, null);
            Object[] objArr = new Object[6];
            gj4.m mVar = (gj4.m) f1Var.f177622a.get();
            String str2 = mVar != null ? mVar.f247424b : null;
            if (str2 == null) {
                str2 = "";
            }
            HashMap map = a.f177548a;
            objArr[0] = eo.r0.b(str2, rv.f32703b);
            String str3 = k0Var.f177656h;
            kotlin.jvm.internal.o.g(str3, "<this>");
            objArr[1] = eo.r0.b(str3, rv.f32703b);
            objArr[2] = k0Var.f177655g;
            objArr[3] = webCompt;
            objArr[4] = Integer.valueOf(((Number) ((oh5.n) f1.f177608e.j().f177634b).getValue()).intValue());
            objArr[5] = k0Var.f177659k;
            String strE0 = ph5.n0.e0(ph5.c0.i(objArr), ",", null, ",", 0, null, null, 58, null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(18151, strE0 + string);
        }
        return string == null ? "" : string;
    }

    @JavascriptInterface
    public final void refreshA8Key(String callbackId) {
        kotlin.jvm.internal.o.g(callbackId, "callbackId");
        p1 p1Var = new p1(this);
        q1 q1Var = new q1(this, callbackId);
        f1 f1Var = this.f177705a;
        f1Var.getClass();
        String webCompt = this.f177706b;
        kotlin.jvm.internal.o.g(webCompt, "webCompt");
        k0 k0Var = (k0) f1Var.k().get(webCompt);
        if (k0Var == null || !(!wk5.n0.K(k0Var.f177657i))) {
            return;
        }
        kotlinx.coroutines.l.d(h2.f293122d, null, null, new d1(f1Var, k0Var, q1Var, p1Var, null), 3, null);
    }

    @JavascriptInterface
    public final void sendMessage(String data) {
        kotlin.jvm.internal.o.g(data, "data");
        f1 f1Var = this.f177705a;
        f1Var.getClass();
        ah0.v.V(new z0(f1Var, "window.WeixinOpenTags && window.WeixinOpenTags.onMessage(" + data + ')', x0.f177757d));
        f1Var.f177623b.a(b.I);
    }
}
