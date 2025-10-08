package com.tencent.mm.ui.gridviewheaders;

/* loaded from: classes10.dex */
public class k extends q implements Runnable {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ GridHeadersGridView f195600f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(GridHeadersGridView gridHeadersGridView, i iVar) {
        super(gridHeadersGridView, null);
        this.f195600f = gridHeadersGridView;
    }

    @Override // java.lang.Runnable
    public void run() {
        GridHeadersGridView gridHeadersGridView = this.f195600f;
        if (gridHeadersGridView.d(gridHeadersGridView.I) != null) {
            int i16 = gridHeadersGridView.I;
            if (i16 != -2) {
                gridHeadersGridView.H.a(gridHeadersGridView.getFirstVisiblePosition() + i16);
            }
            GridHeadersGridView gridHeadersGridView2 = this.f195605e;
            if (gridHeadersGridView2.hasWindowFocus()) {
                gridHeadersGridView2.getWindowAttachCount();
                int i17 = this.f195604d;
            }
            gridHeadersGridView.f195553J = 2;
        }
    }
}
