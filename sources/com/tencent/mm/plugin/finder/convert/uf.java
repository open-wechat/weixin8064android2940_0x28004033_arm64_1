package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;

/* loaded from: classes2.dex */
public final class uf extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99011d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf(c75.s0 s0Var) {
        super(0);
        this.f99011d = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) this.f99011d.n(R.id.e_k);
        xm2.o9 videoView = finderVideoLayout.getVideoView();
        if (videoView != null) {
            finderVideoLayout.a0(false);
            videoView.setVideoViewFocused(true);
            if (videoView instanceof FinderThumbPlayerProxy) {
                ((FinderThumbPlayerProxy) videoView).U(-1);
            } else {
                videoView.play();
            }
        }
        return oh5.f0.f319900a;
    }
}
