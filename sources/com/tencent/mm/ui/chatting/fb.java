package com.tencent.mm.ui.chatting;

import com.tencent.mm.autogen.events.ResendVoiceMsgEvent;
import com.tencent.mm.autogen.events.ResendVoiceRemindMsgEvent;
import com.tencent.mm.autogen.events.SendImageMsgEvent;
import com.tencent.mm.autogen.events.SendMsgFailEvent;
import com.tencent.mm.autogen.events.UploadEmojiMsgEvent;

/* loaded from: classes7.dex */
public abstract class fb {
    public static void a(com.tencent.mm.storage.i8 i8Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ResendMsgLogic", "resendAppMsgEmoji, msgId:%d", Long.valueOf(i8Var.getMsgId()));
        long jO = nt0.g9.o(i8Var.V0());
        if (jO == i8Var.getCreateTime()) {
            jO++;
        }
        i8Var.h1(jO);
        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).vb(i8Var.getMsgId(), i8Var, true);
        com.tencent.mm.pluginsdk.model.app.d dVarR0 = com.tencent.mm.pluginsdk.model.app.l5.aa().R0(i8Var.getMsgId(), i8Var.V0());
        if (dVarR0 == null || dVarR0.field_msgInfoId != i8Var.getMsgId()) {
            com.tencent.mm.pluginsdk.model.app.l5.ma().b(i8Var.V0(), i8Var.getMsgId());
            return;
        }
        StringBuilder sb6 = new StringBuilder("getFileSendStatus: isSend = ");
        sb6.append(true);
        sb6.append(", stack = ");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        sb6.append(new com.tencent.mm.sdk.platformtools.c4());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilePreviewUtil", sb6.toString(), null);
        dVarR0.field_status = 101;
        dVarR0.field_offset = 0L;
        dVarR0.field_lastModifyTime = System.currentTimeMillis() / 1000;
        com.tencent.mm.pluginsdk.model.app.l5.aa().update(dVarR0, new String[0]);
        com.tencent.mm.pluginsdk.model.app.l5.ma().d();
    }

    public static void b(com.tencent.mm.storage.i8 i8Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ResendMsgLogic", "resendCardMsg, msgId:%d", Long.valueOf(i8Var.getMsgId()));
        f(i8Var);
    }

    public static void c(com.tencent.mm.storage.i8 i8Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ResendMsgLogic", "resendEmoji, msgId:%d", Long.valueOf(i8Var.getMsgId()));
        UploadEmojiMsgEvent uploadEmojiMsgEvent = new UploadEmojiMsgEvent();
        uploadEmojiMsgEvent.f52271g.f213113a = i8Var;
        uploadEmojiMsgEvent.e();
    }

    public static void d(com.tencent.mm.storage.i8 i8Var) {
        SendImageMsgEvent sendImageMsgEvent = new SendImageMsgEvent();
        long jO = nt0.g9.o(i8Var.V0());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ResendMsgLogic", "resendMsgImage, msgId:%d, time[%d - > %d]", Long.valueOf(i8Var.getMsgId()), Long.valueOf(i8Var.getCreateTime()), Long.valueOf(jO));
        if (jO == i8Var.getCreateTime()) {
            jO++;
        }
        i8Var.h1(jO);
        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).vb(i8Var.getMsgId(), i8Var, true);
        sendImageMsgEvent.f52093g.f213541a = i8Var;
        sendImageMsgEvent.e();
    }

    public static void e(com.tencent.mm.storage.i8 i8Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ResendMsgLogic", "resendVoiceMsg, msgId:%d", Long.valueOf(i8Var.getMsgId()));
        if (com.tencent.mm.storage.d3.y4(i8Var.V0())) {
            ResendVoiceRemindMsgEvent resendVoiceRemindMsgEvent = new ResendVoiceRemindMsgEvent();
            resendVoiceRemindMsgEvent.f52055g.f214674a = i8Var;
            resendVoiceRemindMsgEvent.e();
        } else {
            ResendVoiceMsgEvent resendVoiceMsgEvent = new ResendVoiceMsgEvent();
            resendVoiceMsgEvent.f52054g.f214600a = i8Var;
            resendVoiceMsgEvent.e();
        }
    }

    public static void f(com.tencent.mm.storage.i8 i8Var) {
        long msgId = i8Var.getMsgId();
        if (msgId == -1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ResendMsgLogic", "sendMsgInternal failed msgId " + msgId, null);
            return;
        }
        if (i8Var.V0().equals("medianote") && (nt0.w1.q() & 16384) == 0) {
            return;
        }
        if (dv0.v1.a(i8Var.V0())) {
            dv0.r1 r1Var = dv0.r1.f216407d;
            dv0.t1 t1Var = new dv0.t1();
            t1Var.f216441l = r1Var;
            t1Var.f216436g = msgId;
            t1Var.e(i8Var.j());
            t1Var.h(i8Var.V0());
            t1Var.g(i8Var.V0());
            t1Var.b();
            return;
        }
        dv0.r1 r1Var2 = dv0.r1.f216407d;
        dv0.t1 t1Var2 = new dv0.t1();
        t1Var2.f216441l = r1Var2;
        t1Var2.f216436g = msgId;
        t1Var2.e(i8Var.j());
        t1Var2.h(i8Var.V0());
        t1Var2.g(i8Var.V0());
        t1Var2.f216435f = 0;
        t1Var2.f216438i = 2;
        if (t1Var2.a().a()) {
            long jO = nt0.g9.o(i8Var.V0());
            if (jO == i8Var.getCreateTime()) {
                jO++;
            }
            i8Var.h1(jO);
            ((com.tencent.mm.storage.k8) nt0.n8.b().v()).vb(i8Var.getMsgId(), i8Var, true);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ResendMsgLogic", "sendMsgInternal, doScene return false, directly mark msg to failed", null);
        i8Var.C1(5);
        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).vb(i8Var.getMsgId(), i8Var, true);
        SendMsgFailEvent sendMsgFailEvent = new SendMsgFailEvent();
        sendMsgFailEvent.f52095g.f213711a = i8Var;
        sendMsgFailEvent.e();
    }
}
