package com.tencent.mm.plugin.websearch;

import android.content.Context;
import android.os.Looper;
import com.tencent.mm.modelvoiceaddr.SceneVoiceInputAddrProxy;
import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

@cv4.b
/* loaded from: classes13.dex */
public final class m1 extends bv4.w implements mh4.x0 {

    /* renamed from: d, reason: collision with root package name */
    public gw0.d f171566d;

    /* renamed from: e, reason: collision with root package name */
    public WeakReference f171567e;

    /* renamed from: f, reason: collision with root package name */
    public long f171568f;

    /* renamed from: g, reason: collision with root package name */
    public g1 f171569g = g1.f171527d;

    /* renamed from: h, reason: collision with root package name */
    public String f171570h = "";

    /* renamed from: i, reason: collision with root package name */
    public final i1 f171571i = new i1(this, Looper.getMainLooper());

    public final void aa() {
        m2.j("MicroMsg.WebSearch.VoiceSearchService", "doCancel, currVoiceStatus: " + this.f171569g, null);
        i1 i1Var = this.f171571i;
        i1Var.removeMessages(101);
        i1Var.removeMessages(102);
        if (this.f171569g == g1.f171530g) {
            this.f171569g = g1.f171531h;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status", "onstop");
                ga(jSONObject);
            } catch (Exception e16) {
                m2.e("MicroMsg.WebSearch.VoiceSearchService", "notifyStreamVoiceInputStop, error: " + e16, null);
            }
        }
        if (this.f171569g == g1.f171532i) {
            this.f171569g = g1.f171533m;
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("status", "oncancel");
                ga(jSONObject2);
            } catch (Exception e17) {
                m2.e("MicroMsg.WebSearch.VoiceSearchService", "notifyStreamVoiceInputCancel, error: " + e17, null);
            }
        }
        gw0.d dVar = this.f171566d;
        if (dVar != null) {
            dVar.cancel(false);
        }
        this.f171566d = null;
        this.f171569g = g1.f171527d;
        this.f171570h = "";
    }

    public final void da(int i16, float f16, boolean z16) throws JSONException {
        m2.j("MicroMsg.WebSearch.VoiceSearchService", "doStartAfterPermissionGranted", null);
        aa();
        this.f171569g = g1.f171528e;
        if (a3.q()) {
            ((l50.o) ((m50.i) bv4.n0.c(m50.i.class))).getClass();
            this.f171566d = new gw0.v();
        } else {
            ((l50.o) ((m50.i) bv4.n0.c(m50.i.class))).getClass();
            this.f171566d = SceneVoiceInputAddrProxy.getInstance();
        }
        gw0.d dVar = this.f171566d;
        if (dVar != null) {
            dVar.init((z16 && k2.f(a3.f181960a).equals("en")) ? 4 : 1, i16, new h1(this));
        }
        this.f171568f = System.currentTimeMillis();
        this.f171569g = g1.f171529f;
        gw0.d dVar2 = this.f171566d;
        if (dVar2 != null) {
            dVar2.setVadSAndNRation(f16);
        }
        gw0.d dVar3 = this.f171566d;
        if (dVar3 != null) {
            dVar3.start();
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", "onstart");
            ga(jSONObject);
        } catch (Exception e16) {
            m2.e("MicroMsg.WebSearch.VoiceSearchService", "notifyStreamVoiceInputStart, error: " + e16, null);
        }
    }

    public final void fa(f1 f1Var, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("retCode", f1Var.f171526d);
            jSONObject.put("errMsg", str);
            jSONObject.put("status", "onerror");
            ga(jSONObject);
        } catch (Exception e16) {
            m2.e("MicroMsg.WebSearch.VoiceSearchService", "notifyStreamVoiceInputError, error: " + e16, null);
        }
    }

    public final void ga(JSONObject jSONObject) {
        WeakReference weakReference;
        BaseWebSearchWebView baseWebSearchWebView;
        try {
            m2.j("MicroMsg.WebSearch.VoiceSearchService", "notifyStreamVoiceInputStatus, event->" + jSONObject + ", status->" + this.f171569g, null);
            if (this.f171569g == g1.f171527d || (weakReference = this.f171567e) == null || (baseWebSearchWebView = (BaseWebSearchWebView) weakReference.get()) == null) {
                return;
            }
            if (!jSONObject.has("retCode")) {
                f1 f1Var = f1.f171521e;
                jSONObject.put("retCode", 0);
                jSONObject.put("errMsg", "ok");
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extinfo");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
                jSONObject.put("extinfo", jSONObjectOptJSONObject);
            }
            jSONObjectOptJSONObject.put("inputId", this.f171568f);
            vh4.l0.f381858a.b(baseWebSearchWebView, "onStreamVoiceInputStatus", jSONObject);
        } catch (Exception e16) {
            m2.e("MicroMsg.WebSearch.VoiceSearchService", "notifyStreamVoiceInputStatus, error: " + e16, null);
        }
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("MicroMsg.WebSearch.VoiceSearchService", "onAccountInitialized}", null);
        super.onAccountInitialized(context);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("MicroMsg.WebSearch.VoiceSearchService", "onAccountInitialized", null);
        super.onAccountReleased(context);
        aa();
        this.f171567e = null;
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("MicroMsg.WebSearch.VoiceSearchService", "onCreate", null);
        super.onCreate(context);
    }
}
