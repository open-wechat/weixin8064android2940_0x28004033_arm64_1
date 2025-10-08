package com.tencent.mm.plugin.emoji.ui;

/* loaded from: classes10.dex */
public class m0 extends com.tencent.mm.plugin.emoji.model.f {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ EmojiCustomUI f92646f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(EmojiCustomUI emojiCustomUI, boolean z16) {
        super(z16);
        this.f92646f = emojiCustomUI;
    }

    @Override // dq.t0
    public void h() {
        EmojiCustomUI emojiCustomUI = this.f92646f;
        if (emojiCustomUI.H || this.f215398c == null) {
            return;
        }
        com.tencent.mm.plugin.emoji.model.g gVar = new com.tencent.mm.plugin.emoji.model.g(this.f92156d);
        androidx.recyclerview.widget.c0 c0VarC = c(emojiCustomUI.f92321g.f255292e, gVar.f92159a);
        this.f92157e = gVar;
        d(gVar, c0VarC);
    }
}
