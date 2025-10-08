package com.tencent.mm.plugin.sns.ui;

import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.base.MMPageControlView;

/* loaded from: classes4.dex */
public class xe implements com.tencent.mm.ui.tools.j3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f161640a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f161641b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f161642c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f161643d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f161644e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SnsBrowseUI f161645f;

    public xe(SnsBrowseUI snsBrowseUI, View view, View view2, int i16, int i17, float f16) {
        this.f161645f = snsBrowseUI;
        this.f161640a = view;
        this.f161641b = view2;
        this.f161642c = i16;
        this.f161643d = i17;
        this.f161644e = f16;
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$5");
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$5");
    }

    @Override // com.tencent.mm.ui.tools.j3
    public void b(float f16) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$5");
        int i16 = SnsBrowseUI.J1;
        SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        SnsBrowseUI snsBrowseUI = this.f161645f;
        boolean z16 = snsBrowseUI.D1;
        SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        if (z16) {
            KeyEvent.Callback callback = this.f161640a;
            if (callback instanceof tw4.f0) {
                SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
                int i17 = snsBrowseUI.F1;
                SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
                SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
                int i18 = snsBrowseUI.F1;
                SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
                View view = this.f161641b;
                view.setTranslationX(i17 + ((this.f161642c - i18) * f16));
                SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
                int i19 = snsBrowseUI.G1;
                SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
                SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
                int i26 = snsBrowseUI.G1;
                SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
                view.setTranslationY(i19 + ((this.f161643d - i26) * f16));
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
                int i27 = snsBrowseUI.f157075l1;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
                view.setPivotX(i27 / 2);
                view.setPivotY(SnsBrowseUI.h7(snsBrowseUI) / 2);
                float fG7 = SnsBrowseUI.g7(snsBrowseUI);
                float fG72 = SnsBrowseUI.g7(snsBrowseUI);
                float f17 = this.f161644e;
                view.setScaleX(fG7 + ((f17 - fG72) * f16));
                view.setScaleY(SnsBrowseUI.g7(snsBrowseUI) + ((f17 - SnsBrowseUI.g7(snsBrowseUI)) * f16));
                ((tw4.f0) callback).n(1.0f - f16, false);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$5");
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationEnd() {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$5");
        int i16 = SnsBrowseUI.J1;
        SnsMethodCalculate.markStartTimeMs("access$1202", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        SnsBrowseUI snsBrowseUI = this.f161645f;
        snsBrowseUI.H1 = false;
        SnsMethodCalculate.markEndTimeMs("access$1202", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        snsBrowseUI.j7(2);
        SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        com.tencent.mm.sdk.platformtools.q3 q3Var = snsBrowseUI.f157082u1;
        SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        q3Var.post(new we(this));
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$5");
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationStart() {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$5");
        SnsBrowseUI snsBrowseUI = this.f161645f;
        SnsInfoFlip snsInfoFlip = snsBrowseUI.f157061p;
        snsInfoFlip.getClass();
        SnsMethodCalculate.markStartTimeMs("setPageControlGone", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        MMPageControlView mMPageControlView = snsInfoFlip.A1;
        if (mMPageControlView != null) {
            mMPageControlView.setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs("setPageControlGone", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        int i16 = SnsBrowseUI.J1;
        SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        boolean z16 = snsBrowseUI.D1;
        SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        if (!z16) {
            SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
            com.tencent.mm.sdk.platformtools.q3 q3Var = snsBrowseUI.f157082u1;
            SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
            q3Var.postDelayed(new ve(this), 20L);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$5");
    }
}
