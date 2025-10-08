package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.widget.CheckBox;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class dt extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final CheckBox f111624d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt(View view) {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
        View viewFindViewById = view.findViewById(R.id.f41327t23);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f111624d = (CheckBox) viewFindViewById;
    }
}
