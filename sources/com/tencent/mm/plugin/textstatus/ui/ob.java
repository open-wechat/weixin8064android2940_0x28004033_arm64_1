package com.tencent.mm.plugin.textstatus.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes10.dex */
public final class ob extends s65.o3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextStatusHistoryUI f164220a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerAdapter f164221b;

    public ob(TextStatusHistoryUI textStatusHistoryUI, WxRecyclerAdapter wxRecyclerAdapter) {
        this.f164220a = textStatusHistoryUI;
        this.f164221b = wxRecyclerAdapter;
    }

    @Override // s65.o3
    public void b(int i16) {
        ah0.v.V(new mb(this.f164220a));
    }

    @Override // s65.o3
    public void c(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusHistoryUI", "onLoadMoreEnd", null);
        TextStatusHistoryUI textStatusHistoryUI = this.f164220a;
        p64.d dVar = textStatusHistoryUI.f163699g;
        if (dVar == null) {
            kotlin.jvm.internal.o.o("dataLoader");
            throw null;
        }
        if (!dVar.f325318g) {
            RefreshLoadMoreLayout refreshLoadMoreLayout = textStatusHistoryUI.f163696d;
            if (refreshLoadMoreLayout == null) {
                kotlin.jvm.internal.o.o("mRefreshLayout");
                throw null;
            }
            RefreshLoadMoreLayout.I(refreshLoadMoreLayout, null, 1, null);
            if (this.f164221b.W() == 0) {
                WxRecyclerView wxRecyclerView = textStatusHistoryUI.f163697e;
                if (wxRecyclerView == null) {
                    kotlin.jvm.internal.o.o("rvSelfHistory");
                    throw null;
                }
                LayoutInflater layoutInflaterB = com.tencent.mm.ui.ad.b(wxRecyclerView.getContext());
                WxRecyclerView wxRecyclerView2 = textStatusHistoryUI.f163697e;
                if (wxRecyclerView2 == null) {
                    kotlin.jvm.internal.o.o("rvSelfHistory");
                    throw null;
                }
                View viewInflate = layoutInflaterB.inflate(R.layout.d0e, (ViewGroup) wxRecyclerView2, false);
                WxRecyclerAdapter wxRecyclerAdapter = this.f164221b;
                kotlin.jvm.internal.o.d(viewInflate);
                c75.n0.L(wxRecyclerAdapter, viewInflate, Integer.MAX_VALUE, false, 4, null);
                viewInflate.findViewById(R.id.hy8).setOnClickListener(new nb(textStatusHistoryUI));
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusHistoryUI", "hasMoreData true", null);
        }
        WxRecyclerView wxRecyclerView3 = textStatusHistoryUI.f163697e;
        if (wxRecyclerView3 == null) {
            kotlin.jvm.internal.o.o("rvSelfHistory");
            throw null;
        }
        androidx.recyclerview.widget.c2 adapter = wxRecyclerView3.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }
}
