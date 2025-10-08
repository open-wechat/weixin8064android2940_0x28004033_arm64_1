package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes.dex */
public final class n2 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f110813d;

    /* renamed from: e, reason: collision with root package name */
    public final View f110814e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f110815f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f110816g;

    /* renamed from: h, reason: collision with root package name */
    public final View f110817h;

    /* renamed from: i, reason: collision with root package name */
    public final View f110818i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f110819m;

    /* renamed from: n, reason: collision with root package name */
    public final TextView f110820n;

    /* renamed from: o, reason: collision with root package name */
    public final MMSwitchBtn f110821o;

    /* renamed from: p, reason: collision with root package name */
    public final View f110822p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(View mItemView) {
        super(mItemView);
        kotlin.jvm.internal.o.g(mItemView, "mItemView");
        this.f110813d = mItemView;
        this.f110814e = mItemView.findViewById(R.id.f41157sz2);
        this.f110815f = (TextView) mItemView.findViewById(R.id.sz6);
        this.f110816g = (TextView) mItemView.findViewById(R.id.f41158sz3);
        this.f110817h = mItemView.findViewById(R.id.f41159sz4);
        this.f110818i = mItemView.findViewById(R.id.sz8);
        this.f110819m = (TextView) mItemView.findViewById(R.id.sza);
        this.f110820n = (TextView) mItemView.findViewById(R.id.sz9);
        this.f110821o = (MMSwitchBtn) mItemView.findViewById(R.id.sz7);
        this.f110822p = mItemView.findViewById(R.id.f41155sz0);
    }
}
