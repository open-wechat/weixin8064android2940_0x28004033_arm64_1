package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.game.ui.chat_tab.ChatRoomTabUI;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class y3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameInfoViewForeign f133423d;

    public y3(GameInfoViewForeign gameInfoViewForeign) {
        this.f133423d = gameInfoViewForeign;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        int iV;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameInfoViewForeign$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object tag = view.getTag();
        String strD = null;
        GameInfoViewForeign gameInfoViewForeign = this.f133423d;
        if (tag == null || !(view.getTag() instanceof String)) {
            Intent intent = new Intent();
            if (((ud0.i) ((ud0.l) bv4.n0.c(ud0.l.class))).aa(iw1.d0.clicfg_game_open_message_center_v2, 1) == 1) {
                intent.setClass(gameInfoViewForeign.f132441d, ChatRoomTabUI.class);
            } else {
                intent.setClass(gameInfoViewForeign.f132441d, GameMessageUI.class);
            }
            intent.putExtra("game_report_from_scene", 1001);
            Context context = gameInfoViewForeign.f132441d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/game/ui/GameInfoViewForeign$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/game/ui/GameInfoViewForeign$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            iV = 6;
        } else {
            iV = aw2.f.v(gameInfoViewForeign.f132441d, (String) view.getTag(), "game_center_msgcenter", null);
        }
        int i16 = iV;
        String strValueOf = String.valueOf(5);
        if (strValueOf != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("function_type", "resource");
                jSONObject.put("function_value", strValueOf);
            } catch (JSONException unused) {
            }
            strD = xd0.a.d(jSONObject.toString());
        }
        com.tencent.mm.game.report.l.d(gameInfoViewForeign.f132441d, 10, 1001, gameInfoViewForeign.f132445h, i16, 0, null, gameInfoViewForeign.f132443f, 0, null, null, strD);
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameInfoViewForeign$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
