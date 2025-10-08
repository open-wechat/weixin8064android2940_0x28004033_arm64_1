package com.tencent.mm.plugin.finder.feed.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;

/* loaded from: classes2.dex */
public final class p5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLinearLayoutManager f104617d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f104618e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f104619f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(FinderLinearLayoutManager finderLinearLayoutManager, RecyclerView recyclerView, long j16) {
        super(0);
        this.f104617d = finderLinearLayoutManager;
        this.f104618e = recyclerView;
        this.f104619f = j16;
    }

    @Override // di5.a
    public Object invoke() {
        FinderVideoLayout finderVideoLayout;
        c75.c cVar;
        androidx.recyclerview.widget.h3 h3VarO0 = this.f104618e.o0(this.f104617d.w());
        c75.s0 s0Var = h3VarO0 instanceof c75.s0 ? (c75.s0) h3VarO0 : null;
        long itemId = (s0Var == null || (cVar = (c75.c) s0Var.f20435i) == null) ? 0L : cVar.getItemId();
        com.tencent.mm.sdk.platformtools.m2.j("FinderHalfScreenUI", "[checkSeek] video feedId=" + ah0.v.t(itemId) + " seekTime=" + this.f104619f, null);
        ((to2.i2) d05.u.f207372a.e(dz0.w6.class).a(to2.i2.class)).A3(itemId);
        Object obj = s0Var != null ? (c75.c) s0Var.f20435i : null;
        sf2.r1 r1Var = obj instanceof sf2.r1 ? (sf2.r1) obj : null;
        if (r1Var != null) {
            r1Var.f355561f = true;
        }
        if (s0Var != null && (finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k)) != null) {
            FinderVideoLayout.Z(finderVideoLayout, this.f104619f, 3, 0.0f, false, null, 28, null);
        }
        return oh5.f0.f319900a;
    }
}
