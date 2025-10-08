package com.tencent.mm.plugin.sns.ad.landingpage.helper.anim;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class h0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f153373a;

    /* renamed from: b, reason: collision with root package name */
    public final String f153374b;

    public h0() {
        this.f153373a = "";
        this.f153374b = "";
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$SelectCardInfo");
        String str = "[cardId=" + this.f153373a + ", cardExtInfo=" + this.f153374b + ']';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$SelectCardInfo");
        return str;
    }

    public h0(String str, String str2) {
        boolean z16 = x8.f182599a;
        this.f153373a = str == null ? "" : str;
        this.f153374b = str2 == null ? "" : str2;
    }
}
