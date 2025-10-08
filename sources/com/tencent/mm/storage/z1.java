package com.tencent.mm.storage;

import android.content.Context;
import android.content.Intent;
import java.util.Map;

/* loaded from: classes7.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f184808d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f184809e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f184810f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(y0 y0Var, Map map, Context context) {
        super(0);
        this.f184808d = y0Var;
        this.f184809e = map;
        this.f184810f = context;
    }

    @Override // di5.a
    public Object invoke() {
        sn0.f0 f0Var = sn0.g0.U0;
        y0 y0Var = this.f184808d;
        i8 i8VarN = f0Var.n(y0Var.field_talker, y0Var.field_msgId);
        if (!(i8VarN != null && i8VarN.getMsgId() == 0)) {
            String str = y0Var.field_talker;
            String str2 = (String) this.f184809e.get(".msg.appmsg.mmreader.notify_msg.publisher_username");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                str = str2;
            }
            Intent intent = new Intent();
            intent.putExtra("Chat_User", str);
            intent.putExtra("finish_direct", true);
            intent.putExtra("from_global_search", true);
            intent.putExtra("msg_local_id", y0Var.field_msgId);
            intent.putExtra("specific_chat_from_scene", 9);
            intent.putExtra("preChatTYPE", 13);
            oq4.l.u(this.f184810f, ".ui.chatting.ChattingUI", intent, null);
        }
        return oh5.f0.f319900a;
    }
}
