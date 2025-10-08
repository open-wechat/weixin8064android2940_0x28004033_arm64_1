package qp;

import com.tencent.mm.emoji.debug.EmojiDebugUI;

/* loaded from: classes4.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338629d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(EmojiDebugUI emojiDebugUI) {
        super(0);
        this.f338629d = emojiDebugUI;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_emoji_suggest_remote_enable, false);
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_emoji_suggest_remote_request_interval, 24);
        int iSa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_emoji_suggest_remote_prefetch, 0);
        int iSa3 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_emoji_suggest_personal_words_interval, 0);
        sb6.append("remote: " + zNa + " \n");
        sb6.append("remote interval: " + iSa + " \n");
        sb6.append("remote preload type: " + iSa2 + " \n");
        sb6.append("word update interval: " + iSa3 + " \n");
        sb6.append("remote shuffle: " + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_emoji_suggest_remote_shuffle, false) + ", size:" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_emoji_suggest_remote_shuffle_size, 20) + " \n");
        int iSa4 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_emoji_suggest_show_delay, 250);
        StringBuilder sb7 = new StringBuilder("show delay: ");
        sb7.append(iSa4);
        sb7.append(" \n");
        sb6.append(sb7.toString());
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(this.f338629d);
        r1Var.g(sb6.toString());
        r1Var.a(true);
        r1Var.o();
        return oh5.f0.f319900a;
    }
}
