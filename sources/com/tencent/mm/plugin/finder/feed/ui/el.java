package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes2.dex */
public final class el implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ FinderTopicFeedUI f104237d;

    public el(FinderTopicFeedUI finderTopicFeedUI) {
        this.f104237d = finderTopicFeedUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        boolean z16;
        if (g4Var.z()) {
            FinderTopicFeedUI finderTopicFeedUI = this.f104237d;
            String string = finderTopicFeedUI.getContext().getString(R.string.yh);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = finderTopicFeedUI.getContext().getString(R.string.f54);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            if (FinderTopicFeedUI.U6(finderTopicFeedUI)) {
                string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f3u);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f3v);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                z16 = true;
            } else {
                z16 = false;
            }
            boolean z17 = z16;
            g4Var.j(10002, string, R.raw.finder_icons_filled_share, finderTopicFeedUI.getContext().getResources().getColor(R.color.m), z17);
            g4Var.j(CodecError.CONFIG_SURFACE_NULL, string2, R.raw.bottomsheet_icon_moment, 0, z17);
        }
    }
}
