package i31;

import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.appbrand.ui.record.WAGameRecordShareUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import oh5.f0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class k implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ int f266586a;

    /* renamed from: b */
    public final /* synthetic */ c0 f266587b;

    /* renamed from: c */
    public final /* synthetic */ int f266588c;

    /* renamed from: d */
    public final /* synthetic */ m f266589d;

    public k(int i16, c0 c0Var, int i17, m mVar) {
        this.f266586a = i16;
        this.f266587b = c0Var;
        this.f266588c = i17;
        this.f266589d = mVar;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) throws JSONException {
        f0 f0Var;
        if (i16 != this.f266586a) {
            return false;
        }
        m2.j("MicroMsg.WAGameJsApiScreenRecorderShare", "on result callback, result code: %d", Integer.valueOf(i17));
        m mVar = this.f266589d;
        int i18 = this.f266588c;
        c0 c0Var = this.f266587b;
        if (i17 == -1) {
            Serializable serializableExtra = intent.getSerializableExtra("k_ext_data");
            if (serializableExtra != null) {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                for (Map.Entry entry : ((Map) serializableExtra).entrySet()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("optionKey", ((Number) entry.getKey()).intValue());
                    jSONObject2.put("errCode", ((WAGameRecordShareUI.ShareResult) entry.getValue()).f84961d);
                    jSONObject2.put("errMsg", ((WAGameRecordShareUI.ShareResult) entry.getValue()).f84962e);
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("shareResult", jSONArray);
                mVar.getClass();
                String str = TextUtils.isEmpty(null) ? "ok" : null;
                if (str == null) {
                    str = "";
                }
                String str2 = z.f182616a;
                try {
                    jSONObject.put("errno", 0);
                } catch (Exception e16) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                }
                c0Var.a(i18, mVar.u(str, jSONObject));
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                mVar.getClass();
                String str3 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
                String str4 = str3 != null ? str3 : "";
                String str5 = z.f182616a;
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("errno", 4);
                } catch (Exception e17) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
                }
                c0Var.a(i18, mVar.u(str4, jSONObject3));
            }
        } else if (i17 != 0) {
            this.f266589d.F(this.f266587b, this.f266588c, 1, 804, "share video failed!");
        } else {
            m2.j("MicroMsg.WAGameJsApiScreenRecorderShare", "user cancelled share!", null);
            Map map = new HashMap(1);
            map.put("errCode", 803);
            c0Var.a(i18, mVar.r("fail: user cancelled", map));
        }
        return true;
    }
}
