package qs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.w3;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class h0 implements w3 {

    /* renamed from: d, reason: collision with root package name */
    public int f339553d;

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) throws JSONException {
        float f16;
        SnsMethodCalculate.markStartTimeMs("onKeyboardHeightChanged", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageKeyboardObserver");
        m2.j("SnsAd.VangoghPageKeyboardObserver", "the keyboard height is " + i16 + ", the resized is " + z16, null);
        g0 g0Var = g0.f339551a;
        if (i16 > 100) {
            SnsMethodCalculate.markStartTimeMs("toVangoghPageSize", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageKeyboardObserver$Companion");
            float fG = is4.a.g(a3.f181960a);
            if (fG > 1.0f) {
                f16 = i16 / fG;
                SnsMethodCalculate.markEndTimeMs("toVangoghPageSize", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageKeyboardObserver$Companion");
            } else {
                f16 = 1.0f * i16;
                SnsMethodCalculate.markEndTimeMs("toVangoghPageSize", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageKeyboardObserver$Companion");
            }
            int i17 = this.f339553d;
            if (i17 == 0) {
                SnsMethodCalculate.markStartTimeMs("publishKeyboardWillShow", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageEventPublisher");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("keyboardHeight", Float.valueOf(f16));
                g0Var.a("onKeyboardWillShow", jSONObject);
                SnsMethodCalculate.markEndTimeMs("publishKeyboardWillShow", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageEventPublisher");
                SnsMethodCalculate.markStartTimeMs("publishKeyboardDidShow", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageEventPublisher");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("keyboardHeight", Float.valueOf(f16));
                g0Var.a("onKeyboardDidShow", jSONObject2);
                SnsMethodCalculate.markEndTimeMs("publishKeyboardDidShow", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageEventPublisher");
            } else if (i17 != i16) {
                SnsMethodCalculate.markStartTimeMs("publishKeyboardWillChangeFrame", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageEventPublisher");
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("keyboardHeight", Float.valueOf(f16));
                g0Var.a("onKeyboardWillChangeFrame", jSONObject3);
                SnsMethodCalculate.markEndTimeMs("publishKeyboardWillChangeFrame", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageEventPublisher");
                SnsMethodCalculate.markStartTimeMs("publishKeyboardDidChangeFrame", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageEventPublisher");
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("keyboardHeight", Float.valueOf(f16));
                g0Var.a("onKeyboardDidChangeFrame", jSONObject4);
                SnsMethodCalculate.markEndTimeMs("publishKeyboardDidChangeFrame", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageEventPublisher");
            }
            this.f339553d = i16;
        } else {
            if (this.f339553d > 0) {
                SnsMethodCalculate.markStartTimeMs("publishKeyboardWillHide", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageEventPublisher");
                SnsMethodCalculate.markStartTimeMs("publishVangoghPageEvent$default", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageEventPublisher");
                g0Var.a("onKeyboardWillHide", null);
                SnsMethodCalculate.markEndTimeMs("publishVangoghPageEvent$default", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageEventPublisher");
                SnsMethodCalculate.markEndTimeMs("publishKeyboardWillHide", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageEventPublisher");
                SnsMethodCalculate.markStartTimeMs("publishKeyboardDidHide", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageEventPublisher");
                SnsMethodCalculate.markStartTimeMs("publishVangoghPageEvent$default", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageEventPublisher");
                g0Var.a("onKeyboardDidHide", null);
                SnsMethodCalculate.markEndTimeMs("publishVangoghPageEvent$default", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageEventPublisher");
                SnsMethodCalculate.markEndTimeMs("publishKeyboardDidHide", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageEventPublisher");
            }
            this.f339553d = 0;
        }
        SnsMethodCalculate.markEndTimeMs("onKeyboardHeightChanged", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageKeyboardObserver");
    }
}
