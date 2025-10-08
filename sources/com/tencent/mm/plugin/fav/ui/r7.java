package com.tencent.mm.plugin.fav.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class r7 extends t7 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f95714d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r7(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.f40569ci2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f95714d = (TextView) viewFindViewById;
    }
}
