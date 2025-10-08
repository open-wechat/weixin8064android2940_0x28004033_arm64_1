package bs3;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class d implements tt3.a, tt3.b {

    /* renamed from: d */
    public b f17738d;

    public static /* synthetic */ JSONObject h(d dVar, String str, int i16, Object obj) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("makeParamInvalidError$default", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
        if (obj != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: makeParamInvalidError");
            SnsMethodCalculate.markEndTimeMs("makeParamInvalidError$default", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
            throw unsupportedOperationException;
        }
        if ((i16 & 1) != 0) {
            str = "";
        }
        JSONObject jSONObjectG = dVar.g(str);
        SnsMethodCalculate.markEndTimeMs("makeParamInvalidError$default", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
        return jSONObjectG;
    }

    public static /* synthetic */ JSONObject k(d dVar, int i16, String str, JSONObject jSONObject, int i17, Object obj) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("makeReturnError$default", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
        if (obj != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: makeReturnError");
            SnsMethodCalculate.markEndTimeMs("makeReturnError$default", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
            throw unsupportedOperationException;
        }
        if ((i17 & 4) != 0) {
            jSONObject = null;
        }
        JSONObject jSONObjectJ = dVar.j(i16, str, jSONObject);
        SnsMethodCalculate.markEndTimeMs("makeReturnError$default", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
        return jSONObjectJ;
    }

    @Override // tt3.b
    public Bundle a(ut3.b bVar, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onServerCall", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
        try {
            Bundle bundleO = o(bVar, bundle);
            SnsMethodCalculate.markEndTimeMs("onServerCall", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
            return bundleO;
        } catch (Throwable unused) {
            if (bVar != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("error", -1);
                ((vt3.b) bVar).e(bundle2);
            }
            SnsMethodCalculate.markEndTimeMs("onServerCall", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
            return null;
        }
    }

    public final void b(JSONObject obj) {
        SnsMethodCalculate.markStartTimeMs("backToJS", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
        o.g(obj, "obj");
        try {
            if (this.f17738d != null) {
                b bVarD = d();
                SnsMethodCalculate.markStartTimeMs("getBackToJS", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.JsApiEnv");
                SnsMethodCalculate.markEndTimeMs("getBackToJS", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.JsApiEnv");
                l lVar = bVarD.f17735d;
                if (lVar != null) {
                    lVar.invoke(obj);
                }
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("backToJS", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
    }

    public abstract void c(b bVar, JSONObject jSONObject);

    public final b d() {
        SnsMethodCalculate.markStartTimeMs("getApiEnv", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
        b bVar = this.f17738d;
        if (bVar != null) {
            SnsMethodCalculate.markEndTimeMs("getApiEnv", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
            return bVar;
        }
        o.o("apiEnv");
        throw null;
    }

    public final void e(b env, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
        o.g(env, "env");
        o.g(data, "data");
        SnsMethodCalculate.markStartTimeMs("setApiEnv", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
        this.f17738d = env;
        SnsMethodCalculate.markEndTimeMs("setApiEnv", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
        try {
            c(env, data);
        } catch (Throwable th6) {
            m2.e("SnsAdJs.Simple", "there is some exception in js " + th6.getMessage() + '!', null);
            SnsMethodCalculate.markStartTimeMs("makeGeneralError", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
            JSONObject jSONObjectK = k(this, 609999, "fail:there is some exception", null, 4, null);
            SnsMethodCalculate.markEndTimeMs("makeGeneralError", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
            b(jSONObjectK);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
    }

    public final boolean f() {
        SnsMethodCalculate.markStartTimeMs("isRunInMainProcess", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
        boolean zQ = a3.q();
        SnsMethodCalculate.markEndTimeMs("isRunInMainProcess", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
        return zQ;
    }

    public final JSONObject g(String msg) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("makeParamInvalidError", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
        o.g(msg, "msg");
        JSONObject jSONObjectK = k(this, 6, "fail:param invalid", null, 4, null);
        if (msg.length() > 0) {
            jSONObjectK.put("errMsg", msg);
        }
        SnsMethodCalculate.markEndTimeMs("makeParamInvalidError", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
        return jSONObjectK;
    }

    public final Bundle i(Bundle p16) {
        SnsMethodCalculate.markStartTimeMs("makeRemoteCall", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
        o.g(p16, "p");
        st3.a aVar = new st3.a();
        aVar.c(this);
        aVar.d(this);
        ut3.a aVarA = aVar.a();
        Bundle bundleC = aVarA != null ? ((vt3.b) aVarA).c(p16) : null;
        SnsMethodCalculate.markEndTimeMs("makeRemoteCall", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
        return bundleC;
    }

    public final JSONObject j(int i16, String msg, JSONObject jSONObject) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("makeReturnError", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
        o.g(msg, "msg");
        if (jSONObject != null) {
            jSONObject.put("errCode", i16);
            jSONObject.put("errMsg", msg);
        } else {
            jSONObject = new JSONObject();
            jSONObject.put("errCode", i16);
            jSONObject.put("errMsg", msg);
        }
        SnsMethodCalculate.markEndTimeMs("makeReturnError", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
        return jSONObject;
    }

    public final JSONObject l() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("makeReturnOK", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errCode", 0);
        jSONObject.put("errMsg", "ok");
        SnsMethodCalculate.markEndTimeMs("makeReturnOK", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
        return jSONObject;
    }

    public final JSONObject m(JSONObject obj) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("makeReturnOK", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
        o.g(obj, "obj");
        obj.put("errCode", 0);
        obj.put("errMsg", "ok");
        SnsMethodCalculate.markEndTimeMs("makeReturnOK", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
        return obj;
    }

    public void n(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onClientRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
        SnsMethodCalculate.markEndTimeMs("onClientRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
    }

    public Bundle o(ut3.b bVar, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onServerRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
        SnsMethodCalculate.markEndTimeMs("onServerRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
        return null;
    }

    @Override // tt3.a
    public void onCallbackFromServer(Bundle bundle) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onCallbackFromServer", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
        try {
            n(bundle);
        } catch (Throwable unused) {
            SnsMethodCalculate.markStartTimeMs("makeGeneralError", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
            JSONObject jSONObjectK = k(this, 609999, "fail:there is some exception", null, 4, null);
            SnsMethodCalculate.markEndTimeMs("makeGeneralError", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
            b(jSONObjectK);
        }
        SnsMethodCalculate.markEndTimeMs("onCallbackFromServer", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.SimpleAsyncJsApi");
    }
}
