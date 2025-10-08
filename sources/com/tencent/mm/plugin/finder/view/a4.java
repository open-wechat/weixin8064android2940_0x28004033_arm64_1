package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class a4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderColumnFrameLayout f123782d;

    public a4(FinderColumnFrameLayout finderColumnFrameLayout) {
        this.f123782d = finderColumnFrameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderColumnFrameLayout finderColumnFrameLayout = this.f123782d;
        RecyclerView.LayoutManager layoutManager = finderColumnFrameLayout.getRecyclerView().getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        if (((LinearLayoutManager) layoutManager).t() == finderColumnFrameLayout.getLastSnappedPosition()) {
            to2.s sVar = finderColumnFrameLayout.f123130m;
            if (sVar != null && sVar.f366365n) {
                return;
            }
            if (sVar != null && sVar.f366364m) {
                finderColumnFrameLayout.getLoadingView().setVisibility(8);
                Context context = finderColumnFrameLayout.getContext();
                int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
                b4Var.d(R.string.nee);
                b4Var.c();
            }
        }
    }
}
