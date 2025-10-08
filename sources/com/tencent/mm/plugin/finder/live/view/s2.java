package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class s2 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f110269d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.er8);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f110269d = (TextView) viewFindViewById;
    }
}
