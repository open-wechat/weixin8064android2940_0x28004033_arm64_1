package com.tencent.mm.plugin.voip.ui;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class h0 extends androidx.recyclerview.widget.z0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RepairerVoipQoSUI f166912c;

    public h0(RepairerVoipQoSUI repairerVoipQoSUI) {
        this.f166912c = repairerVoipQoSUI;
    }

    @Override // androidx.recyclerview.widget.z0
    public int c(RecyclerView recyclerView, h3 viewHolder) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        return androidx.recyclerview.widget.z0.g(3, 0);
    }

    @Override // androidx.recyclerview.widget.z0
    public boolean i(RecyclerView recyclerView, h3 source, h3 target) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(target, "target");
        int adapterPosition = source.getAdapterPosition();
        int adapterPosition2 = target.getAdapterPosition();
        int i16 = RepairerVoipQoSUI.n;
        RepairerVoipQoSUI repairerVoipQoSUI = this.f166912c;
        Collections.swap(repairerVoipQoSUI.L6(), adapterPosition, adapterPosition2);
        ((WxRecyclerAdapter) ((oh5.n) repairerVoipQoSUI.i).getValue()).notifyItemMoved(adapterPosition, adapterPosition2);
        return true;
    }

    @Override // androidx.recyclerview.widget.z0
    public void l(h3 viewHolder, int i16) {
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
    }
}
