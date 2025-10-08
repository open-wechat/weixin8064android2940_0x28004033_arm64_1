package com.tencent.mm.plugin.finder.search;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class q2 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final String f118383d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f118384e;

    /* renamed from: f, reason: collision with root package name */
    public final View f118385f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f118386g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(View itemView, String headerTips) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(headerTips, "headerTips");
        this.f118383d = headerTips;
        View viewFindViewById = itemView.findViewById(R.id.jrw);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f118384e = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.jqn);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f118385f = viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.cut);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f118386g = (TextView) viewFindViewById3;
    }
}
