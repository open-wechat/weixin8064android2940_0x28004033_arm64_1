package tk4;

import android.content.Context;
import gj4.y2;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class d implements ze.f {

    /* renamed from: a */
    public final gj4.j f365232a;

    /* renamed from: b */
    public final y2 f365233b;

    public d(gj4.j env, y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f365232a = env;
        this.f365233b = msg;
    }

    @Override // ze.f
    public JSONObject a() {
        JSONObject rawParams = this.f365233b.f247559d;
        kotlin.jvm.internal.o.f(rawParams, "rawParams");
        return rawParams;
    }

    @Override // ze.f
    public void c(ze.e eVar) {
        Object obj = this.f365232a.f247396a;
        if (!(obj instanceof c) || eVar == null) {
            return;
        }
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.video.samelayer.IWebViewUILifeCycle");
        ((c) obj).E1(eVar);
    }

    @Override // ze.f
    public void d() {
    }

    @Override // ze.f
    public String e(String str) {
        gj4.g gVar = this.f365232a.f247399d;
        y2 y2Var = this.f365233b;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ':' + str, null);
        return null;
    }

    @Override // ze.f
    public String f(String str, Map map) {
        gj4.g gVar = this.f365232a.f247399d;
        y2 y2Var = this.f365233b;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ':' + str, map);
        return null;
    }

    @Override // ze.f
    public boolean g() {
        return false;
    }

    @Override // ze.f
    public String getAppId() {
        return "";
    }

    @Override // ze.f
    public Context getContext() {
        return this.f365232a.f247396a;
    }

    @Override // ze.f
    public boolean i() {
        String strOptString = a().optString("action", "");
        if (strOptString != null) {
            return wk5.i0.w(strOptString, "insert", false);
        }
        return false;
    }

    @Override // ze.f
    public String j() {
        String function = this.f365233b.f247564i;
        kotlin.jvm.internal.o.f(function, "function");
        return function;
    }

    @Override // ze.f
    public com.tencent.mm.plugin.appbrand.jsapi.l l() {
        return null;
    }

    @Override // ze.f
    public void m(ze.e eVar) {
        Object obj = this.f365232a.f247396a;
        if (obj instanceof c) {
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.video.samelayer.IWebViewUILifeCycle");
            ((c) obj).r0(eVar);
        }
    }
}
