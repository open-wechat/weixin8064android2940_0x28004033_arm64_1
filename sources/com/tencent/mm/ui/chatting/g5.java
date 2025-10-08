package com.tencent.mm.ui.chatting;

import android.content.Context;
import com.tencent.mm.autogen.events.VoipEvent;
import dl.x00;

/* loaded from: classes7.dex */
public abstract class g5 {

    /* renamed from: a */
    public static int f188565a = -1;

    /* renamed from: b */
    public static final f5 f188566b = new f5();

    public static void a(Context context, String str, int i16, int i17) {
        VoipEvent voipEvent = new VoipEvent();
        x00 x00Var = voipEvent.f52286g;
        x00Var.f214525b = 5;
        x00Var.f214528e = str;
        x00Var.f214527d = context;
        x00Var.f214529f = i16;
        voipEvent.e();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11033, 4, 1, 0);
    }

    public static boolean b() {
        if (f188565a == -1) {
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_chatting_hover_enable, 0);
            f188565a = iSa;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAvatarOnHoverHelper", "isEnable:%s", Integer.valueOf(iSa));
        }
        return f188565a == 1;
    }
}
