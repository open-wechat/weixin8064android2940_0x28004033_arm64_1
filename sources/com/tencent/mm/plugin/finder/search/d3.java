package com.tencent.mm.plugin.finder.search;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class d3 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f118217d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f118218e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.d1y);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f118217d = viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.egb);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f118218e = (TextView) viewFindViewById2;
    }
}
