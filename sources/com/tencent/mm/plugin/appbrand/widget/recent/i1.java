package com.tencent.mm.plugin.appbrand.widget.recent;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes8.dex */
public class i1 extends LinearLayoutManager {
    public i1(BaseAppBrandRecentView baseAppBrandRecentView, Context context) {
        super(context);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        return false;
    }
}
