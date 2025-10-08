package com.tencent.mm.plugin.emoji.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class u2 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiSortFragment f92709d;

    public u2(EmojiSortFragment emojiSortFragment) {
        this.f92709d = emojiSortFragment;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        EmojiSortFragment emojiSortFragment = this.f92709d;
        if (emojiSortFragment.f92434g != null) {
            rg0.j1.n().f345592b.d(emojiSortFragment.f92434g);
        }
    }
}
