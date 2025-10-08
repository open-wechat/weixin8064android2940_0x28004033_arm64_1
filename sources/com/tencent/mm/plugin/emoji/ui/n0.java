package com.tencent.mm.plugin.emoji.ui;

/* loaded from: classes10.dex */
public class n0 extends gq.x {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EmojiCustomUI f92650b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(EmojiCustomUI emojiCustomUI, gq.y yVar) {
        super(yVar);
        this.f92650b = emojiCustomUI;
    }

    @Override // gq.x, dq.l0
    public void a(int i16, int i17) {
        super.a(i16, i17);
        if (i16 == 1) {
            EmojiCustomUI.K6(this.f92650b);
        }
    }

    @Override // dq.d0
    public void b(dq.k0 data) {
        EmojiCustomUI emojiCustomUI = this.f92650b;
        if (emojiCustomUI.H) {
            return;
        }
        kotlin.jvm.internal.o.g(data, "data");
        this.f255286a.A(data.b());
        EmojiCustomUI.K6(emojiCustomUI);
        emojiCustomUI.U6();
    }
}
