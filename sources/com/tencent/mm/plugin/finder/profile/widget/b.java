package com.tencent.mm.plugin.finder.profile.widget;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class b extends jd0 {

    /* renamed from: a */
    public final String f117621a;

    public b(String reportSessionId) {
        kotlin.jvm.internal.o.g(reportSessionId, "reportSessionId");
        this.f117621a = reportSessionId;
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public c75.s b(di5.l lVar) {
        return new FinderProfileProductConfig$getItemConvertFactory$1(this);
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public androidx.recyclerview.widget.m2 c() {
        return new a();
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public RecyclerView.LayoutManager d(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        FinderStaggeredGridLayoutManager finderStaggeredGridLayoutManager = new FinderStaggeredGridLayoutManager(2, 1);
        finderStaggeredGridLayoutManager.setItemPrefetchEnabled(true);
        return finderStaggeredGridLayoutManager;
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public androidx.recyclerview.widget.v2 e(MMActivity context) {
        kotlin.jvm.internal.o.g(context, "context");
        return null;
    }
}
