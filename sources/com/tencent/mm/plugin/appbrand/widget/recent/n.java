package com.tencent.mm.plugin.appbrand.widget.recent;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;

/* loaded from: classes8.dex */
public class n extends GridLayoutManager {
    public n(AppBrandCommonUsedTaskView appBrandCommonUsedTaskView, Context context, int i16, int i17, boolean z16) {
        super(context, i16, i17, z16);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: canScrollVertically */
    public boolean getF116385r() {
        return false;
    }
}
