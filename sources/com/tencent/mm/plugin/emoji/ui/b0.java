package com.tencent.mm.plugin.emoji.ui;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class b0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiCustomUI f92499d;

    public b0(EmojiCustomUI emojiCustomUI) {
        this.f92499d = emojiCustomUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11595, 1, Integer.valueOf(this.f92499d.f92332u));
    }
}
