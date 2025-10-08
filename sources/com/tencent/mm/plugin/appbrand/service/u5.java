package com.tencent.mm.plugin.appbrand.service;

import android.os.Process;
import android.text.TextUtils;
import com.tencent.mm.appbrand.commonjni.AppBrandCommonBindingJni;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import org.json.JSONException;
import org.json.JSONObject;
import vj.y6;
import vj.z6;

/* loaded from: classes8.dex */
public final class u5 implements y6 {

    /* renamed from: a */
    public final z6 f83626a;

    /* renamed from: b */
    public final AppBrandCommonBindingJni f83627b;

    /* renamed from: c */
    public final di5.a f83628c;

    /* renamed from: d */
    public final int f83629d;

    /* renamed from: e */
    public final com.tencent.mm.plugin.appbrand.jsruntime.t f83630e;

    /* renamed from: f */
    public volatile boolean f83631f;

    /* renamed from: g */
    public String f83632g;

    public u5(z6 devToolsService, AppBrandCommonBindingJni inspectorAccessible, di5.a runtimeProvider, int i16, com.tencent.mm.plugin.appbrand.jsruntime.t jsRuntime) {
        kotlin.jvm.internal.o.g(devToolsService, "devToolsService");
        kotlin.jvm.internal.o.g(inspectorAccessible, "inspectorAccessible");
        kotlin.jvm.internal.o.g(runtimeProvider, "runtimeProvider");
        kotlin.jvm.internal.o.g(jsRuntime, "jsRuntime");
        this.f83626a = devToolsService;
        this.f83627b = inspectorAccessible;
        this.f83628c = runtimeProvider;
        this.f83629d = i16;
        this.f83630e = jsRuntime;
        this.f83631f = c6.f83486b;
    }

    @Override // vj.y6
    public String a() {
        return name();
    }

    @Override // vj.y6
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaServiceDevToolsListener", "onOpen", null);
        if (this.f83631f) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaServiceDevToolsListener", "onOpen, waiting for debugger now, not need to start inspector", null);
        } else {
            this.f83627b.startInspector(this.f83629d);
        }
    }

    @Override // vj.y6
    public void c(String str) throws JSONException {
        if (str == null) {
            return;
        }
        String string = null;
        if (TextUtils.isEmpty(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WxaServiceDevToolsListener", "generateEmptyReply, message is empty", null);
        } else {
            try {
                int i16 = new JSONObject(str).getInt(gl.d4.COL_ID);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(gl.d4.COL_ID, i16);
                jSONObject.put("result", new JSONObject());
                jSONObject.put("type", "recv");
                jSONObject.put("domain", "-");
                string = jSONObject.toString();
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WxaServiceDevToolsListener", "generateEmptyReply, fail since " + e16, null);
            }
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        ((es1.k) this.f83626a).ga(this, string);
    }

    @Override // vj.y6
    public String d() {
        return name();
    }

    @Override // vj.y6
    public void e(String str) {
        if (str == null) {
            return;
        }
        boolean z16 = false;
        if (!TextUtils.isEmpty(str) && c6.f83486b && wk5.n0.A(str, "WeChat.runIfWaitingForDebugger", false, 2, null)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaServiceDevToolsListener", "interceptForCustomRunIfWaitingForDebuggerIfNeed, runIfWaitingForDebugger", null);
            com.tencent.mm.plugin.appbrand.jsruntime.w wVar = (com.tencent.mm.plugin.appbrand.jsruntime.w) this.f83630e.r0(com.tencent.mm.plugin.appbrand.jsruntime.w.class);
            if (wVar != null) {
                fk.a aVar = (fk.a) ((com.tencent.mm.plugin.appbrand.jsruntime.n) wVar).h0();
                synchronized (aVar.f229938w) {
                    boolean[] zArr = aVar.f229938w;
                    zArr[0] = false;
                    zArr.notifyAll();
                }
            }
            this.f83627b.sendInspectorMsg(this.f83629d, wk5.i0.r(str, "WeChat.runIfWaitingForDebugger", "Runtime.runIfWaitingForDebugger", false));
            this.f83631f = false;
            z16 = true;
        }
        if (z16) {
            return;
        }
        this.f83627b.sendInspectorMsg(this.f83629d, str);
    }

    @Override // vj.y6
    public String name() {
        String str = this.f83632g;
        if (str != null) {
            return str;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaServiceDevToolsListener", "getName, generateName", null);
        AppBrandRuntime appBrandRuntime = (AppBrandRuntime) this.f83628c.invoke();
        StringBuilder sb6 = new StringBuilder();
        if (appBrandRuntime == null) {
            sb6.append(Process.myPid());
            sb6.append(':');
            sb6.append(hashCode());
        } else {
            sb6.append(appBrandRuntime.f70470m);
            sb6.append(':');
            sb6.append(appBrandRuntime.f70472o.f72851g);
        }
        if (this.f83629d == 0) {
            sb6.append(":service");
        } else {
            sb6.append(":worker" + this.f83629d);
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaServiceDevToolsListener", "generateName, name: ".concat(string), null);
        this.f83632g = string;
        return string;
    }

    @Override // vj.y6
    public void onClose() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaServiceDevToolsListener", "onClose", null);
        this.f83627b.stopInspector(this.f83629d);
    }
}
