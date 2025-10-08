package vm2;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.l9;
import wq4.yw3;

/* loaded from: classes2.dex */
public final class t implements l9 {

    /* renamed from: a */
    public final /* synthetic */ w f384666a;

    public t(w wVar) {
        this.f384666a = wVar;
    }

    @Override // pp2.l9
    public boolean a(long j16, long j17, String str, Object obj, int i16) {
        if (kotlin.jvm.internal.o.b(str, "postChooseMusicAction")) {
            w wVar = this.f384666a;
            wVar.getClass();
            if (obj instanceof JSONObject) {
                try {
                    m2.j("FinderMusicOrAudioWidget", "[postChooseMusicAction] data:" + obj, null);
                    JSONObject jSONObjectOptJSONObject = ((JSONObject) obj).optJSONObject("jump_info_config");
                    JSONObject jSONObjectOptJSONObject2 = ((JSONObject) obj).optJSONObject("lite_app_config");
                    FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
                    finderJumpInfo.setRecommend_reason(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("recommend_reason") : null);
                    finderJumpInfo.setWording(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("wording") : null);
                    finderJumpInfo.setReport_info(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("report_info") : null);
                    finderJumpInfo.setBusiness_type(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("business_type") : 0);
                    finderJumpInfo.setIcon_url(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("icon_url") : null);
                    finderJumpInfo.setExt_info(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("ext_buff_string") : null);
                    finderJumpInfo.setJumpinfo_type(6);
                    yw3 yw3Var = new yw3();
                    yw3Var.set(0, jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString(ConstantsKinda.INTENT_LITEAPP_APPID) : null);
                    yw3Var.set(1, jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString(ConstantsKinda.INTENT_LITEAPP_PATH) : null);
                    yw3Var.set(2, jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("query") : null);
                    yw3Var.set(3, jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("default_url") : null);
                    yw3Var.set(4, Integer.valueOf((int) ((jSONObjectOptJSONObject2 != null ? (float) jSONObjectOptJSONObject2.optDouble(ConstantsKinda.INTENT_LITEAPP_HEIGHT_PERCENT) : 0.0f) * 100)));
                    yw3Var.set(5, Float.valueOf(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optInt("half_height") : 0.0f));
                    yw3Var.set(6, Integer.valueOf(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optInt("open_type") : 0));
                    yw3Var.set(7, Boolean.valueOf(jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.optInt("is_transparent") == 1));
                    yw3Var.set(8, Boolean.valueOf(jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.optInt("is_forbid_rightgesture") == 1));
                    String strOptString = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString(ConstantsKinda.INTENT_LITEAPP_EXTRA_DATA) : null;
                    if (strOptString == null) {
                        strOptString = "";
                    }
                    yw3Var.set(9, com.tencent.mm.protobuf.g.c(strOptString));
                    yw3Var.set(10, jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("mini_version") : null);
                    yw3Var.set(11, Integer.valueOf(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optInt("position") : 0));
                    finderJumpInfo.setLite_app_info(yw3Var);
                    wVar.f384641f = finderJumpInfo;
                    wVar.h(finderJumpInfo);
                } catch (JSONException e16) {
                    m2.e("FinderMusicOrAudioWidget", String.valueOf(e16.getMessage()), null);
                }
            }
        }
        return true;
    }
}
