package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class ra extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f113019d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f113020e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f113021f;

    /* renamed from: g, reason: collision with root package name */
    public final View f113022g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView f113023h;

    /* renamed from: i, reason: collision with root package name */
    public final View f113024i;

    /* renamed from: m, reason: collision with root package name */
    public final View f113025m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra(View mItemView) {
        super(mItemView);
        kotlin.jvm.internal.o.g(mItemView, "mItemView");
        this.f113019d = mItemView;
        this.f113020e = (TextView) mItemView.findViewById(R.id.rlr);
        this.f113021f = (TextView) mItemView.findViewById(R.id.rlp);
        this.f113022g = mItemView.findViewById(R.id.rlq);
        this.f113023h = (ImageView) mItemView.findViewById(R.id.rln);
        this.f113024i = mItemView.findViewById(R.id.rlm);
        this.f113025m = mItemView.findViewById(R.id.f41155sz0);
    }
}
