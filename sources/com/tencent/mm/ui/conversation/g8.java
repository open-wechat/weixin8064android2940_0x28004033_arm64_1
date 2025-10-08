package com.tencent.mm.ui.conversation;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class g8 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NewBizConversationUI f194816d;

    public g8(NewBizConversationUI newBizConversationUI) {
        this.f194816d = newBizConversationUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f194816d.f194466v = true;
    }
}
