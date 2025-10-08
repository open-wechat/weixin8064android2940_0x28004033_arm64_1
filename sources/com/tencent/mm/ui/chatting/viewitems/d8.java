package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import wq4.a72;
import wq4.po0;
import wq4.rm2;
import wq4.wm2;

/* loaded from: classes7.dex */
public abstract class d8 {

    /* renamed from: a, reason: collision with root package name */
    public static final ij0.i f190787a;

    static {
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        f190787a = fVar.a();
    }

    public static wm2 a(rn0.q qVar) {
        pp2.e eVar = (pp2.e) qVar.x(pp2.e.class);
        if (eVar != null) {
            return eVar.f329422b;
        }
        return null;
    }

    public static void b(Activity activity, com.tencent.mm.storage.i8 i8Var) {
        rn0.q qVarU;
        if (com.tencent.mm.sdk.platformtools.x8.K0(i8Var.j()) || (qVarU = rn0.q.u(i8Var.j())) == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) MsgRetransmitUI.class);
        intent.putExtra("Retr_Msg_Id", i8Var.getMsgId());
        intent.putExtra("Retr_MsgTalker", i8Var.V0());
        intent.putExtra("Retr_Msg_Type", 32);
        intent.putExtra("Multi_Retr", true);
        intent.putExtra("Retr_Msg_content", rn0.q.t(qVarU, null, null));
        intent.putExtra("Retr_go_to_chattingUI", false);
        intent.putExtra("Retr_show_success_tips", true);
        intent.putExtra("scene_from", 17);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderMusicTopic", "retransmit", "(Landroid/app/Activity;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderMusicTopic", "retransmit", "(Landroid/app/Activity;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public static void c(Context context, com.tencent.mm.storage.i8 i8Var, wm2 wm2Var) throws JSONException {
        Intent intent = new Intent();
        intent.putExtra("key_feed_id", ah0.v.Y(wm2Var.getString(7)));
        intent.putExtra("key_topic_title", wm2Var.getString(0));
        intent.putExtra("key_topic_type", wm2Var.getInteger(1));
        int i16 = 6;
        if (wm2Var.getInteger(1) == 15 && ((po0) wm2Var.getCustom(6)) != null) {
            intent.putExtra("key_activity_name", ((po0) wm2Var.getCustom(6)).getString(1));
            intent.putExtra("key_activity_id", ah0.v.Y(((po0) wm2Var.getCustom(6)).getString(0)));
            intent.putExtra("key_nick_name", ((po0) wm2Var.getCustom(6)).getString(2));
            intent.putExtra("key_display_mask", ((po0) wm2Var.getCustom(6)).getLong(4));
            intent.putExtra("key_cover_url", wm2Var.getString(2));
        }
        a72 a72Var = new a72();
        if (((rm2) wm2Var.getCustom(4)) != null) {
            a72Var.set(5, ((rm2) wm2Var.getCustom(4)).getString(0));
            a72Var.set(0, Float.valueOf(((rm2) wm2Var.getCustom(4)).getFloat(1)));
            a72Var.set(1, Float.valueOf(((rm2) wm2Var.getCustom(4)).getFloat(2)));
            try {
                intent.putExtra("key_topic_poi_location", a72Var.toByteArray());
            } catch (IOException unused) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.ChattingItemAppMsgFinderTopic", "location toByteArray exception", null);
            }
        }
        intent.putExtra("key_finder_teen_mode_check", true);
        intent.putExtra("key_from_user", i8Var.V0());
        intent.putExtra("key_report_scene", com.tencent.mm.storage.d3.E4(i8Var.V0()) ? 2 : 1);
        intent.putExtra("KEY_TAB_TYPE", 6);
        if (com.tencent.mm.storage.d3.E4(i8Var.V0())) {
            intent.putExtra("key_finder_teen_mode_scene", 2);
        } else {
            intent.putExtra("key_finder_teen_mode_scene", 1);
            i16 = 5;
        }
        intent.putExtra("key_source_postion", i16);
        intent.putExtra("key_finder_teen_mode_user_name", "");
        intent.putExtra("key_finder_teen_mode_user_id", "");
        int i17 = wm2Var.getInteger(1) != 7 ? 22 : 59;
        intent.putExtra("key_activity_profile_src_type", "3");
        intent.putExtra("key_entrance_type", 0);
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(com.tencent.mm.storage.d3.E4(i8Var.V0()) ? 3 : 2, 2, i17, intent);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        if (!((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg()) {
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).qh(context);
            return;
        }
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        com.tencent.mm.plugin.finder.assist.j0.og((com.tencent.mm.plugin.finder.assist.j0) mVarC, context, intent, false, 4, null);
    }
}
