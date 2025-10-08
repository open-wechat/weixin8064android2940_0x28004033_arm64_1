package com.tencent.mm.plugin.sns.ui;

import android.graphics.Rect;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ob implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f160131d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingPagesUI f160132e;

    public ob(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI, int i16) {
        this.f160132e = snsAdNativeLandingPagesUI;
        this.f160131d = i16;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        int i36 = this.f160131d;
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f160132e;
        SnsMethodCalculate.markStartTimeMs("onLayoutChange", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$21");
        try {
            Rect rect = new Rect();
            Window window = snsAdNativeLandingPagesUI.getWindow();
            String str = snsAdNativeLandingPagesUI.f156961e;
            window.getDecorView().getWindowVisibleDisplayFrame(rect);
            int i37 = rect.top;
            com.tencent.mm.sdk.platformtools.m2.j(str, "rect=" + rect.toString() + ", screenH=" + SnsAdNativeLandingPagesUI.T6(snsAdNativeLandingPagesUI) + ", cutH=" + i36 + ", statusBarH=" + i37 + ", isHalfScreen=" + SnsAdNativeLandingPagesUI.V6(snsAdNativeLandingPagesUI), null);
            if (i37 > 0) {
                if (i37 != i36) {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "cutH != statusBarH, reset height", null);
                    if (SnsAdNativeLandingPagesUI.V6(snsAdNativeLandingPagesUI)) {
                        View viewFindViewById = snsAdNativeLandingPagesUI.findViewById(R.id.gw6);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewFindViewById.getLayoutParams();
                        layoutParams.topMargin = i37;
                        viewFindViewById.setLayoutParams(layoutParams);
                    } else {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) SnsAdNativeLandingPagesUI.S6(snsAdNativeLandingPagesUI).getLayoutParams();
                        layoutParams2.height = SnsAdNativeLandingPagesUI.T6(snsAdNativeLandingPagesUI) - i37;
                        layoutParams2.topMargin = i37;
                        SnsAdNativeLandingPagesUI.S6(snsAdNativeLandingPagesUI).setLayoutParams(layoutParams2);
                        SnsMethodCalculate.markStartTimeMs("access$5600", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                        androidx.lifecycle.j0 j0Var = snsAdNativeLandingPagesUI.B2;
                        SnsMethodCalculate.markEndTimeMs("access$5600", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                        j0Var.setValue(Integer.valueOf(layoutParams2.height));
                    }
                    StringBuilder sb6 = new StringBuilder();
                    SnsMethodCalculate.markStartTimeMs("access$5700", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    int i38 = snsAdNativeLandingPagesUI.J1;
                    SnsMethodCalculate.markEndTimeMs("access$5700", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    sb6.append(i38);
                    sb6.append("|");
                    sb6.append(SnsAdNativeLandingPagesUI.T6(snsAdNativeLandingPagesUI));
                    pw3.d0.a("cut_height_error", "", i36, i37, sb6.toString());
                }
                SnsAdNativeLandingPagesUI.S6(snsAdNativeLandingPagesUI).removeOnLayoutChangeListener(this);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e(snsAdNativeLandingPagesUI.f156961e, "onLayoutChange error:" + th6.toString(), null);
            SnsAdNativeLandingPagesUI.S6(snsAdNativeLandingPagesUI).removeOnLayoutChangeListener(this);
        }
        SnsMethodCalculate.markEndTimeMs("onLayoutChange", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$21");
    }
}
