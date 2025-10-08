package com.tencent.mm.ui.tools;

import com.tencent.mm.plugin.fav.ui.widget.FavVideoView;

/* loaded from: classes3.dex */
public class wa implements i3 {

    /* renamed from: a */
    public final /* synthetic */ xa f197497a;

    public wa(xa xaVar) {
        this.f197497a = xaVar;
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void a() {
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationEnd() {
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationStart() {
        FavVideoView favVideoView = this.f197497a.f197512d.f196978o;
        if (favVideoView != null) {
            favVideoView.f();
        }
    }
}
