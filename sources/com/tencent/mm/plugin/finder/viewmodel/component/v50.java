package com.tencent.mm.plugin.finder.viewmodel.component;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;
import com.tencent.mm.plugin.finder.view.image.FinderImageBanner;

/* loaded from: classes2.dex */
public final class v50 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSpeedControlUIC f128066d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f128067e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v50(FinderSpeedControlUIC finderSpeedControlUIC, c75.s0 s0Var) {
        super(1);
        this.f128066d = finderSpeedControlUIC;
        this.f128067e = s0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderImageBanner imageBanner;
        float fFloatValue = ((Number) obj).floatValue();
        StringBuilder sb6 = new StringBuilder("triggerSpeedPlay change speed from ");
        FinderSpeedControlUIC finderSpeedControlUIC = this.f128066d;
        sb6.append(finderSpeedControlUIC.f125643z);
        sb6.append(" to ");
        sb6.append(fFloatValue);
        com.tencent.mm.sdk.platformtools.m2.j("FinderSpeedControlUIC", sb6.toString(), null);
        finderSpeedControlUIC.f125643z = fFloatValue;
        String string = finderSpeedControlUIC.getContext().getString(R.string.ntk, finderSpeedControlUIC.Q3(finderSpeedControlUIC.f125643z));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        jn2.j jVar = finderSpeedControlUIC.f125640w;
        jVar.getClass();
        jVar.c().setText(string);
        c75.s0 s0Var = this.f128067e;
        TextView textView = (TextView) s0Var.n(R.id.f41385t32);
        if (textView != null) {
            textView.setText(finderSpeedControlUIC.getContext().getString(R.string.nsj, finderSpeedControlUIC.Q3(finderSpeedControlUIC.f125643z)));
        }
        FinderMediaLayout finderMediaLayout = (FinderMediaLayout) s0Var.n(R.id.fs6);
        if (finderMediaLayout != null && (imageBanner = finderMediaLayout.getImageBanner()) != null) {
            imageBanner.setLoopSpeed(finderSpeedControlUIC.f125643z);
            j42.a1.v(imageBanner);
        }
        jn2.j.d(jVar, null, 1, null);
        return oh5.f0.f319900a;
    }
}
