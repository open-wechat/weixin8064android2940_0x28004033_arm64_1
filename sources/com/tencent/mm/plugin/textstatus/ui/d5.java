package com.tencent.mm.plugin.textstatus.ui;

import androidx.recyclerview.widget.GridLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes7.dex */
public final class d5 extends androidx.recyclerview.widget.t0 {

    /* renamed from: b */
    public final /* synthetic */ TextStatusDoWhatActivity f163874b;

    /* renamed from: c */
    public final /* synthetic */ kotlin.jvm.internal.h0 f163875c;

    public d5(TextStatusDoWhatActivity textStatusDoWhatActivity, kotlin.jvm.internal.h0 h0Var) {
        this.f163874b = textStatusDoWhatActivity;
        this.f163875c = h0Var;
    }

    @Override // androidx.recyclerview.widget.t0
    public int c(int i16) {
        androidx.recyclerview.widget.c2 adapter;
        WxRecyclerView wxRecyclerView = this.f163874b.f163574e;
        Integer numValueOf = (wxRecyclerView == null || (adapter = wxRecyclerView.getAdapter()) == null) ? null : Integer.valueOf(adapter.getItemViewType(i16));
        kotlin.jvm.internal.h0 h0Var = this.f163875c;
        if (numValueOf != null && numValueOf.intValue() == -1) {
            return ((GridLayoutManager) h0Var.f292782d).f7537w;
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            return ((GridLayoutManager) h0Var.f292782d).f7537w;
        }
        return 1;
    }
}
