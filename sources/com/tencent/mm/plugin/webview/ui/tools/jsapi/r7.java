package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;
import java.util.HashMap;
import wq4.f65;
import wq4.tp3;

/* loaded from: classes7.dex */
public class r7 implements bu0.d2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175250d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f175251e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f175252f;

    public r7(y0 y0Var, gj4.y2 y2Var, String str) {
        this.f175252f = y0Var;
        this.f175250d = y2Var;
        this.f175251e = str;
    }

    @Override // bu0.d2
    public void I1(int i16, com.tencent.mm.modelbase.n1 n1Var) {
        f65 f65Var;
        com.tencent.mm.protobuf.f fVar;
        gj4.y2 y2Var = this.f175250d;
        y0 y0Var = this.f175252f;
        if (i16 != 0) {
            y0Var.j5(y2Var, "openEnterpriseChat:fail", null);
            return;
        }
        cu0.m0 m0Var = (cu0.m0) n1Var;
        com.tencent.mm.modelbase.o oVar = m0Var.f206066e;
        tp3 tp3Var = (oVar == null || (fVar = oVar.f66621b.f66604a) == null) ? null : (tp3) fVar;
        if (tp3Var == null || (f65Var = tp3Var.f410915d) == null || f65Var.f398833d != 0) {
            if (tp3Var == null || tp3Var.f410915d == null) {
                y0Var.j5(y2Var, "openEnterpriseChat:fail", null);
                return;
            }
            HashMap map = new HashMap();
            map.put("err_code", Integer.valueOf(tp3Var.f410915d.f398833d));
            String str = tp3Var.f410915d.f398834e;
            y0Var.j5(y2Var, str != null ? str : "openEnterpriseChat:fail", map);
            return;
        }
        String str2 = tp3Var.f410916e;
        String str3 = m0Var.f206067f;
        if (str3 == null) {
            y0Var.j5(y2Var, "openEnterpriseChat:fail", null);
            return;
        }
        cu0.h hVarO0 = bu0.x2.ya().O0(str3);
        if (hVarO0 == null || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            y0Var.j5(y2Var, "openEnterpriseChat:fail", null);
            return;
        }
        String str4 = this.f175251e;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str4) || !str4.equals("long")) {
            Intent intent = new Intent();
            intent.putExtra("Chat_User", str2);
            intent.putExtra("key_biz_chat_id", hVarO0.field_bizChatLocalId);
            intent.putExtra("finish_direct", true);
            intent.putExtra("key_need_send_video", false);
            intent.putExtra("key_is_biz_chat", true);
            oq4.l.u(y0Var.f175432d, ".ui.chatting.ChattingUI", intent, null);
        } else {
            Intent intent2 = new Intent();
            intent2.addFlags(67108864);
            intent2.putExtra("biz_chat_need_to_jump_to_chatting_ui", true);
            intent2.putExtra("Main_User", str2);
            intent2.putExtra("biz_chat_chat_id", hVarO0.field_bizChatLocalId);
            intent2.putExtra("biz_chat_from_scene", 8);
            oq4.l.u(y0Var.f175432d, ".ui.LauncherUI", intent2, null);
        }
        HashMap map2 = new HashMap();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(tp3Var.f410920i) && !com.tencent.mm.sdk.platformtools.x8.K0(tp3Var.f410921m)) {
            map2.put("chat_type", tp3Var.f410920i);
            map2.put("chat_id", tp3Var.f410921m);
        }
        y0Var.j5(y2Var, "openEnterpriseChat:ok", map2);
    }
}
