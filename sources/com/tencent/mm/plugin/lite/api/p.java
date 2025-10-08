package com.tencent.mm.plugin.lite.api;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.tencent.liteapp.WxaLiteAppWidgetAdapter;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class p extends qc.b implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: e */
    public qc.c f134946e = null;

    /* renamed from: f */
    public o f134947f = null;

    @Override // qc.b
    public void b(String str, JSONObject jSONObject, boolean z16) {
        if (x() != 1 || a3.q()) {
            o oVar = new o();
            this.f134947f = oVar;
            oVar.f134944a = this.f134946e;
            a(str, jSONObject, z16);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("appId", str);
        bundle.putString("data", jSONObject.toString());
        bundle.putBoolean("isFromView", z16);
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, bundle, getClass(), new n(this));
    }

    public Context c() {
        qc.c cVar = this.f134946e;
        if (cVar == null) {
            return a3.f181960a;
        }
        Object uICallback = LiteAppCenter.getUICallback(cVar.f335423a);
        if (uICallback != null) {
            if (uICallback instanceof Activity) {
                return (Context) uICallback;
            }
            if (uICallback instanceof Fragment) {
                return ((Fragment) uICallback).getActivity();
            }
            if (uICallback instanceof View) {
                return ((View) uICallback).getContext();
            }
            if (uICallback instanceof WxaLiteAppWidgetAdapter) {
                return ((WxaLiteAppWidgetAdapter) uICallback).f27503q;
            }
        }
        Context jsApiContextForAppId = LiteAppCenter.getJsApiContextForAppId(this.f134946e.f335424b);
        return jsApiContextForAppId != null ? jsApiContextForAppId : a3.f181960a;
    }

    public void d(int i16) {
    }

    public void e(int i16, int i17, Intent intent) {
    }

    public void f(int i16, int i17, Intent intent) {
    }

    public void g(int i16, int i17, Intent intent) {
    }

    public void h(int i16, int i17, Intent intent) {
    }

    public void i(String str, int i16) {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        Bundle bundle = (Bundle) obj;
        o oVar = new o();
        this.f134947f = oVar;
        oVar.f134945b = rVar;
        try {
            a(bundle.getString("appId"), new JSONObject(bundle.getString("data")), bundle.getBoolean("isFromView"));
        } catch (JSONException e16) {
            m2.n("LiteAppJsApi", e16, "", new Object[0]);
        }
    }

    public void j(int i16, int i17, Intent intent) {
    }

    public void k(int i16, int i17, Intent intent) {
    }

    public void l(int i16, int i17, Intent intent) {
    }

    public void m(int i16, int i17, Intent intent) {
    }

    public void n(int i16, int i17, Intent intent) {
    }

    public void o(int i16, int i17, Intent intent) {
    }

    public void p(boolean z16) {
    }

    public void q(boolean z16) {
    }

    public void r() {
    }

    public void s(int i16, int i17, Intent intent) {
    }

    public void t(int i16, int i17, Intent intent) {
    }

    public void u(int i16, int i17, Intent intent) {
    }

    public void v(int i16, int i17, Intent intent) {
    }

    public void w(int i16, int i17, Intent intent) {
    }

    public int x() {
        return 0;
    }
}
