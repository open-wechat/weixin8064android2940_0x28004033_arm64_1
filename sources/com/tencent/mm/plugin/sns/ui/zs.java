package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public abstract class zs {
    public static final int a(Number number) {
        SnsMethodCalculate.markStartTimeMs("AtoPx", "com.tencent.mm.plugin.sns.ui.SnsTimelineImgBottomBarKt");
        kotlin.jvm.internal.o.g(number, "<this>");
        int iF = (int) (is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36550dv) * number.floatValue());
        SnsMethodCalculate.markEndTimeMs("AtoPx", "com.tencent.mm.plugin.sns.ui.SnsTimelineImgBottomBarKt");
        return iF;
    }
}
