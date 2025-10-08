package com.tencent.mm.plugin.mv.ui.view;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes7.dex */
public final class q1 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvCommentView f143106d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f143107e;

    public q1(MusicMvCommentView musicMvCommentView, boolean z16) {
        this.f143106d = musicMvCommentView;
        this.f143107e = z16;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            MusicMvCommentView musicMvCommentView = this.f143106d;
            g4Var.g(1, musicMvCommentView.getContext().getString(R.string.h3z), 0);
            if (this.f143107e) {
                return;
            }
            g4Var.g(2, musicMvCommentView.getContext().getString(R.string.f48412h40), 0);
        }
    }
}
