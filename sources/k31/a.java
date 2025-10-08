package k31;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class a extends f {
    public static final int CTRL_INDEX = 1347;
    public static final String NAME = "getLiteGameCapsuleWidgetRect";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        c0 c0Var = (c0) lVar;
        View viewFindViewById = c0Var.I0().U().findViewById(R.id.hqb);
        if (viewFindViewById == null) {
            String str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            if (str == null) {
                str = "";
            }
            String str2 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var.a(i16, u(str, jSONObject2));
            return;
        }
        int width = viewFindViewById.getWidth();
        int height = viewFindViewById.getHeight();
        int[] iArr = new int[2];
        viewFindViewById.getLocationInWindow(iArr);
        int i17 = iArr[1];
        int i18 = iArr[0];
        Rect rect = new Rect(i18, i17, width + i18, height + i17);
        rect.left = zc1.z.e(rect.left);
        rect.top = zc1.z.e(rect.top);
        rect.right = zc1.z.e(rect.right);
        rect.bottom = zc1.z.e(rect.bottom);
        HashMap map = new HashMap(6);
        map.put("left", Integer.valueOf(rect.left));
        map.put("top", Integer.valueOf(rect.top));
        map.put("right", Integer.valueOf(rect.right));
        map.put("bottom", Integer.valueOf(rect.bottom));
        map.put("width", Integer.valueOf(rect.width()));
        map.put("height", Integer.valueOf(rect.height()));
        Object[] objArr = {c0Var.getAppId(), map};
        int i19 = uk.b.f373543a;
        m2.j("MicroMsg.JsApiGetLiteGameCapsuleWidgetRect", "get with appid:[%s], return %s", objArr);
        String str3 = z.f182616a;
        map.put("errno", 0);
        c0Var.a(i16, t("ok", map));
    }
}
