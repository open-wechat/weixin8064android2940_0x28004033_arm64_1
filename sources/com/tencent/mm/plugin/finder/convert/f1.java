package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderEmojiView;

/* loaded from: classes2.dex */
public final class f1 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderEmojiView f97737d;

    public f1(FinderEmojiView finderEmojiView, int i16, int i17) {
        this.f97737d = finderEmojiView;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (this.f97737d.getStatus() == 1) {
            g4Var.a(0, R.string.ndn);
        }
        g4Var.a(1, R.string.f46365tr);
    }
}
