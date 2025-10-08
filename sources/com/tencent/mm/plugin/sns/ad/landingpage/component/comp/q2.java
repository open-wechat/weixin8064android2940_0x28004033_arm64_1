package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class q2 {
    public q2(kotlin.jvm.internal.i iVar) {
    }

    public final String a(int i16) {
        String str;
        SnsMethodCalculate.markStartTimeMs("makeTimeString", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$Companion");
        if (i16 < 10) {
            str = "0" + i16;
        } else {
            str = i16 + "";
        }
        SnsMethodCalculate.markEndTimeMs("makeTimeString", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$Companion");
        return str;
    }
}
