package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class dr extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f111616d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f111617e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f111618f;

    /* renamed from: g, reason: collision with root package name */
    public final View f111619g;

    /* renamed from: h, reason: collision with root package name */
    public final View f111620h;

    /* renamed from: i, reason: collision with root package name */
    public final View f111621i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dr(View mItemView) {
        super(mItemView);
        kotlin.jvm.internal.o.g(mItemView, "mItemView");
        this.f111616d = mItemView;
        this.f111617e = (TextView) mItemView.findViewById(R.id.f41301qs4);
        this.f111618f = (TextView) mItemView.findViewById(R.id.f41299qs2);
        this.f111619g = mItemView.findViewById(R.id.f41300qs3);
        this.f111620h = mItemView.findViewById(R.id.tei);
        this.f111621i = mItemView.findViewById(R.id.tej);
    }
}
