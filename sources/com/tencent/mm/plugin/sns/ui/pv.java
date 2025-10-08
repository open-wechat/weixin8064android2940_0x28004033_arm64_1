package com.tencent.mm.plugin.sns.ui;

import android.content.res.Resources;
import android.graphics.Rect;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class pv implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsUserUI f160297d;

    public pv(SnsUserUI snsUserUI) {
        this.f160297d = snsUserUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        Resources resources;
        int i16;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUserUI$8");
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        Rect rect = new Rect();
        SnsUserUI snsUserUI = this.f160297d;
        snsUserUI.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        int i17 = rect.top;
        if (com.tencent.mm.sdk.platformtools.d2.j(snsUserUI)) {
            resources = snsUserUI.getResources();
            i16 = R.dimen.f36438ay;
        } else {
            resources = snsUserUI.getResources();
            i16 = R.dimen.f36437ax;
        }
        layoutParams.topMargin = i17 + resources.getDimensionPixelSize(i16);
        int i18 = SnsUserUI.U;
        SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        FrameLayout frameLayout = snsUserUI.f157884v;
        SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        frameLayout.setLayoutParams(layoutParams);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUserUI$8");
    }
}
