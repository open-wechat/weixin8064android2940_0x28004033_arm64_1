package ov2;

import com.tencent.mm.plugin.game.luggage.ui.circle.GameEmojiPickView;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class r implements com.tencent.mm.pluginsdk.ui.k0 {

    /* renamed from: a */
    public final /* synthetic */ GameEmojiPickView f322666a;

    public r(GameEmojiPickView gameEmojiPickView) {
        this.f322666a = gameEmojiPickView;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) throws JSONException {
        String strValueOf;
        GameEmojiPickView gameEmojiPickView = this.f322666a;
        com.tencent.mm.pluginsdk.ui.k0 k0Var = gameEmojiPickView.f131573d;
        if (k0Var == null) {
            kotlin.jvm.internal.o.o("textListener");
            throw null;
        }
        k0Var.a(str);
        if (gameEmojiPickView.getPickEmojiStr().length() > 0) {
            strValueOf = gameEmojiPickView.getPickEmojiStr() + ';' + str;
        } else {
            strValueOf = String.valueOf(str);
        }
        gameEmojiPickView.setPickEmojiStr(strValueOf);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("emoticonID", str);
        } catch (JSONException unused) {
        }
        com.tencent.mm.game.report.l.c(gameEmojiPickView.getContext(), 90, 9001, 1, 2, gameEmojiPickView.getMsourceScene(), jSONObject.toString());
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
    }
}
