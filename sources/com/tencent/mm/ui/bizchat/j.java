package com.tencent.mm.ui.bizchat;

import android.os.MessageQueue;
import bu0.x;
import bu0.x2;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.ui.bizchat.BizChatConversationUI;

/* loaded from: classes7.dex */
public class j implements MessageQueue.IdleHandler {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizChatConversationUI.BizChatConversationFmUI f186374d;

    public j(BizChatConversationUI.BizChatConversationFmUI bizChatConversationFmUI) {
        this.f186374d = bizChatConversationFmUI;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        x xVarKa = x2.Ka();
        BizChatConversationUI.BizChatConversationFmUI bizChatConversationFmUI = this.f186374d;
        bizChatConversationFmUI.f186313n = xVarKa.g1(bizChatConversationFmUI.f186312m).G0();
        int intExtra = bizChatConversationFmUI.thisActivity().getIntent().getIntExtra("biz_chat_from_scene", 7);
        xw4.m mVar = bizChatConversationFmUI.f186310h;
        int count = mVar != null ? mVar.getCount() : -1;
        bu0.m mVarX0 = x2.Ia().x0(bizChatConversationFmUI.f186313n);
        int i16 = mVarX0 != null ? mVarX0.field_qyUin : 0;
        int i17 = mVarX0 != null ? mVarX0.field_userUin : 0;
        bu0.m mVarX02 = x2.Ia().x0(bizChatConversationFmUI.f186312m);
        g0.INSTANCE.c(12648, bizChatConversationFmUI.f186313n, bizChatConversationFmUI.f186312m, Integer.valueOf(intExtra), Integer.valueOf(count), Integer.valueOf(i16), Integer.valueOf(mVarX02 == null ? 0 : mVarX02.field_qyUin), Integer.valueOf(i17), Long.valueOf(mVarX0 != null ? mVarX0.field_wwCorpId : 0L), Long.valueOf(mVarX0 != null ? mVarX0.field_wwUserVid : 0L));
        return false;
    }
}
