package com.tencent.mm.plugin.textstatus.ui;

import androidx.recyclerview.widget.GridLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes7.dex */
public final class r6 extends androidx.recyclerview.widget.t0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f164294b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f164295c;

    public r6(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2, kotlin.jvm.internal.h0 h0Var) {
        this.f164294b = textStatusDoWhatActivityV2;
        this.f164295c = h0Var;
    }

    @Override // androidx.recyclerview.widget.t0
    public int c(int i16) {
        androidx.recyclerview.widget.c2 adapter;
        WxRecyclerView wxRecyclerView = this.f164294b.f163598f;
        Integer numValueOf = (wxRecyclerView == null || (adapter = wxRecyclerView.getAdapter()) == null) ? null : Integer.valueOf(adapter.getItemViewType(i16));
        kotlin.jvm.internal.h0 h0Var = this.f164295c;
        return (numValueOf != null && numValueOf.intValue() == -1) ? ((GridLayoutManager) h0Var.f292782d).f7537w : (numValueOf != null && numValueOf.intValue() == 1) ? ((GridLayoutManager) h0Var.f292782d).f7537w : (numValueOf != null && numValueOf.intValue() == 2) ? ((GridLayoutManager) h0Var.f292782d).f7537w : (numValueOf != null && numValueOf.intValue() == 3) ? ((GridLayoutManager) h0Var.f292782d).f7537w : (numValueOf != null && numValueOf.intValue() == 4) ? ((GridLayoutManager) h0Var.f292782d).f7537w : ((GridLayoutManager) h0Var.f292782d).f7537w;
    }
}
