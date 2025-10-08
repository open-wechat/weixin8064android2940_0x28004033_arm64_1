package com.tencent.mm.plugin.finder.viewmodel.component;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;

/* loaded from: classes2.dex */
public final class w50 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSpeedControlUIC f128156d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderThumbPlayerProxy f128157e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w50(FinderSpeedControlUIC finderSpeedControlUIC, FinderThumbPlayerProxy finderThumbPlayerProxy) {
        super(1);
        this.f128156d = finderSpeedControlUIC;
        this.f128157e = finderThumbPlayerProxy;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        StringBuilder sb6 = new StringBuilder("triggerSpeedPlay change speed from ");
        FinderSpeedControlUIC finderSpeedControlUIC = this.f128156d;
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
        c75.s0 s0VarJ3 = finderSpeedControlUIC.J3();
        TextView textView = s0VarJ3 != null ? (TextView) s0VarJ3.n(R.id.f41385t32) : null;
        if (textView != null) {
            textView.setText(finderSpeedControlUIC.getContext().getString(R.string.nsj, finderSpeedControlUIC.Q3(finderSpeedControlUIC.f125643z)));
        }
        float f16 = finderSpeedControlUIC.f125643z;
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f128157e;
        finderThumbPlayerProxy.setPlaySpeed(f16);
        j42.a1.v(finderThumbPlayerProxy);
        jn2.j.d(jVar, null, 1, null);
        return oh5.f0.f319900a;
    }
}
