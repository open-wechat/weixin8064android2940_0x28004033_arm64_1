package com.tencent.mm.ui.gridviewheaders;

import android.view.View;
import android.view.ViewConfiguration;

/* loaded from: classes10.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GridHeadersGridView f195601d;

    public l(GridHeadersGridView gridHeadersGridView) {
        this.f195601d = gridHeadersGridView;
    }

    @Override // java.lang.Runnable
    public void run() {
        GridHeadersGridView gridHeadersGridView = this.f195601d;
        if (gridHeadersGridView.f195553J == 0) {
            gridHeadersGridView.f195553J = 1;
            View viewD = gridHeadersGridView.d(gridHeadersGridView.I);
            if (viewD == null || viewD.hasFocusable()) {
                return;
            }
            viewD.setPressed(true);
            gridHeadersGridView.setPressed(true);
            gridHeadersGridView.refreshDrawableState();
            int longPressTimeout = ViewConfiguration.getLongPressTimeout();
            if (!gridHeadersGridView.isLongClickable()) {
                gridHeadersGridView.f195553J = 2;
                return;
            }
            if (gridHeadersGridView.f195554d == null) {
                gridHeadersGridView.f195554d = new k(gridHeadersGridView, null);
            }
            k kVar = gridHeadersGridView.f195554d;
            kVar.f195604d = kVar.f195605e.getWindowAttachCount();
            gridHeadersGridView.f195556f.postDelayed(gridHeadersGridView.f195554d, longPressTimeout);
        }
    }
}
