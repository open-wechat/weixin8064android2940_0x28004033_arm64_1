package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.music.FinderImgFeedMusicTag;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;

/* loaded from: classes2.dex */
public final class jg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLinearLayoutManager f126779d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f126780e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f126781f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jg(FinderLinearLayoutManager finderLinearLayoutManager, RecyclerView recyclerView, long j16) {
        super(0);
        this.f126779d = finderLinearLayoutManager;
        this.f126780e = recyclerView;
        this.f126781f = j16;
    }

    @Override // di5.a
    public Object invoke() {
        uf2.h player;
        c75.c cVar;
        androidx.recyclerview.widget.h3 h3VarO0 = this.f126780e.o0(this.f126779d.w());
        c75.s0 s0Var = h3VarO0 instanceof c75.s0 ? (c75.s0) h3VarO0 : null;
        long itemId = (s0Var == null || (cVar = (c75.c) s0Var.f20435i) == null) ? 0L : cVar.getItemId();
        boolean z16 = s0Var != null && s0Var.getItemViewType() == 4;
        long j16 = this.f126781f;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "[checkSeek] video feedId=" + ah0.v.t(itemId) + " seekTime=" + j16, null);
            ((to2.i2) d05.u.f207372a.e(dz0.w6.class).a(to2.i2.class)).A3(itemId);
            Object obj = s0Var.f20435i;
            sf2.r1 r1Var = obj instanceof sf2.r1 ? (sf2.r1) obj : null;
            if (r1Var != null) {
                r1Var.f355561f = true;
            }
            FinderVideoLayout finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k);
            if (finderVideoLayout != null) {
                FinderVideoLayout.Z(finderVideoLayout, this.f126781f, 3, 0.0f, false, null, 28, null);
            }
        } else {
            if ((s0Var != null && s0Var.getItemViewType() == 2) && j16 > 0) {
                com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "[checkSeek] photo feedId=" + ah0.v.t(itemId) + " seekTime=" + j16, null);
                FinderImgFeedMusicTag finderImgFeedMusicTag = (FinderImgFeedMusicTag) s0Var.n(R.id.agy);
                if (finderImgFeedMusicTag != null && (player = finderImgFeedMusicTag.getPlayer()) != null) {
                    player.seekTo(j16);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
