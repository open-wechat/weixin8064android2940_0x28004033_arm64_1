package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class aa extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final TextView f103929d;

    /* renamed from: e */
    public final TextView f103930e;

    /* renamed from: f */
    public final TextView f103931f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa(ca caVar, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.orj);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f103929d = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.ord);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f103930e = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.ork);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f103931f = (TextView) viewFindViewById3;
    }
}
