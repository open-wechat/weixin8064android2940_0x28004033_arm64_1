package m94;

import com.tencent.liteapp.ui.WxaLiteAppBaseView;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lm94/o;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "plugin-topstory_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public class o extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        m2.j("MicroMsg.LiteJsApiShowNavBarShadow", jSONObject != null ? jSONObject.toString() : null, null);
        if (jSONObject != null) {
            try {
                LiteAppCenter.ILiteAppUICallback uICallback = LiteAppCenter.getUICallback(this.f134946e.f335423a);
                if (uICallback != null && (uICallback instanceof WxaLiteAppBaseView)) {
                    String string = jSONObject.getString("color");
                    kotlin.jvm.internal.o.d(string);
                    String strSubstring = string.substring(1, string.length());
                    kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                    int i16 = (int) (jSONObject.getDouble("alpha") * 255);
                    wk5.a.a(16);
                    ((t0) t0.f344539d).B(new n(uICallback, Integer.parseInt(strSubstring, 16) + (i16 * TPMediaCodecProfileLevel.HEVCMainTierLevel62)));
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
