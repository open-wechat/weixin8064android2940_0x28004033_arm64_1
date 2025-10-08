package qp;

import com.tencent.mm.emoji.debug.EmojiDebugUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338664d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(EmojiDebugUI emojiDebugUI) {
        super(0);
        this.f338664d = emojiDebugUI;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.smiley.g.b().getClass();
        boolean z16 = com.tencent.mm.smiley.p0.f182848d;
        com.tencent.mm.smiley.p0 p0Var = com.tencent.mm.smiley.k0.f182819a;
        com.tencent.mm.smiley.f0 f0Var = p0Var.f182853a;
        com.tencent.mm.smiley.g.b().getClass();
        com.tencent.mm.smiley.j0 j0Var = p0Var.f182854b;
        int i16 = j0Var != null ? j0Var.f182809d : 0;
        EmojiDebugUI emojiDebugUI = this.f338664d;
        m2.j(emojiDebugUI.e, "emojiRes: item size " + f0Var.f182764d.size() + ", headerOffset = " + i16, null);
        ah0.v.J(null, new p0(f0Var, emojiDebugUI));
        return oh5.f0.f319900a;
    }
}
