package com.tencent.mm.plugin.mv.ui.view;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes8.dex */
public class FirstRowLayoutManager extends GridLayoutManager {
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, androidx.recyclerview.widget.e3 e3Var, int i16) {
        l lVar = new l(recyclerView.getContext());
        lVar.f7684a = i16;
        startSmoothScroll(lVar);
    }
}
