package c61;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.utils.s3;
import com.tencent.mm.plugin.appbrand.utils.t3;
import com.tencent.mm.plugin.appbrand.utils.u3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c1;

/* loaded from: classes8.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f19801d;

    /* renamed from: e */
    public final /* synthetic */ int f19802e;

    /* renamed from: f */
    public final /* synthetic */ w f19803f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, w wVar) {
        super(1);
        this.f19801d = lVar;
        this.f19802e = i16;
        this.f19803f = wVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        String strT;
        d61.z result = (d61.z) obj;
        kotlin.jvm.internal.o.g(result, "result");
        result.toString();
        boolean z16 = result instanceof d61.y;
        w wVar = this.f19803f;
        int i16 = this.f19802e;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f19801d;
        if (z16) {
            Map mapK = c1.k(new oh5.l("data", u3.e((byte[]) ((d61.y) result).f208354a)));
            wVar.getClass();
            if (u3.d(lVar.getF139120e(), mapK, (s3) lVar.b(s3.class)) == t3.FAIL_SIZE_EXCEED_LIMIT) {
                String str = TextUtils.isEmpty("fail:convert native buffer parameter fail. native buffer exceed size limit.") ? "fail:native buffer exceed size limit" : "fail:convert native buffer parameter fail. native buffer exceed size limit.";
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("errno", 2);
                } catch (Exception e16) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                }
                strT = wVar.u(str, jSONObject);
            } else {
                String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                mapK.put("errno", 0);
                strT = wVar.t("ok", mapK);
            }
            lVar.a(i16, strT);
        } else if (result instanceof d61.x) {
            d61.x xVar = (d61.x) result;
            String str4 = "fail:" + xVar.f208353b;
            int i17 = xVar.f208352a;
            lVar.a(i16, com.tencent.mm.plugin.appbrand.jsapi.nfc.v.a(wVar, i17, str4, c1.h(new oh5.l("errCode", Integer.valueOf(i17)))));
        }
        return oh5.f0.f319900a;
    }
}
