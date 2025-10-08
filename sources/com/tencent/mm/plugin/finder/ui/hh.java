package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;

/* loaded from: classes2.dex */
public final class hh implements ITPPlayerListener.IOnSeekCompleteListener {

    /* renamed from: d */
    public final /* synthetic */ FinderShareFeedRelUI f121647d;

    /* renamed from: e */
    public final /* synthetic */ long f121648e;

    /* renamed from: f */
    public final /* synthetic */ boolean f121649f;

    /* renamed from: g */
    public final /* synthetic */ c75.s0 f121650g;

    public hh(FinderShareFeedRelUI finderShareFeedRelUI, long j16, boolean z16, c75.s0 s0Var) {
        this.f121647d = finderShareFeedRelUI;
        this.f121648e = j16;
        this.f121649f = z16;
        this.f121650g = s0Var;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnSeekCompleteListener
    public final void onSeekComplete(ITPPlayer iTPPlayer) {
        xm2.o9 videoView;
        FinderVideoLayout finderVideoLayout;
        String str = this.f121647d.f121137z;
        StringBuilder sb6 = new StringBuilder("checkSeek: onSeekComplete, feedId=");
        sb6.append(ah0.v.t(this.f121648e));
        sb6.append(", afterSeekPlay=");
        boolean z16 = this.f121649f;
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        c75.s0 s0Var = this.f121650g;
        if (!z16 && (finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k)) != null) {
            xm2.h9.c(finderVideoLayout, false, 1, null);
        }
        FinderVideoLayout finderVideoLayout2 = (FinderVideoLayout) s0Var.n(R.id.e_k);
        if (finderVideoLayout2 == null || (videoView = finderVideoLayout2.getVideoView()) == null) {
            return;
        }
        videoView.setMute(false);
    }
}
