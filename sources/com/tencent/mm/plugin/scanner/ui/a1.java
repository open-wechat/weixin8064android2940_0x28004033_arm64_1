package com.tencent.mm.plugin.scanner.ui;

import android.util.TypedValue;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class a1 {

    /* renamed from: a, reason: collision with root package name */
    public ProductScrollView f150167a;

    /* renamed from: b, reason: collision with root package name */
    public int f150168b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f150169c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProductUI f150170d;

    public a1(ProductUI productUI) {
        this.f150170d = productUI;
        z0 z0Var = new z0(this);
        ProductScrollView productScrollView = (ProductScrollView) productUI.findViewById(R.id.lck);
        this.f150167a = productScrollView;
        productScrollView.setOnScrollListener(z0Var);
        int i16 = ProductUI.T;
        TypedValue typedValue = new TypedValue();
        this.f150168b = productUI.getTheme().resolveAttribute(R.attr.f34905m, typedValue, true) ? TypedValue.complexToDimensionPixelSize(typedValue.data, productUI.getResources().getDisplayMetrics()) : 0;
    }
}
