package com.tencent.mm.plugin.appbrand.jsapi.webview;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import bv4.n0;
import c81.r1;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.i0;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.ja;
import com.tencent.mm.plugin.appbrand.page.za;
import com.tencent.mm.plugin.appbrand.ui.y6;
import com.tencent.mm.pluginsdk.model.t3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.xwebutil.x0;
import com.tencent.xweb.WebView;
import com.tencent.xweb.f1;
import com.tencent.xweb.z2;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class t extends c41.d {
    public static final int CTRL_INDEX = 298;
    public static final String NAME = "insertHTMLWebView";

    public static void P(o oVar) {
        try {
            za zaVar = oVar.getPageView().L;
            if (zaVar != null) {
                zaVar.getWrapperView().setFocusable(false);
                zaVar.getWrapperView().setFocusableInTouchMode(false);
                zaVar.getContentView().setFocusable(false);
                zaVar.getContentView().setFocusableInTouchMode(false);
                if (zaVar.getWrapperView() instanceof ViewGroup) {
                    ((ViewGroup) zaVar.getWrapperView()).setDescendantFocusability(393216);
                }
            }
        } catch (Throwable unused) {
        }
        try {
            View view = oVar.getWebView().getView();
            view.setFocusable(true);
            view.setFocusableInTouchMode(true);
            view.setFocusable(true);
            view.setFocusableInTouchMode(true);
            oVar.getAndroidView().requestFocus();
        } catch (Throwable unused2) {
        }
    }

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.getInt("htmlId");
    }

    @Override // c41.d
    public View K(com.tencent.mm.plugin.appbrand.jsapi.t tVar, JSONObject jSONObject) {
        ArrayList arrayList;
        int iA;
        h7 h7Var = (h7) tVar;
        if (h7Var.f2() != null) {
            return null;
        }
        if (!z2.j()) {
            mc0.e eVar = (mc0.e) n0.c(mc0.e.class);
            f1 f1Var = WebView.f204177m;
            f1 f1Var2 = f1.WV_KIND_PINUS;
            ((nc0.a0) eVar).getClass();
            x0.b(f1Var2, null);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("bizDomainList");
        if (jSONArrayOptJSONArray != null) {
            arrayList = new ArrayList();
            for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                String strOptString = jSONArrayOptJSONArray.optString(i16);
                if (!TextUtils.isEmpty(strOptString)) {
                    arrayList.add(strOptString);
                }
            }
        } else {
            arrayList = null;
        }
        h7Var.v0(new v(this, h7Var, jSONObject.optBoolean("enableCustomNavigationForLandscape", false)));
        Context context = h7Var.getContext();
        k6 rt5 = h7Var.T1();
        int i17 = r1.E;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(rt5, "rt");
        final r1 r1Var = new r1(y6.b(context), rt5, h7Var, null);
        r1Var.setAndroidViewId(R.id.f39919yt);
        if (jSONObject.has("backgroundColor")) {
            iA = zc1.z.l(jSONObject.getString("backgroundColor"));
        } else if (h7Var instanceof l31.o) {
            iA = 0;
        } else if (h7Var.T1().P().g()) {
            Context context2 = h7Var.getContext();
            Object obj = u3.j.f369215a;
            iA = u3.f.a(context2, R.color.f35353u);
        } else {
            iA = -1;
        }
        r1Var.setBackgroundColor(iA);
        r1Var.setAudioMuted(jSONObject.optBoolean("muted", false));
        r1Var.setBizDomainList(arrayList);
        h7Var.f0(new t$$a(r1Var));
        h7Var.A(new com.tencent.mm.plugin.appbrand.jsapi.x() { // from class: com.tencent.mm.plugin.appbrand.jsapi.webview.t$$b
            @Override // com.tencent.mm.plugin.appbrand.jsapi.x
            public final void b() {
                t.P(r1Var);
            }
        });
        return r1Var.getAndroidView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c41.d
    public void N(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) {
        h7 h7Var = (h7) tVar;
        ((o) view).setCoverViewId(i16);
        m2.j("MicroMsg.AppBrand.JsApiInsertHTMLWebView", "onInsertView appId[%s] viewId[%d] viewHash[%d]", h7Var.getAppId(), Integer.valueOf(i16), Integer.valueOf(view.hashCode()));
        if (!t3.b()) {
            i0.a(z9.f182651c);
        }
        o oVar = (o) view;
        P(oVar);
        if (jSONObject.has("adjustResizeOnKeyboardStateChanged")) {
            oVar.setAdjustResizeOnKeyboardStateChanged(jSONObject.optBoolean("adjustResizeOnKeyboardStateChanged", true));
        }
        if (h7Var instanceof l31.o) {
            oVar.getController().a(jSONObject.optString("src"));
        }
        h7Var.h0(new ja(h7Var, oVar));
    }
}
