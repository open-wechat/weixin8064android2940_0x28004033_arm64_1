package com.tencent.mm.plugin.finder.view.indictor;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.l1;
import com.tencent.mm.plugin.finder.view.indictor.FinderMediaGestureIndicator;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class a extends l1 {

    /* renamed from: n */
    public final /* synthetic */ FinderMediaGestureIndicator.SliderLayoutManager f124406n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(FinderMediaGestureIndicator.SliderLayoutManager sliderLayoutManager, Context context) {
        super(context);
        this.f124406n = sliderLayoutManager;
    }

    @Override // androidx.recyclerview.widget.l1
    public float j(DisplayMetrics displayMetrics) {
        o.g(displayMetrics, "displayMetrics");
        return this.f124406n.f124395v / displayMetrics.densityDpi;
    }
}
