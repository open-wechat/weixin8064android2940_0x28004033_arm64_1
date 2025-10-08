package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class m5 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f110117d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f110118e;

    /* renamed from: f, reason: collision with root package name */
    public final View f110119f;

    /* renamed from: g, reason: collision with root package name */
    public final View f110120g;

    /* renamed from: h, reason: collision with root package name */
    public final View f110121h;

    /* renamed from: i, reason: collision with root package name */
    public final View f110122i;

    /* renamed from: m, reason: collision with root package name */
    public final View f110123m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(View mItemView) {
        super(mItemView);
        kotlin.jvm.internal.o.g(mItemView, "mItemView");
        this.f110117d = mItemView;
        View viewFindViewById = mItemView.findViewById(R.id.erk);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f110118e = (TextView) viewFindViewById;
        View viewFindViewById2 = mItemView.findViewById(R.id.eri);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f110119f = viewFindViewById2;
        View viewFindViewById3 = mItemView.findViewById(R.id.erh);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f110120g = viewFindViewById3;
        View viewFindViewById4 = mItemView.findViewById(R.id.r9x);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f110121h = viewFindViewById4;
        View viewFindViewById5 = mItemView.findViewById(R.id.erj);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f110122i = viewFindViewById5;
        View viewFindViewById6 = this.itemView.findViewById(R.id.f41139pn2);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f110123m = viewFindViewById6;
    }
}
