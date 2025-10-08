package i51;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import qw2.k1;

/* loaded from: classes8.dex */
public final /* synthetic */ class l$$b implements k1 {

    /* renamed from: a */
    public final /* synthetic */ l f267028a;

    /* renamed from: b */
    public final /* synthetic */ c0 f267029b;

    /* renamed from: c */
    public final /* synthetic */ int f267030c;

    public /* synthetic */ l$$b(l lVar, c0 c0Var, int i16) {
        this.f267028a = lVar;
        this.f267029b = c0Var;
        this.f267030c = i16;
    }

    public final void a(int i16, int i17, boolean z16) throws JSONException {
        l lVar = this.f267028a;
        lVar.getClass();
        c0 c0Var = this.f267029b;
        int i18 = this.f267030c;
        if (!z16) {
            HashMap map = new HashMap(2);
            map.put("selectedIndex", Integer.valueOf(i16));
            map.put("cgiCode", Integer.valueOf(i17));
            String str = z.f182616a;
            map.put("errno", 0);
            c0Var.a(i18, lVar.t("ok", map));
            return;
        }
        m2.j("JsApiShareInvitationToLiveRoom", "panel is canceled", null);
        String str2 = TextUtils.isEmpty(null) ? "cancel" : null;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = z.f182616a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 1);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        c0Var.a(i18, lVar.u(str2, jSONObject));
    }
}
