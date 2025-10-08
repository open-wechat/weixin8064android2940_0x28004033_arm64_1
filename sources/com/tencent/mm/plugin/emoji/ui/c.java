package com.tencent.mm.plugin.emoji.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class c implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseEmojiStoreUI f92513d;

    public c(BaseEmojiStoreUI baseEmojiStoreUI) {
        this.f92513d = baseEmojiStoreUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        BaseEmojiStoreUI baseEmojiStoreUI = this.f92513d;
        baseEmojiStoreUI.getClass();
        rg0.j1.n().f345592b.d(baseEmojiStoreUI.f92288x);
        rg0.j1.n().f345592b.c(413);
    }
}
