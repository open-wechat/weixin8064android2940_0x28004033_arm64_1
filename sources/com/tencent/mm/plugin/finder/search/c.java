package com.tencent.mm.plugin.finder.search;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class c extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f118202d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(FinderContactSearchIncludeFollowUI finderContactSearchIncludeFollowUI, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.odf);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f118202d = (TextView) viewFindViewById;
    }
}
