package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;
import wq4.f65;
import wq4.w50;

/* loaded from: classes7.dex */
public class s7 implements bu0.d2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175286d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f175287e;

    public s7(y0 y0Var, gj4.y2 y2Var) {
        this.f175287e = y0Var;
        this.f175286d = y2Var;
    }

    @Override // bu0.d2
    public void I1(int i16, com.tencent.mm.modelbase.n1 n1Var) {
        f65 f65Var;
        com.tencent.mm.protobuf.f fVar;
        String str = "enterEnterpriseChat:fail";
        gj4.y2 y2Var = this.f175286d;
        y0 y0Var = this.f175287e;
        if (i16 != 0) {
            y0Var.j5(y2Var, "enterEnterpriseChat:fail", null);
            return;
        }
        cu0.f0 f0Var = (cu0.f0) n1Var;
        com.tencent.mm.modelbase.o oVar = f0Var.f206030e;
        w50 w50Var = (oVar == null || (fVar = oVar.f66621b.f66604a) == null) ? null : (w50) fVar;
        if (i16 < 0) {
            if (w50Var != null && (f65Var = w50Var.f413164d) != null && com.tencent.mm.sdk.platformtools.x8.K0(f65Var.f398834e)) {
                str = "enterEnterpriseChat:fail_" + w50Var.f413164d.f398834e;
            }
            y0Var.j5(y2Var, str, null);
            return;
        }
        String str2 = w50Var.f413165e;
        String str3 = f0Var.f206031f;
        if (str3 == null) {
            y0Var.j5(y2Var, "enterEnterpriseChat:fail", null);
            return;
        }
        cu0.h hVarO0 = bu0.x2.ya().O0(str3);
        if (hVarO0 == null || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            y0Var.j5(y2Var, "enterEnterpriseChat:fail", null);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Chat_User", str2);
        intent.putExtra("key_biz_chat_id", hVarO0.field_bizChatLocalId);
        intent.putExtra("finish_direct", true);
        intent.putExtra("key_need_send_video", false);
        intent.putExtra("key_is_biz_chat", true);
        oq4.l.u(y0Var.f175432d, ".ui.chatting.ChattingUI", intent, null);
        y0Var.j5(y2Var, "enterEnterpriseChat:ok", null);
    }
}
