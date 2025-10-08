package com.tencent.mm.feature.emoji;

import android.content.Context;
import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes10.dex */
public final class a3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.c4 f62223d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f62224e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f62225f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ EmojiInfo f62226g;

    public a3(com.tencent.mm.ui.widget.dialog.c4 c4Var, boolean z16, Context context, EmojiInfo emojiInfo) {
        this.f62223d = c4Var;
        this.f62224e = z16;
        this.f62225f = context;
        this.f62226g = emojiInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f62223d.dismiss();
        if (this.f62224e) {
            su1.i.c(this.f62225f, 6, this.f62226g.getMd5(), "");
        }
    }
}
