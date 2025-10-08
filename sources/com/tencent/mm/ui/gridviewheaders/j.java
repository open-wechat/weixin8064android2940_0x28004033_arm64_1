package com.tencent.mm.ui.gridviewheaders;

import android.view.View;

/* loaded from: classes10.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f195597d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f195598e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ GridHeadersGridView f195599f;

    public j(GridHeadersGridView gridHeadersGridView, View view, o oVar) {
        this.f195599f = gridHeadersGridView;
        this.f195597d = view;
        this.f195598e = oVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        GridHeadersGridView gridHeadersGridView = this.f195599f;
        gridHeadersGridView.f195553J = -1;
        this.f195597d.setPressed(false);
        gridHeadersGridView.setPressed(false);
        gridHeadersGridView.getClass();
        this.f195598e.run();
    }
}
