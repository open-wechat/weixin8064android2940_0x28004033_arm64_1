package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes2.dex */
public final class gl implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ FinderTopicFeedUI f104339d;

    public gl(FinderTopicFeedUI finderTopicFeedUI) {
        this.f104339d = finderTopicFeedUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            g4Var.g(CodecError.CONFIG_SURFACE_NOT_VALID, this.f104339d.getContext().getString(R.string.gys), R.raw.icons_outlined_report_problem);
        }
    }
}
