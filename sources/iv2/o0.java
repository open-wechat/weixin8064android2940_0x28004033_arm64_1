package iv2;

import android.content.Context;
import android.content.Intent;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.plugin.game.api.GameInputConfig;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import vt2.x0;
import vt2.y0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Liv2/o0;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-game_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class o0 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        Context contextC = c();
        if (jSONObject == null || contextC == null) {
            this.f134947f.a("invalid_params");
            return;
        }
        String strOptString = jSONObject.optString("toolViewType");
        String strOptString2 = jSONObject.optString("gamecenter_identifier");
        String strOptString3 = jSONObject.optString("configdict");
        if (x8.K0(strOptString) || x8.K0(strOptString3) || x8.K0(strOptString2)) {
            this.f134947f.a("invalid_params");
            return;
        }
        if (kotlin.jvm.internal.o.b(strOptString, LiteAppCenter.FRAMEWORK_TYPE_NONE)) {
            this.f134947f.a(LiteAppCenter.FRAMEWORK_TYPE_NONE);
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
            gameInputConfig.isToolsProcess = a3.v();
            gameInputConfig.atContentId = jSONObject2.optString("contentId", "");
            gameInputConfig.atContext = jSONObject2.optString("context", "");
            gameInputConfig.atLimit = jSONObject2.optInt("limit", 50);
            gameInputConfig.maxInputCharsCount = jSONObject2.optInt("maxInputCharsCount", 1000);
            gameInputConfig.returnKeyType = jSONObject2.optString("returnKeyType", "send");
            gameInputConfig.identifier = strOptString2;
            Intent intent = new Intent();
            intent.putExtra("game_center_input_config", gameInputConfig);
            intent.putExtra("game_center_input_view_type", strOptString);
            oq4.l.j(contextC, "game", ".luggage.ui.circle.PostCommentDialogUI", intent, null);
            y0 y0Var = x0.f386125a;
            y0Var.f386126a.put(strOptString2, new n0(strOptString2));
        } catch (JSONException unused) {
            this.f134947f.a("configdict is not json obj");
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 0;
    }
}
