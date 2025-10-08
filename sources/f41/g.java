package f41;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.utils.h4;
import com.tencent.mm.plugin.appbrand.utils.x3;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class g implements x3 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f225819a;

    /* renamed from: b */
    public final /* synthetic */ int f225820b;

    /* renamed from: c */
    public final /* synthetic */ i f225821c;

    /* renamed from: d */
    public final /* synthetic */ di5.a f225822d;

    public g(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, i iVar, di5.a aVar) {
        this.f225819a = lVar;
        this.f225820b = i16;
        this.f225821c = iVar;
        this.f225822d = aVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.x3
    public final void a(h4 res) throws JSONException {
        String str;
        String str2;
        kotlin.jvm.internal.o.g(res, "res");
        int iOrdinal = res.ordinal();
        i iVar = this.f225821c;
        int i16 = this.f225820b;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f225819a;
        if (iOrdinal == 0) {
            iVar.getClass();
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i16, iVar.u(str2, jSONObject));
            return;
        }
        if (iOrdinal == 1) {
            this.f225822d.invoke();
            return;
        }
        if (iOrdinal != 2) {
            return;
        }
        iVar.getClass();
        str = TextUtils.isEmpty(null) ? "fail:system permission denied" : null;
        str2 = str != null ? str : "";
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 3);
        } catch (Exception e17) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        lVar.a(i16, iVar.u(str2, jSONObject2));
    }
}
