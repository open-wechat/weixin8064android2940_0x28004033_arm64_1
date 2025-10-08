package com.tencent.mm.plugin.sns.ad.widget.adpag;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.AdFrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f153565a;

    /* renamed from: b, reason: collision with root package name */
    public y f153566b;

    /* renamed from: c, reason: collision with root package name */
    public SnsInfo f153567c;

    public c(int i16) {
        this.f153565a = i16;
    }

    public final void a() {
        SnsMethodCalculate.markStartTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdGeneralPAGLogic");
        m2.j("AdGeneralPAGLogic", "adGeneralPAGLogic, from not ad to resetUI", null);
        y yVar = this.f153566b;
        if (yVar != null) {
            SnsMethodCalculate.markStartTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
            AdFrameLayout adFrameLayoutC = yVar.C();
            if (adFrameLayoutC != null) {
                adFrameLayoutC.setVisibility(8);
            }
            FrameLayout frameLayout = yVar.A;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            FrameLayout frameLayout2 = yVar.B;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
            yVar.f153607x.removeCallbacksAndMessages(null);
            yVar.f153608y = false;
            yVar.D();
            SnsMethodCalculate.markEndTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        }
        SnsMethodCalculate.markEndTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdGeneralPAGLogic");
    }
}
