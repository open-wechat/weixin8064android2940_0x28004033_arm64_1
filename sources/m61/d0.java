package m61;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p5 f302774d;

    /* renamed from: e */
    public final /* synthetic */ t8 f302775e;

    /* renamed from: f */
    public final /* synthetic */ int f302776f;

    /* renamed from: g */
    public final /* synthetic */ e0 f302777g;

    /* renamed from: h */
    public final /* synthetic */ int f302778h;

    /* renamed from: i */
    public final /* synthetic */ String f302779i;

    public d0(p5 p5Var, t8 t8Var, int i16, e0 e0Var, int i17, String str) {
        this.f302774d = p5Var;
        this.f302775e = t8Var;
        this.f302776f = i16;
        this.f302777g = e0Var;
        this.f302778h = i17;
        this.f302779i = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        String str;
        String str2;
        View view = this.f302774d.V.f297963f;
        e0 e0Var = this.f302777g;
        int i16 = this.f302776f;
        t8 t8Var = this.f302775e;
        if (view == null || view.getTag() == null) {
            m2.s("Luggage.JsApiUpdateToast", "toastView or tag is null, error", null);
            e0Var.getClass();
            str = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 0);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            t8Var.a(i16, e0Var.u(str2, jSONObject));
            return;
        }
        try {
            Object tag = view.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type kotlin.Int");
            if (((Integer) tag).intValue() != this.f302778h) {
                m2.s("Luggage.JsApiUpdateToast", "toastView is null, error", null);
                e0Var.getClass();
                str = TextUtils.isEmpty(null) ? "ok" : null;
                str2 = str != null ? str : "";
                String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("errno", 0);
                } catch (Exception e17) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
                }
                t8Var.a(i16, e0Var.u(str2, jSONObject2));
                return;
            }
            TextView textView = (TextView) view.findViewById(R.id.obc);
            if (textView != null) {
                textView.setText(this.f302779i);
                return;
            }
            m2.s("Luggage.JsApiUpdateToast", "textView is null, error", null);
            e0Var.getClass();
            String str5 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str5 != null ? str5 : "";
            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 4);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            t8Var.a(i16, e0Var.u(str2, jSONObject3));
        } catch (Exception unused) {
            m2.s("Luggage.JsApiUpdateToast", "toastView tag is " + view.getTag() + ", error", null);
            e0Var.getClass();
            str = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str != null ? str : "";
            String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("errno", 0);
            } catch (Exception e19) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
            }
            t8Var.a(i16, e0Var.u(str2, jSONObject4));
        }
    }
}
