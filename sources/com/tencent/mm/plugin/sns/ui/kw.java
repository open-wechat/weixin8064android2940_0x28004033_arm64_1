package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class kw {

    /* renamed from: a, reason: collision with root package name */
    public final View f159680a;

    /* renamed from: b, reason: collision with root package name */
    public final RecyclerView f159681b;

    public kw(View itemView) {
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f159680a = itemView.findViewById(R.id.ng_);
        RecyclerView recyclerView = (RecyclerView) itemView.findViewById(R.id.n08);
        this.f159681b = recyclerView;
        recyclerView.N(new fy3.b());
    }

    public final View a() {
        SnsMethodCalculate.markStartTimeMs("getParentView", "com.tencent.mm.plugin.sns.ui.StarSlotViewHolder");
        SnsMethodCalculate.markEndTimeMs("getParentView", "com.tencent.mm.plugin.sns.ui.StarSlotViewHolder");
        return this.f159680a;
    }
}
