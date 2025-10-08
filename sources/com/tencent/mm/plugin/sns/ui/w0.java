package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes4.dex */
public class w0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AtContactWidget f160889d;

    public w0(AtContactWidget atContactWidget) {
        this.f160889d = atContactWidget;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.AtContactWidget$2");
        int i16 = (int) (com.tencent.mm.sdk.platformtools.x.g0().density * 36.0f);
        if (i16 != 0) {
            int i17 = AtContactWidget.f156505p;
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
            AtContactWidget atContactWidget = this.f160889d;
            View view = atContactWidget.f156507e;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
            int width = view.getWidth();
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
            WeImageView weImageView = atContactWidget.f156508f;
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
            int width2 = width - weImageView.getWidth();
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
            TextView textView = atContactWidget.f156510h;
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
            int width3 = ((width2 - textView.getWidth()) - ((int) (com.tencent.mm.sdk.platformtools.x.g0().density * 32.0f))) / i16;
            if (width3 > 0 && width3 < 5) {
                SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
                PreviewContactView previewContactView = atContactWidget.f156511i;
                SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
                previewContactView.setLineNum(width3);
                SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
                PreviewContactView previewContactView2 = atContactWidget.f156511i;
                SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) previewContactView2.getLayoutParams();
                SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
                PreviewContactView previewContactView3 = atContactWidget.f156511i;
                SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
                previewContactView3.setLayoutParams(layoutParams);
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.AtContactWidget$2");
    }
}
