package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class zd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdStreamVideoPlayUI f161811d;

    public zd(SnsAdStreamVideoPlayUI snsAdStreamVideoPlayUI) {
        this.f161811d = snsAdStreamVideoPlayUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI$6");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsAdStreamVideoPlayUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsAdStreamVideoPlayUI snsAdStreamVideoPlayUI = this.f161811d;
        SnsAdStreamVideoPlayUI.K6(snsAdStreamVideoPlayUI).setIsShowBasicControls(true);
        if (SnsAdStreamVideoPlayUI.K6(snsAdStreamVideoPlayUI).isPlaying()) {
            SnsAdStreamVideoView snsAdStreamVideoViewK6 = SnsAdStreamVideoPlayUI.K6(snsAdStreamVideoPlayUI);
            snsAdStreamVideoViewK6.getClass();
            SnsMethodCalculate.markStartTimeMs("stopHideSeekBarTimer", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView");
            snsAdStreamVideoViewK6.H1.d();
            SnsMethodCalculate.markEndTimeMs("stopHideSeekBarTimer", "com.tencent.mm.plugin.sns.ui.widget.SnsAdStreamVideoView");
            SnsAdStreamVideoPlayUI.K6(snsAdStreamVideoPlayUI).k0();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsAdStreamVideoPlayUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI$6");
    }
}
