package com.tencent.mm.ui.bizchat;

import android.content.DialogInterface;
import bu0.x2;
import com.tencent.mm.ui.bizchat.BizChatConversationUI;
import cu0.g0;
import rg0.j1;

/* loaded from: classes7.dex */
public class c implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f186366d;

    public c(BizChatConversationUI.BizChatConversationFmUI bizChatConversationFmUI, g0 g0Var) {
        this.f186366d = g0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        x2.ma().getClass();
        j1.n().f345592b.d(this.f186366d);
    }
}
