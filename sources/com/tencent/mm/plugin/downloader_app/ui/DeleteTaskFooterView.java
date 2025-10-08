package com.tencent.mm.plugin.downloader_app.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader_app.model.r;
import com.tencent.mm.plugin.downloader_app.model.x;
import r75.a0;
import ys1.d;
import ys1.e;
import ys1.f;

/* loaded from: classes9.dex */
public class DeleteTaskFooterView extends LinearLayout implements a0 {

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f91988o = 0;

    /* renamed from: d, reason: collision with root package name */
    public LinearLayout f91989d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f91990e;

    /* renamed from: f, reason: collision with root package name */
    public LinearLayout f91991f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f91992g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f91993h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f91994i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f91995m;

    /* renamed from: n, reason: collision with root package name */
    public final r f91996n;

    public DeleteTaskFooterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f91994i = true;
        this.f91995m = false;
        this.f91996n = new d(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        x.f91962c.add(this.f91996n);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        x.f91962c.remove(this.f91996n);
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.a3q, (ViewGroup) this, true);
        this.f91989d = (LinearLayout) viewInflate.findViewById(R.id.bsd);
        this.f91990e = (ImageView) viewInflate.findViewById(R.id.bsc);
        this.f91989d.setOnClickListener(new e(this));
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.ct7);
        this.f91991f = linearLayout;
        linearLayout.setOnClickListener(new f(this));
        this.f91991f.setClickable(false);
        this.f91992g = (TextView) viewInflate.findViewById(R.id.f40661ct2);
        this.f91993h = (ImageView) viewInflate.findViewById(R.id.ct9);
    }
}
