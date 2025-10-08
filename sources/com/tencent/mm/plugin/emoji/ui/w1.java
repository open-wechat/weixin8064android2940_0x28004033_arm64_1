package com.tencent.mm.plugin.emoji.ui;

import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorTextDecorationsContainer;

/* loaded from: classes10.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ EmojiEditorActivity f93006d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(EmojiEditorActivity emojiEditorActivity) {
        super(1);
        this.f93006d = emojiEditorActivity;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ut1.t it = (ut1.t) obj;
        kotlin.jvm.internal.o.g(it, "it");
        EmojiEditorActivity emojiEditorActivity = this.f93006d;
        emojiEditorActivity.f92385r.a(it);
        EmojiEditorTextDecorationsContainer emojiEditorTextDecorationsContainer = emojiEditorActivity.f92384q;
        if (emojiEditorTextDecorationsContainer == null) {
            kotlin.jvm.internal.o.o("textDecorationsContainer");
            throw null;
        }
        emojiEditorTextDecorationsContainer.setEnabled(false);
        emojiEditorActivity.W6(rt1.a.f349412h);
        return oh5.f0.f319900a;
    }
}
