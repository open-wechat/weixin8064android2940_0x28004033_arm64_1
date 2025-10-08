package h21;

import android.text.TextUtils;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lh21/n0;", "Lcom/tencent/mm/plugin/appbrand/jsapi/f0;", "<init>", "()V", "luggage-wxa-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class n0 implements com.tencent.mm.plugin.appbrand.jsapi.f0 {

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f258256d = new HashSet();

    /* renamed from: e, reason: collision with root package name */
    public r f258257e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.appcache.y3 f258258f;

    public final void a(r rVar, com.tencent.mm.plugin.appbrand.appcache.y3 y3Var, String str) {
        InputStream inputStreamI = y3Var.i(wm5.c.a(str, "plugin.json"));
        String strD = inputStreamI == null ? null : wm5.d.d(inputStreamI, StandardCharsets.UTF_8);
        InputStream inputStreamI2 = y3Var.i(wm5.c.a(str, "plugin-darkmode.json"));
        String strD2 = inputStreamI2 != null ? wm5.d.d(inputStreamI2, StandardCharsets.UTF_8) : null;
        rVar.getClass();
        Map mapEmptyMap = Collections.emptyMap();
        try {
            if (!TextUtils.isEmpty(strD)) {
                mapEmptyMap = r.i(new JSONObject(strD).optJSONObject(WxaLiteAppInfo.KEY_PAGE), rVar.f258347f, rVar.f258364z);
            }
        } catch (Exception e16) {
            Object[] objArr = new Object[3];
            objArr[0] = str;
            objArr[1] = Integer.valueOf(mapEmptyMap == null ? -1 : mapEmptyMap.size());
            objArr[2] = e16;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandAppConfig", "addPageConfigs(%s), parse extPagesJson(%d) get exception:%s", objArr);
        }
        Map mapEmptyMap2 = Collections.emptyMap();
        try {
            if (!TextUtils.isEmpty(strD2)) {
                mapEmptyMap2 = r.i(new JSONObject(strD2).optJSONObject(WxaLiteAppInfo.KEY_PAGE), rVar.f258348g, rVar.f258364z);
            }
        } catch (Exception e17) {
            Object[] objArr2 = new Object[3];
            objArr2[0] = str;
            objArr2[1] = Integer.valueOf(mapEmptyMap2 != null ? mapEmptyMap2.size() : -1);
            objArr2[2] = e17;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandAppConfig", "addPageConfigs(%s), parse extDarkModePagesJson(%d) get exception:%s", objArr2);
        }
        if (mapEmptyMap.isEmpty() && mapEmptyMap2.isEmpty()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAppConfig", "addPageConfigs(%s), extPages.size:%d, extDarkModePages.size:%d", str, Integer.valueOf(mapEmptyMap.size()), Integer.valueOf(mapEmptyMap2.size()));
        synchronized (rVar.f258349h) {
            ((HashMap) rVar.f258350i).putAll(mapEmptyMap);
            Map map = rVar.f258351m;
            if (map != null) {
                map.putAll(mapEmptyMap2);
            }
        }
    }
}
