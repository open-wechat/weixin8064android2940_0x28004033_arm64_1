package com.tencent.mm.plugin.finder.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.music.FinderImgFeedMusicTag;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;

/* loaded from: classes2.dex */
public final class ih extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLinearLayoutManager f121697d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f121698e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f121699f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f121700g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f121701h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f121702i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ih(FinderLinearLayoutManager finderLinearLayoutManager, RecyclerView recyclerView, FinderShareFeedRelUI finderShareFeedRelUI, long j16, float f16, boolean z16) {
        super(0);
        this.f121697d = finderLinearLayoutManager;
        this.f121698e = recyclerView;
        this.f121699f = finderShareFeedRelUI;
        this.f121700g = j16;
        this.f121701h = f16;
        this.f121702i = z16;
    }

    @Override // di5.a
    public Object invoke() {
        uf2.h player;
        c75.c cVar;
        androidx.recyclerview.widget.h3 h3VarO0 = this.f121698e.o0(this.f121697d.w());
        c75.s0 s0Var = h3VarO0 instanceof c75.s0 ? (c75.s0) h3VarO0 : null;
        long itemId = (s0Var == null || (cVar = (c75.c) s0Var.f20435i) == null) ? 0L : cVar.getItemId();
        boolean z16 = s0Var != null && s0Var.getItemViewType() == 4;
        FinderShareFeedRelUI finderShareFeedRelUI = this.f121699f;
        long j16 = this.f121700g;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(finderShareFeedRelUI.f121137z, "checkSeek: video feedId=" + ah0.v.t(itemId) + " seekTime=" + j16 + " playSpeedRatio:" + this.f121701h + " afterSeekPlay:" + this.f121702i, null);
            ((to2.i2) d05.u.f207372a.e(dz0.w6.class).a(to2.i2.class)).A3(itemId);
            Object obj = s0Var.f20435i;
            sf2.r1 r1Var = obj instanceof sf2.r1 ? (sf2.r1) obj : null;
            if (r1Var != null) {
                r1Var.f355561f = true;
            }
            FinderVideoLayout finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k);
            pp2.k4 videoView = finderVideoLayout != null ? finderVideoLayout.getVideoView() : null;
            FinderThumbPlayerProxy finderThumbPlayerProxy = videoView instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView : null;
            if (finderThumbPlayerProxy != null) {
                finderThumbPlayerProxy.setMute(true);
            }
            FinderVideoLayout finderVideoLayout2 = (FinderVideoLayout) s0Var.n(R.id.e_k);
            if (finderVideoLayout2 != null) {
                long j17 = this.f121700g;
                float f16 = this.f121701h;
                boolean z17 = this.f121702i;
                ah0.v.V(new xm2.i8(finderVideoLayout2, j17, z17, 3, f16, new hh(this.f121699f, itemId, z17, s0Var)));
            }
        } else {
            if ((s0Var != null && s0Var.getItemViewType() == 2) && j16 > 0) {
                com.tencent.mm.sdk.platformtools.m2.j(finderShareFeedRelUI.f121137z, "[checkSeek] photo feedId=" + ah0.v.t(itemId) + " seekTime=" + j16, null);
                FinderImgFeedMusicTag finderImgFeedMusicTag = (FinderImgFeedMusicTag) s0Var.n(R.id.agy);
                if (finderImgFeedMusicTag != null && (player = finderImgFeedMusicTag.getPlayer()) != null) {
                    player.seekTo(j16);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
