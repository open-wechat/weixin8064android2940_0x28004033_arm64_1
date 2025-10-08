package com.tencent.mm.plugin.finder.view;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class yb extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final FinderLiveShoppingCouponView f125366d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb(bc bcVar, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.ckg);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f125366d = (FinderLiveShoppingCouponView) viewFindViewById;
    }
}
