package com.tencent.mm.plugin.webview.modeltools;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.ipcinvoker.wx_extension.service.ToolsProcessIPCService;
import com.tencent.mm.plugin.webview.model.d4;
import com.tencent.mm.plugin.webview.model.g4;
import com.tencent.mm.plugin.webview.model.n4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import org.json.JSONException;
import org.json.JSONObject;

@cv4.b
/* loaded from: classes.dex */
public class z extends bv4.w {

    /* renamed from: d */
    public d4 f173314d;

    /* renamed from: e */
    public g4 f173315e;

    /* renamed from: f */
    public j1 f173316f;

    /* renamed from: g */
    public com.tencent.mm.plugin.webview.model.p0 f173317g;

    /* renamed from: h */
    public n4 f173318h;

    /* renamed from: i */
    public xi4.g f173319i;

    /* renamed from: m */
    public com.tencent.mm.plugin.webview.emojistore.b f173320m;

    /* renamed from: n */
    public boolean f173321n = true;

    public static xi4.g Ba() {
        if (da().f173319i == null) {
            z zVarDa = da();
            rg0.j1.i();
            zVarDa.f173319i = new xi4.g(rg0.j1.u().f345459f);
        }
        return da().f173319i;
    }

    public static g4 Ca() {
        if (da().f173315e == null) {
            da().f173315e = g4.f172862b;
        }
        return da().f173315e;
    }

    public static n4 Fa() {
        if (da().f173318h == null) {
            z zVarDa = da();
            rg0.j1.i();
            zVarDa.f173318h = new n4(rg0.j1.u().f345459f);
        }
        return da().f173318h;
    }

    public static d4 Ia() {
        if (da().f173314d == null) {
            da().f173314d = new d4();
        }
        return da().f173314d;
    }

    public static j1 Ka() {
        if (da().f173316f == null) {
            z zVarDa = da();
            rg0.j1.i();
            zVarDa.f173316f = new j1(rg0.j1.u().f345459f);
        }
        return da().f173316f;
    }

    public static void aa(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(DownloadInfo.NETTYPE, str);
            Context context = a3.f181960a;
            if (w4.o(context)) {
                m2.j("MicroMsg.SubCoreTools", "onNetWorkChange 2g", null);
                jSONObject.put("networkType", "2g");
            }
            if (w4.p(context)) {
                m2.j("MicroMsg.SubCoreTools", "onNetWorkChange 3g", null);
                jSONObject.put("networkType", "3g");
            }
            if (w4.q(context)) {
                m2.j("MicroMsg.SubCoreTools", "onNetWorkChange 4g", null);
                jSONObject.put("networkType", "4g");
            }
            if (w4.r(context)) {
                m2.j("MicroMsg.SubCoreTools", "onNetWorkChange 5g", null);
                jSONObject.put("networkType", "5g");
            }
            if (w4.y(context)) {
                m2.j("MicroMsg.SubCoreTools", "onNetWorkChange wifi", null);
                jSONObject.put("networkType", "wifi");
            }
            int i16 = 0;
            int iDa = bv4.n0.c(c63.f.class) != null ? ((d63.n) ((c63.f) bv4.n0.c(c63.f.class))).da(16) : 0;
            if (iDa != 0) {
                i16 = 1;
                if (iDa != 1) {
                    i16 = 2;
                }
            }
            jSONObject.put("simType", i16);
            Bundle bundle = new Bundle();
            bundle.putString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "onNetWorkChange");
            bundle.putString("data", jSONObject.toString());
            ((z30.k) ((com.tencent.mm.ipcinvoker.wx_extension.j0) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.j0.class))).getClass();
            ToolsProcessIPCService.a(bundle, mj4.a.class, null);
        } catch (JSONException unused) {
        }
    }

    public static z da() {
        return (z) bv4.n0.c(z.class);
    }

    public static com.tencent.mm.plugin.webview.emojistore.b fa() {
        if (da().f173320m == null) {
            da().f173320m = new com.tencent.mm.plugin.webview.emojistore.b();
        }
        return da().f173320m;
    }

    public static mh4.q0 ga() {
        return ((com.tencent.mm.plugin.websearch.t0) ((mh4.t0) bv4.n0.c(mh4.t0.class))).Ca();
    }

    public static mh4.r0 ma() {
        com.tencent.mm.plugin.websearch.t0 t0Var = (com.tencent.mm.plugin.websearch.t0) ((mh4.t0) bv4.n0.c(mh4.t0.class));
        if (t0Var.f171613o == null) {
            t0Var.f171613o = new com.tencent.mm.plugin.websearch.e0();
        }
        return t0Var.f171613o;
    }

    public static mh4.s0 sa() {
        return ((com.tencent.mm.plugin.websearch.t0) ((mh4.t0) bv4.n0.c(mh4.t0.class))).Fa();
    }

    public static com.tencent.mm.plugin.webview.model.p0 ya() {
        if (da().f173317g == null) {
            z zVarDa = da();
            rg0.j1.i();
            zVarDa.f173317g = new com.tencent.mm.plugin.webview.model.p0(rg0.j1.u().f345459f);
        }
        return da().f173317g;
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        m2.j("MicroMsg.SubCoreTools", "onAccountRelease hc:%d", Integer.valueOf(hashCode()));
        com.tencent.mm.plugin.webview.model.p0 p0Var = this.f173317g;
        if (p0Var != null) {
            p0Var.f172984e.a(true);
        }
    }
}
