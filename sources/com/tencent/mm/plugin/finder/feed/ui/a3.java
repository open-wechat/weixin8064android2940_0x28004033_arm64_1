package com.tencent.mm.plugin.finder.feed.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;

/* loaded from: classes2.dex */
public final class a3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLinearLayoutManager f103918d;

    /* renamed from: e */
    public final /* synthetic */ RecyclerView f103919e;

    /* renamed from: f */
    public final /* synthetic */ FinderFloatBallDetailUI f103920f;

    /* renamed from: g */
    public final /* synthetic */ long f103921g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(FinderLinearLayoutManager finderLinearLayoutManager, RecyclerView recyclerView, FinderFloatBallDetailUI finderFloatBallDetailUI, long j16) {
        super(0);
        this.f103918d = finderLinearLayoutManager;
        this.f103919e = recyclerView;
        this.f103920f = finderFloatBallDetailUI;
        this.f103921g = j16;
    }

    @Override // di5.a
    public Object invoke() {
        FinderVideoLayout finderVideoLayout;
        c75.c cVar;
        androidx.recyclerview.widget.h3 h3VarO0 = this.f103919e.o0(this.f103918d.w());
        c75.s0 s0Var = h3VarO0 instanceof c75.s0 ? (c75.s0) h3VarO0 : null;
        float floatExtra = this.f103920f.getIntent().getFloatExtra("KEY_VIDEO_PLAY_SPEED_RATIO", 1.0f);
        ((to2.i2) d05.u.f207372a.e(dz0.w6.class).a(to2.i2.class)).A3((s0Var == null || (cVar = (c75.c) s0Var.f20435i) == null) ? 0L : cVar.getItemId());
        Object obj = s0Var != null ? (c75.c) s0Var.f20435i : null;
        sf2.r1 r1Var = obj instanceof sf2.r1 ? (sf2.r1) obj : null;
        if (r1Var != null) {
            r1Var.f355561f = true;
        }
        if (s0Var != null && (finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k)) != null) {
            FinderVideoLayout.Z(finderVideoLayout, this.f103921g, 0, floatExtra, false, null, 26, null);
        }
        return oh5.f0.f319900a;
    }
}
