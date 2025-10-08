package com.tencent.mm.plugin.emoji.ui;

/* loaded from: classes10.dex */
public class l0 extends com.tencent.mm.plugin.emoji.model.d {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EmojiCustomUI f92641e;

    public l0(EmojiCustomUI emojiCustomUI) {
        this.f92641e = emojiCustomUI;
    }

    @Override // dq.t0
    public void h() {
        EmojiCustomUI emojiCustomUI = this.f92641e;
        if (emojiCustomUI.H || this.f215398c == null) {
            return;
        }
        com.tencent.mm.plugin.emoji.model.e eVar = new com.tencent.mm.plugin.emoji.model.e();
        androidx.recyclerview.widget.c0 c0VarC = c(emojiCustomUI.f92321g.f255292e, eVar.f92154a);
        this.f92151d = eVar;
        d(eVar, c0VarC);
    }
}
