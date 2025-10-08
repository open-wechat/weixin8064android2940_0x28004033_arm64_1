package com.tencent.mm.plugin.game.model;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class g1 implements View.OnClickListener {

    /* renamed from: d */
    public int f131883d;

    /* renamed from: e */
    public final Context f131884e;

    public g1(Context context) {
        this.f131884e = context;
    }

    public static int a(Context context, e1 e1Var, r0 r0Var, String str, int i16) {
        int i17 = r0Var.f131992d;
        int iB = 3;
        if (i17 == 1) {
            ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
            if (com.tencent.mm.pluginsdk.model.app.w.q(context, str)) {
                f.j(context, str);
            } else {
                iB = b(context, str, i16);
            }
        } else {
            if (i17 != 2) {
                if (i17 == 3) {
                    return b(context, str, i16);
                }
                if (i17 == 4) {
                    if (e1Var != null) {
                        e1Var.field_isRead = true;
                        ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().update(e1Var, new String[0]);
                    }
                    Intent intent = new Intent();
                    if (((ud0.i) ((ud0.l) bv4.n0.c(ud0.l.class))).aa(iw1.d0.clicfg_game_open_message_center_v2, 1) == 1) {
                        intent.setClassName(context, "com.tencent.mm.plugin.game.ui.chat_tab.ChatRoomTabUI");
                    } else {
                        intent.setClassName(context, "com.tencent.mm.plugin.game.ui.GameMessageUI");
                    }
                    intent.putExtra("game_report_from_scene", i16);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/game/model/GameMessageClickListener", "dealMsgJumpMsgCenter", "(Landroid/content/Context;Lcom/tencent/mm/plugin/game/model/GameMessage;I)I", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(context, "com/tencent/mm/plugin/game/model/GameMessageClickListener", "dealMsgJumpMsgCenter", "(Landroid/content/Context;Lcom/tencent/mm/plugin/game/model/GameMessage;I)I", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    return 6;
                }
                if (i17 == 5) {
                    if (x8.K0(r0Var.jump_url)) {
                        return 0;
                    }
                    if (aw2.f.c(context, r0Var.jump_url)) {
                        return 30;
                    }
                    aw2.f.s(context, r0Var, "", "", null);
                    return 7;
                }
                if (i17 != 7) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameMessageClickListener", "unknown msg jump type = " + r0Var.f131992d, null);
                    return 0;
                }
                Intent intent2 = new Intent();
                intent2.putExtra("key_can_select_video_and_pic", true);
                intent2.putExtra("key_send_raw_image", false);
                intent2.putExtra("max_select_count", 9);
                intent2.putExtra("query_source_type", 15);
                intent2.putExtra("query_media_type", 2);
                intent2.putExtra("show_header_view", false);
                intent2.addFlags(67108864);
                intent2.putExtra("game_haowan_ignore_video_preview", true);
                intent2.putExtra("game_haowan_force_select", true);
                intent2.putExtra("game_straight_to_publish", true);
                intent2.putExtra("game_media_default_type", 1);
                oq4.l.j(context, "game", ".media.GamePublishGalleryUI", intent2, null);
                return 0;
            }
            ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
            if (com.tencent.mm.pluginsdk.model.app.w.q(context, str)) {
                f.j(context, str);
            } else {
                iB = 0;
            }
        }
        return iB;
    }

    public static int b(Context context, String str, int i16) {
        if (x8.K0(str)) {
            return 0;
        }
        Bundle bundle = new Bundle();
        bundle.putCharSequence("game_app_id", str);
        bundle.putInt("game_report_from_scene", i16);
        return aw2.f.o(context, str, null, bundle, 0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/model/GameMessageClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() == null || !(view.getTag() instanceof f1)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameMessageClickListener", "v.getTag is null", null);
            ie0.a.h(this, "com/tencent/mm/plugin/game/model/GameMessageClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        f1 f1Var = (f1) view.getTag();
        e1 e1Var = f1Var.f131874a;
        if (e1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameMessageClickListener", "message is null", null);
            ie0.a.h(this, "com/tencent/mm/plugin/game/model/GameMessageClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        String str = f1Var.f131875b;
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameMessageClickListener", "jumpId is null", null);
            ie0.a.h(this, "com/tencent/mm/plugin/game/model/GameMessageClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        r0 r0Var = (r0) e1Var.Z1.get(str);
        if (r0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameMessageClickListener", "jumpInfo is null", null);
            ie0.a.h(this, "com/tencent/mm/plugin/game/model/GameMessageClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        e1 e1Var2 = f1Var.f131874a;
        int iA = a(this.f131884e, e1Var2, r0Var, e1Var2.field_appId, com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX);
        if (iA != 0) {
            com.tencent.mm.game.report.l.d(this.f131884e, 13, com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX, f1Var.f131876c, iA, 0, e1Var2.field_appId, this.f131883d, e1Var2.L2, e1Var2.field_gameMsgId, e1Var2.M2, com.tencent.mm.game.report.l.a(null, null, e1Var2.N2, null));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/model/GameMessageClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public g1(Context context, int i16) {
        this.f131884e = context;
        this.f131883d = i16;
    }
}
