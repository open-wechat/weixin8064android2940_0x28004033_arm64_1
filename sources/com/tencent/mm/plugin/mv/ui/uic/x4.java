package com.tencent.mm.plugin.mv.ui.uic;

import android.view.ViewGroup;
import com.tencent.mm.plugin.mv.ui.view.FrameListView2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class x4 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final ArrayList f142711d = new ArrayList();

    /* renamed from: e */
    public cc4.s0 f142712e;

    /* renamed from: f */
    public final /* synthetic */ z5 f142713f;

    public x4(z5 z5Var) {
        this.f142713f = z5Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f142711d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        y64.b player;
        y4 viewHolder = (y4) h3Var;
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        cc4.s0 s0Var = this.f142712e;
        FrameListView2 frameListView2 = viewHolder.f142740d;
        if (s0Var != null) {
            frameListView2.setThumbFetcherFactory(s0Var);
            y64.d dVar = this.f142713f.f142764r;
            frameListView2.setThumbFetcherExtraData((dVar == null || (player = dVar.getPlayer()) == null) ? null : ((y64.v) player).f432463f);
        }
        Object obj = this.f142711d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        frameListView2.setTrackInfo((cc4.a) obj);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        return new y4(parent);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewDetachedFromWindow(androidx.recyclerview.widget.h3 h3Var) {
        y4 holder = (y4) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvMakerItemEditUIC", "release frameListView", null);
        FrameListView2 frameListView2 = holder.f142740d;
        l65.k kVar = frameListView2.f142795t;
        if (kVar != null) {
            kVar.destroy();
        }
        frameListView2.f142795t = null;
        frameListView2.f142784f = null;
        com.tencent.mm.sdk.platformtools.m2.j(frameListView2.f142782d, "clearThumb", null);
        frameListView2.f142785g.clear();
        frameListView2.f142786h = null;
        frameListView2.postInvalidate();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewRecycled(androidx.recyclerview.widget.h3 h3Var) {
        y4 holder = (y4) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewRecycled(holder);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvMakerItemEditUIC", "release frameListView", null);
        FrameListView2 frameListView2 = holder.f142740d;
        l65.k kVar = frameListView2.f142795t;
        if (kVar != null) {
            kVar.destroy();
        }
        frameListView2.f142795t = null;
        frameListView2.f142784f = null;
        com.tencent.mm.sdk.platformtools.m2.j(frameListView2.f142782d, "clearThumb", null);
        frameListView2.f142785g.clear();
        frameListView2.f142786h = null;
        frameListView2.postInvalidate();
    }
}
