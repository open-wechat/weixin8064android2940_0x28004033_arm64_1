package com.tencent.mm.plugin.sns.ui;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class rr implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f160481d;

    public rr(SnsTimeLineUI snsTimeLineUI) {
        this.f160481d = snsTimeLineUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$53");
        int action = motionEvent.getAction();
        SnsTimeLineUI snsTimeLineUI = this.f160481d;
        if (action == 1) {
            if (SnsTimeLineUI.e7(snsTimeLineUI).f157757d != null) {
                SnsTimeLineUI.e7(snsTimeLineUI).f157757d.getFirstVisiblePosition();
            }
            SnsTimeLineUI.P6(snsTimeLineUI).d();
        }
        if (motionEvent.getAction() == 0) {
            if (SnsTimeLineUI.e7(snsTimeLineUI).f157757d != null) {
                SnsTimeLineUI.e7(snsTimeLineUI).f157757d.getFirstVisiblePosition();
            }
            SnsTimeLineUI.O6(snsTimeLineUI).g();
            SnsTimeLineUI.O6(snsTimeLineUI).f159699n.d();
        }
        SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$53");
        return false;
    }
}
