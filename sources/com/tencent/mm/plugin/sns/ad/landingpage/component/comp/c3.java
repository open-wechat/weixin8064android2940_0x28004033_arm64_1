package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class c3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final c3 f153049d = new c3();

    public c3() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initPlayer$3");
        float fFloatValue = ((Number) obj).floatValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initPlayer$3");
        int i16 = (int) (fFloatValue / 1000);
        StringBuilder sb6 = new StringBuilder();
        q2 q2Var = k3.T;
        sb6.append(q2Var.a(i16 / 60));
        sb6.append(':');
        sb6.append(q2Var.a(i16 % 60));
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initPlayer$3");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initPlayer$3");
        return string;
    }
}
