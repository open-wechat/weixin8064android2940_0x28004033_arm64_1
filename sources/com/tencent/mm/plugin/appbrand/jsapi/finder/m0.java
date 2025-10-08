package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;
import pp2.f4;

/* loaded from: classes7.dex */
public class m0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "shareFinderEndorsementToFriend";

    static {
        rn0.r.f347531a.add(new k0());
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        if (!(lVar.getContext() instanceof Activity) || jSONObject == null) {
            lVar.a(i16, "fail");
            return;
        }
        String strOptString = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
        String strOptString2 = jSONObject.optString("desc", "");
        String strOptString3 = jSONObject.optString("relativePath", "");
        int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        jSONObject.optString("sceneNote", "");
        String strOptString4 = jSONObject.optString("appid", "");
        rn0.q qVar = new rn0.q();
        f4 f4Var = new f4();
        f4Var.f329445b = strOptString;
        f4Var.f329446c = strOptString2;
        f4Var.f329447d = strOptString3;
        f4Var.f329449f = strOptString4;
        f4Var.f329448e = iOptInt;
        qVar.f347435i = 81;
        qVar.f347439j = a3.f181960a.getString(R.string.f48243gj0);
        qVar.f347423f = strOptString;
        qVar.P1 = strOptString2;
        qVar.f(f4Var);
        String strT = rn0.q.t(qVar, null, null);
        m2.j("MicroMsg.Finder.JsApiShareFinderEndorsementToFriend", "msgContent %s", strT);
        Intent intent = new Intent();
        intent.setClassName(lVar.getContext(), "com.tencent.mm.ui.transmit.MsgRetransmitUI");
        intent.putExtra("Retr_Msg_Type", 19);
        intent.putExtra("Retr_Msg_content", strT);
        intent.putExtra("Multi_Retr", false);
        intent.putExtra("Retr_go_to_chattingUI", false);
        intent.putExtra("Retr_show_success_tips", true);
        ue.h.a(lVar.getContext()).j(intent, new l0(this, lVar, i16));
    }
}
