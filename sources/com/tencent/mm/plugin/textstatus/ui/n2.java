package com.tencent.mm.plugin.textstatus.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.text.ParseException;

/* loaded from: classes10.dex */
public final class n2 extends s65.o3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StatusAlbumUI f164188a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerAdapter f164189b;

    public n2(StatusAlbumUI statusAlbumUI, WxRecyclerAdapter wxRecyclerAdapter) {
        this.f164188a = statusAlbumUI;
        this.f164189b = wxRecyclerAdapter;
    }

    @Override // s65.o3
    public void b(int i16) {
        ah0.v.V(new l2(this.f164188a));
    }

    @Override // s65.o3
    public void c(s65.q3 reason) throws ParseException {
        kotlin.jvm.internal.o.g(reason, "reason");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.StatusAlbumUI", "onLoadMoreEnd", null);
        StatusAlbumUI statusAlbumUI = this.f164188a;
        p64.d dVar = statusAlbumUI.f163528g;
        if (dVar == null) {
            kotlin.jvm.internal.o.o("dataLoader");
            throw null;
        }
        if (!dVar.f325318g) {
            RefreshLoadMoreLayout refreshLoadMoreLayout = statusAlbumUI.f163525d;
            if (refreshLoadMoreLayout == null) {
                kotlin.jvm.internal.o.o("mRefreshLayout");
                throw null;
            }
            RefreshLoadMoreLayout.I(refreshLoadMoreLayout, null, 1, null);
            if (this.f164189b.W() == 0) {
                WxRecyclerView wxRecyclerView = statusAlbumUI.f163526e;
                if (wxRecyclerView == null) {
                    kotlin.jvm.internal.o.o("rvSelfHistory");
                    throw null;
                }
                LayoutInflater layoutInflaterB = com.tencent.mm.ui.ad.b(wxRecyclerView.getContext());
                WxRecyclerView wxRecyclerView2 = statusAlbumUI.f163526e;
                if (wxRecyclerView2 == null) {
                    kotlin.jvm.internal.o.o("rvSelfHistory");
                    throw null;
                }
                View viewInflate = layoutInflaterB.inflate(R.layout.d0d, (ViewGroup) wxRecyclerView2, false);
                WxRecyclerAdapter wxRecyclerAdapter = this.f164189b;
                kotlin.jvm.internal.o.d(viewInflate);
                c75.n0.L(wxRecyclerAdapter, viewInflate, Integer.MAX_VALUE, false, 4, null);
                viewInflate.findViewById(R.id.hy8).setOnClickListener(new m2(statusAlbumUI));
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.StatusAlbumUI", "hasMoreData true", null);
        }
        statusAlbumUI.O();
        WxRecyclerView wxRecyclerView3 = statusAlbumUI.f163526e;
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
