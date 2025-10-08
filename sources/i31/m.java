package i31;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.appbrand.ui.record.WAGameRecordShareLandscapeUI;
import com.tencent.mm.plugin.appbrand.ui.record.WAGameRecordShareUI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import oh5.f0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p31.n0;

/* loaded from: classes6.dex */
public final class m extends f {
    public static final int CTRL_INDEX = 1169;
    public static final String NAME = "shareGameRecorderVideo";

    @Override // i31.f
    public void G(c0 env, int i16, c editSrc, String title, JSONArray shareOptions, n0 data, JSONObject jsonObject) throws JSONException {
        String str;
        String str2;
        String str3;
        String str4;
        int i17;
        f0 f0Var;
        int i18;
        AppBrandInitConfigWC appBrandInitConfigWCA0;
        AppBrandInitConfigWC appBrandInitConfigWCA02;
        nb1.g gVar;
        nb1.n orientationHandler;
        o.g(env, "env");
        o.g(editSrc, "editSrc");
        o.g(title, "title");
        o.g(shareOptions, "shareOptions");
        o.g(data, "data");
        o.g(jsonObject, "jsonObject");
        m2.j("MicroMsg.WAGameJsApiScreenRecorderShare", "startEdit", null);
        int iA = je.a.a(this);
        Activity activityP0 = env.p0();
        if (activityP0 == null) {
            env.a(i16, o("fail:internal error invalid android context"));
            return;
        }
        ue.h.a(activityP0).f(new k(iA, env, i16, this));
        h7 h7VarL0 = env.l0();
        nb1.m mVarA = (h7VarL0 == null || (gVar = h7VarL0.Y) == null || (orientationHandler = gVar.getOrientationHandler()) == null) ? null : orientationHandler.a();
        int i19 = mVarA == null ? -1 : j.f266585a[mVarA.ordinal()];
        Class cls = i19 != -1 ? (i19 == 1 || i19 == 2) ? WAGameRecordShareUI.class : WAGameRecordShareLandscapeUI.class : null;
        if (cls != null) {
            Intent intent = new Intent(activityP0, (Class<?>) cls);
            intent.putExtra("k_ext_absFilePath", editSrc.f266540a);
            intent.putExtra("k_ext_appid", env.getAppId());
            intent.putExtra("k_ext_configJson", jsonObject.optString("configJson"));
            ArrayList<Integer> arrayList = new ArrayList<>();
            try {
                je.e.b(shareOptions, new l(arrayList));
                i18 = 4;
            } catch (JSONException e16) {
                m2.n("MicroMsg.WAGameJsApiScreenRecorderShare", e16, "", new Object[0]);
                String str5 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
                if (str5 == null) {
                    str5 = "";
                }
                String str6 = z.f182616a;
                JSONObject jSONObject = new JSONObject();
                i18 = 4;
                try {
                    jSONObject.put("errno", 4);
                } catch (Exception e17) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
                }
                env.a(i16, u(str5, jSONObject));
            }
            intent.putIntegerArrayListExtra("k_ext_share_options", arrayList);
            intent.putExtra("k_ext_appName", (env.I0() == null || env.I0().i0() == null) ? "" : env.I0().i0().f258266d);
            intent.putExtra("k_ext_share_title", jsonObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE));
            intent.putExtra("k_ext_share_desc", jsonObject.optString("desc"));
            k6 k6VarI0 = env.I0();
            intent.putExtra("k_ext_app_version", (k6VarI0 == null || (appBrandInitConfigWCA02 = k6VarI0.a0()) == null) ? 0 : appBrandInitConfigWCA02.L);
            k6 k6VarI02 = env.I0();
            intent.putExtra("k_ext_app_version_type", (k6VarI02 == null || (appBrandInitConfigWCA0 = k6VarI02.a0()) == null) ? 0 : appBrandInitConfigWCA0.f72851g);
            intent.putExtra("k_ext_is_dev_edited", jsonObject.optInt("isDevRequestEdit", 0));
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(iA));
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            i17 = i18;
            str = "";
            str2 = "errno";
            str3 = "makeReturnJson with JSONObject, put errno, e=%s";
            str4 = "MicroMsg.AppBrandJsApi";
            ie0.a.k(activityP0, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/game/jsapi/screenrecorder/WAGameJsApiScreenRecorderShare", "startEdit", "(Lcom/tencent/mm/plugin/appbrand/service/AppBrandServiceWC;ILcom/tencent/mm/plugin/appbrand/game/jsapi/screenrecorder/WAGameJsApiScreenRecorderBase$WxaFile;Ljava/lang/String;Lorg/json/JSONArray;Lcom/tencent/mm/plugin/appbrand/game/screenrecorder/GameRecorderMgr$RemuxResult;Lorg/json/JSONObject;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
            f0Var = f0.f319900a;
        } else {
            str = "";
            str2 = "errno";
            str3 = "makeReturnJson with JSONObject, put errno, e=%s";
            str4 = "MicroMsg.AppBrandJsApi";
            i17 = 4;
            f0Var = null;
        }
        if (f0Var == null) {
            String str7 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            String str8 = str7 == null ? str : str7;
            String str9 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(str2, i17);
            } catch (Exception e18) {
                m2.e(str4, str3, e18);
            }
            env.a(i16, u(str8, jSONObject2));
        }
    }
}
