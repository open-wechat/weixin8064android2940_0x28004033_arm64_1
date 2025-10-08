package com.tencent.mm.plugin.sns.ui;

import android.view.KeyEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.base.MMViewPager;

/* loaded from: classes4.dex */
public class ve implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ xe f160765d;

    public ve(xe xeVar) {
        this.f160765d = xeVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$5$1");
        SnsInfoFlip snsInfoFlip = this.f160765d.f161645f.f157061p;
        snsInfoFlip.getClass();
        SnsMethodCalculate.markStartTimeMs("adaptImgViewSize", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        MMViewPager mMViewPager = snsInfoFlip.W;
        if (mMViewPager != null) {
            KeyEvent.Callback selectedView = mMViewPager.getSelectedView();
            if (selectedView instanceof tw4.f0) {
                ((tw4.f0) selectedView).i();
            }
        }
        SnsMethodCalculate.markEndTimeMs("adaptImgViewSize", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$5$1");
    }
}
