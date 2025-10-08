package com.tencent.mm.plugin.emoji.ui;

import com.tencent.mm.R;
import com.tencent.mm.storage.r4;

/* loaded from: classes10.dex */
public class w implements a45.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f93002a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f93003b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ EmojiCustomUI f93004c;

    public w(EmojiCustomUI emojiCustomUI, int i16, String str) {
        this.f93004c = emojiCustomUI;
        this.f93002a = i16;
        this.f93003b = str;
    }

    @Override // a45.b
    public void a(a45.c cVar) {
        EmojiCustomUI emojiCustomUI = this.f93004c;
        if (emojiCustomUI.V == null) {
            if (this.f93002a == 0) {
                ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
                emojiCustomUI.V = r4.f().c().d1(this.f93003b, "", 65, 1, cVar.f996e, "");
            } else {
                ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
                emojiCustomUI.V = r4.f().c().d1(this.f93003b, "", 65, 2, cVar.f996e, "");
            }
        }
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).ma().V(emojiCustomUI.getContext(), emojiCustomUI.V, 1, nt0.w1.s());
    }

    @Override // a45.b
    public void b() {
        EmojiCustomUI emojiCustomUI = this.f93004c;
        tw4.e1.D(emojiCustomUI.getContext(), emojiCustomUI.getContext().getString(R.string.bvl), "", emojiCustomUI.getContext().getString(R.string.f48130fz1), false, null);
    }
}
