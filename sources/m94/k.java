package m94;

import android.content.Context;
import android.graphics.RectF;
import com.tencent.liteapp.ui.WxaLiteAppBaseView;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lm94/k;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "plugin-topstory_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class k extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        m2.j("MicroMsg.LiteAppJsApiK1kContainerCommand", jSONObject != null ? jSONObject.toString() : null, null);
        if (jSONObject != null) {
            try {
                LiteAppCenter.ILiteAppUICallback uICallback = LiteAppCenter.getUICallback(this.f134946e.f335423a);
                if (uICallback != null && (uICallback instanceof WxaLiteAppBaseView) && ((WxaLiteAppBaseView) uICallback).getRootView() != null) {
                    String string = jSONObject.getString("action");
                    if (kotlin.jvm.internal.o.b("setScrollEnaled", string)) {
                        ((t0) t0.f344539d).B(new i(uICallback, jSONObject.getBoolean("enabled")));
                    } else {
                        if (!kotlin.jvm.internal.o.b("setScrollAreas", string)) {
                            this.f134947f.a("action not support");
                            return;
                        }
                        JSONArray jSONArray = jSONObject.getJSONArray("scrollAreas");
                        kotlin.jvm.internal.o.f(jSONArray, "getJSONArray(...)");
                        ArrayList arrayList = new ArrayList();
                        int length = jSONArray.length();
                        for (int i16 = 0; i16 < length; i16++) {
                            RectF rectF = new RectF();
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
                            float f16 = 0.0f;
                            rectF.left = is4.a.a(c(), jSONObjectOptJSONObject != null ? (float) jSONObjectOptJSONObject.optDouble("x") : 0.0f);
                            rectF.top = is4.a.a(c(), jSONObjectOptJSONObject != null ? (float) jSONObjectOptJSONObject.optDouble("y") : 0.0f);
                            rectF.right = rectF.left + is4.a.a(c(), jSONObjectOptJSONObject != null ? (float) jSONObjectOptJSONObject.getDouble("width") : 0.0f);
                            float f17 = rectF.top;
                            Context contextC = c();
                            if (jSONObjectOptJSONObject != null) {
                                f16 = (float) jSONObjectOptJSONObject.getDouble("height");
                            }
                            rectF.bottom = f17 + is4.a.a(contextC, f16);
                            arrayList.add(rectF);
                        }
                        ((t0) t0.f344539d).B(new j(uICallback, arrayList));
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("retCode", "0");
                    this.f134947f.d(jSONObject2, false);
                    return;
                }
                this.f134947f.a("cannot find view");
            } catch (Exception unused) {
                this.f134947f.a("Error");
            }
        }
    }
}
