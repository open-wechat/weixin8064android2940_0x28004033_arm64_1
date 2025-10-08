package com.tencent.mm.ui.gridviewheaders;

import android.database.DataSetObserver;

/* loaded from: classes10.dex */
public class i extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GridHeadersGridView f195596a;

    public i(GridHeadersGridView gridHeadersGridView) {
        this.f195596a = gridHeadersGridView;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        int i16 = GridHeadersGridView.L;
        GridHeadersGridView gridHeadersGridView = this.f195596a;
        gridHeadersGridView.f195564q = 0;
        gridHeadersGridView.D = null;
        gridHeadersGridView.f195562o = Long.MIN_VALUE;
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        int i16 = GridHeadersGridView.L;
        GridHeadersGridView gridHeadersGridView = this.f195596a;
        gridHeadersGridView.f195564q = 0;
        gridHeadersGridView.D = null;
        gridHeadersGridView.f195562o = Long.MIN_VALUE;
    }
}
