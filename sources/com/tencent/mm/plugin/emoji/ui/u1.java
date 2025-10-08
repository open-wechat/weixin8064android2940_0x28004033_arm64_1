package com.tencent.mm.plugin.emoji.ui;

import android.graphics.Rect;

/* loaded from: classes10.dex */
public final class u1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ EmojiEditorActivity f92708d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(EmojiEditorActivity emojiEditorActivity) {
        super(1);
        this.f92708d = emojiEditorActivity;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Rect it = (Rect) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f92708d.O6().setFitBounds(it);
        return oh5.f0.f319900a;
    }
}
