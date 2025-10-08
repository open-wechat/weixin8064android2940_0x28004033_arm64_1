package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.MMActivity;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class y1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 996;
    private static final String NAME = "createVestUser";

    /* renamed from: g, reason: collision with root package name */
    public final int f75329g = je.a.a(this);

    public static final void C(y1 y1Var, Intent intent, t8 t8Var, int i16, int i17) {
        if (intent == null) {
            t8Var.a(i16, y1Var.o("fail"));
            return;
        }
        if (i17 == 0) {
            t8Var.a(i16, y1Var.o("fail cancel"));
            return;
        }
        y1Var.getClass();
        int intExtra = intent.getIntExtra(gl.d4.COL_ID, -1);
        String stringExtra = intent.getStringExtra("desc");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = intent.getStringExtra("nickname");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        String stringExtra3 = intent.getStringExtra("avatarurl");
        String str = stringExtra3 != null ? stringExtra3 : "";
        if (!(stringExtra2.length() == 0)) {
            if (!(str.length() == 0)) {
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                map2.put("headImg", str);
                map2.put("nickname", stringExtra2);
                map2.put(gl.d4.COL_ID, Integer.valueOf(intExtra));
                map2.put("desc", stringExtra);
                map.put("userInfo", map2);
                t8Var.a(i16, y1Var.r("ok", map));
                return;
            }
        }
        t8Var.a(i16, y1Var.o("fail"));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        if (t8Var == null) {
            return;
        }
        if (jSONObject == null) {
            t8Var.a(i16, o("fail:invalid data"));
        }
        kotlin.jvm.internal.o.d(jSONObject);
        if (t8Var.p0() == null) {
            t8Var.a(i16, o("fail:internal error invalid android context"));
        }
        jSONObject.optInt("sessionId", 0);
        String strOptString = jSONObject.optString("defaultAvatarUrl", "");
        String strOptString2 = jSONObject.optString("defaultAvatarFileId", "");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("editAvatarInfo");
        String appId = t8Var.getAppId();
        Activity activityP0 = t8Var.p0();
        kotlin.jvm.internal.o.f(activityP0, "getPageContext(...)");
        kotlin.jvm.internal.o.d(strOptString);
        kotlin.jvm.internal.o.d(strOptString2);
        Intent intent = new Intent();
        intent.putExtra("0", appId);
        intent.putExtra("extra_call_by_appbrand", true);
        intent.putExtra("default_fileid", strOptString2);
        if (jSONObjectOptJSONObject != null) {
            intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, t8Var.getContext().getResources().getString(R.string.d4w));
            intent.putExtra("extra_is_edit_page", true);
            intent.putExtra("extra_edit_avatar_id", jSONObjectOptJSONObject.optString(gl.d4.COL_ID));
            intent.putExtra("extra_edit_frefill_avatar_name", jSONObjectOptJSONObject.optString("nickname"));
            intent.putExtra("extra_edit_frefill_avatar_icon", jSONObjectOptJSONObject.optString("avatarUrl"));
        }
        boolean z16 = activityP0 instanceof MMActivity;
        int i17 = this.f75329g;
        if (z16) {
            oq4.l.w((MMActivity) activityP0, ".plugin.webview.ui.tools.CreateAvatarUI", intent, i17, new w1(this, t8Var, i16));
        } else if (activityP0 instanceof AppBrandUI) {
            ue.h.a(activityP0).f(new x1(this, t8Var, i16));
            oq4.l.v(activityP0, ".plugin.webview.ui.tools.CreateAvatarUI", intent, i17);
        }
    }
}
