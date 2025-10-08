package com.tencent.mm.plugin.emoji.ui.v2;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class i implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreV2BaseFragment f92852d;

    public i(EmojiStoreV2BaseFragment emojiStoreV2BaseFragment) {
        this.f92852d = emojiStoreV2BaseFragment;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f92852d.getClass();
    }
}
