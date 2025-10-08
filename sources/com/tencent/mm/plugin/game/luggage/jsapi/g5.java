package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.plugin.game.api.GameInputConfig;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class g5 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "showInputToolView";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        if (bVar == null) {
            return;
        }
        JSONObject jSONObject = bVar.f443392b.f380908c;
        Context context = ((zc.a) bVar.f443391a).getContext();
        if (jSONObject == null || context == null) {
            bVar.c("invalid_params", null);
            return;
        }
        String strOptString = jSONObject.optString("toolViewType");
        String strOptString2 = jSONObject.optString("gamecenter_identifier");
        String strOptString3 = jSONObject.optString("configdict");
        if (x8.K0(strOptString) || x8.K0(strOptString3) || x8.K0(strOptString2)) {
            bVar.c("invalid_params", null);
            return;
        }
        if (kotlin.jvm.internal.o.b(strOptString, LiteAppCenter.FRAMEWORK_TYPE_NONE)) {
            bVar.a();
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(strOptString3);
            GameInputConfig gameInputConfig = new GameInputConfig();
            gameInputConfig.textPlaceHolder = jSONObject2.optString("textPlaceHolder", "");
            gameInputConfig.emoticonBoardViewType = jSONObject2.optString("emoticonBoardViewType", "");
            gameInputConfig.contentText = jSONObject2.optString("contentText", "");
            gameInputConfig.stickBtmIfNonEmpty = jSONObject2.optBoolean("stickBtmIfNonEmpty", false);
            gameInputConfig.forceClearContent = jSONObject2.optBoolean("forceClearContent", false);
            gameInputConfig.hideImgBtn = jSONObject2.optBoolean("hideImgBtn", false);
            gameInputConfig.forceUserInterfaceStyle = jSONObject2.optInt("forceUserInterfaceStyle", 0);
            gameInputConfig.showEmojiQuickInputView = jSONObject2.optBoolean("showEmojiQuickInputView", false);
            gameInputConfig.canShowAtSomeoneView = jSONObject2.optBoolean("canShowAtSomeoneView", false);
            gameInputConfig.quickEmojiList = jSONObject2.optString("quickEmojiList", "");
            gameInputConfig.maxInputCharsCo = jSONObject2.optInt("maxInputCharsCo", 1000);
            gameInputConfig.canSendWithoutText = jSONObject2.optBoolean("canSendWithoutText", false);
            gameInputConfig.identifier = jSONObject2.optString(TXLivePluginDef.ParamKey.CALL_MANAGER_ID_KEY, "");
            gameInputConfig.isToolsProcess = com.tencent.mm.sdk.platformtools.a3.v();
            gameInputConfig.atContentId = jSONObject2.optString("contentId", "");
            gameInputConfig.atContext = jSONObject2.optString("context", "");
            gameInputConfig.atLimit = jSONObject2.optInt("limit", 50);
            gameInputConfig.maxInputCharsCount = jSONObject2.optInt("maxInputCharsCount", 1000);
            gameInputConfig.returnKeyType = jSONObject2.optString("returnKeyType", "send");
            gameInputConfig.identifier = strOptString2;
            Intent intent = new Intent();
            intent.putExtra("game_center_input_config", gameInputConfig);
            intent.putExtra("game_center_input_view_type", strOptString);
            oq4.l.j(context, "game", ".luggage.ui.circle.PostCommentDialogUI", intent, null);
            vt2.y0 y0Var = vt2.x0.f386125a;
            y0Var.f386126a.put(strOptString2, new f5(this, bVar, strOptString2));
        } catch (JSONException unused) {
            bVar.c("configdict is not json obj", null);
        }
    }
}
