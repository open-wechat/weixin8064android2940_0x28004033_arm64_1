package com.tencent.mm.plugin.finder.viewmodel.component;

import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class tm extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderHorizontalVideoDrawerUIC f127933d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tm(FinderHorizontalVideoDrawerUIC finderHorizontalVideoDrawerUIC) {
        super(0);
        this.f127933d = finderHorizontalVideoDrawerUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FrameLayout frameLayout = new FrameLayout(this.f127933d.getContext());
        frameLayout.setBackgroundColor(frameLayout.getContext().getResources().getColor(R.color.BW_0_Alpha_0_8));
        return frameLayout;
    }
}
