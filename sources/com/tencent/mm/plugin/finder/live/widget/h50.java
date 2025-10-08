package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class h50 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f111959d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f111960e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f111961f;

    /* renamed from: g, reason: collision with root package name */
    public final View f111962g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h50(View mItemView) {
        super(mItemView);
        kotlin.jvm.internal.o.g(mItemView, "mItemView");
        this.f111959d = mItemView;
        this.f111960e = (TextView) mItemView.findViewById(R.id.r6p);
        this.f111961f = (TextView) mItemView.findViewById(R.id.r6n);
        this.f111962g = mItemView.findViewById(R.id.r6o);
    }
}
