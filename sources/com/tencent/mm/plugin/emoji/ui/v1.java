package com.tencent.mm.plugin.emoji.ui;

/* loaded from: classes10.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ EmojiEditorActivity f92714d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(EmojiEditorActivity emojiEditorActivity) {
        super(0);
        this.f92714d = emojiEditorActivity;
    }

    @Override // di5.a
    public Object invoke() {
        EmojiEditorActivity emojiEditorActivity = this.f92714d;
        return emojiEditorActivity.f92378h != rt1.a.f349411g ? emojiEditorActivity.O6().getVisibleBounds() : emojiEditorActivity.O6().getInvisibleBounds();
    }
}
