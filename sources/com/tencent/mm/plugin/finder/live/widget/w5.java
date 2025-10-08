package com.tencent.mm.plugin.finder.live.widget;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class w5 extends androidx.recyclerview.widget.z0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y5 f113508c;

    public w5(y5 y5Var) {
        this.f113508c = y5Var;
    }

    @Override // androidx.recyclerview.widget.z0
    public void a(RecyclerView recyclerView, androidx.recyclerview.widget.h3 viewHolder) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        super.a(recyclerView, viewHolder);
        md2.k4.f304092a.M2("FinderLiveAnchorMusicEditWidget", "clearView pos:" + viewHolder.getAdapterPosition());
    }

    @Override // androidx.recyclerview.widget.z0
    public int c(RecyclerView p06, androidx.recyclerview.widget.h3 p16) {
        kotlin.jvm.internal.o.g(p06, "p0");
        kotlin.jvm.internal.o.g(p16, "p1");
        return androidx.recyclerview.widget.z0.g(3, 0);
    }

    @Override // androidx.recyclerview.widget.z0
    public boolean i(RecyclerView recyclerView, androidx.recyclerview.widget.h3 source, androidx.recyclerview.widget.h3 target) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(target, "target");
        int adapterPosition = source.getAdapterPosition();
        int adapterPosition2 = target.getAdapterPosition();
        md2.k4.f304092a.M2("FinderLiveAnchorMusicEditWidget", "onMove from:" + adapterPosition + " - to:" + adapterPosition2);
        y5 y5Var = this.f113508c;
        od2.r rVar = y5Var.R;
        rVar.getClass();
        if (adapterPosition2 != 0 && adapterPosition != 0) {
            try {
                Collections.swap(rVar.f318505g, adapterPosition, adapterPosition2);
                Collections.swap(rVar.f318504f, adapterPosition - 1, adapterPosition2 - 1);
            } catch (Exception e16) {
                j42.c.a(e16, rVar.f318502d + ",moveMusicItem:");
            }
        }
        y5Var.R.notifyItemMoved(adapterPosition, adapterPosition2);
        return true;
    }

    @Override // androidx.recyclerview.widget.z0
    public void l(androidx.recyclerview.widget.h3 p06, int i16) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }
}
