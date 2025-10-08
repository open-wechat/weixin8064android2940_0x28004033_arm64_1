package com.tencent.mm.ui.bizchat;

import android.content.DialogInterface;
import com.tencent.mm.ui.bizchat.BizChatConversationUI;

/* loaded from: classes7.dex */
public class f implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizChatConversationUI.BizChatConversationFmUI f186370d;

    public f(BizChatConversationUI.BizChatConversationFmUI bizChatConversationFmUI) {
        this.f186370d = bizChatConversationFmUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f186370d.finish();
    }
}
