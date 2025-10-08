package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class TestTimeForSns extends FrameLayout {
    public final boolean DEBUG;
    public final String TAG;
    private byte _hellAccFlag_;
    public long beginTime;
    private boolean hasDrawed;
    private lw listener;
    private qz3.f util;

    public TestTimeForSns(Context context) {
        super(context);
        this.DEBUG = true;
        this.TAG = "MicroMsg.TestTimeForSns";
        this.util = new qz3.f(getContext());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        SnsMethodCalculate.markStartTimeMs("dispatchDraw", "com.tencent.mm.plugin.sns.ui.TestTimeForSns");
        super.dispatchDraw(canvas);
        if (!this.hasDrawed) {
            this.hasDrawed = true;
            lw lwVar = this.listener;
            if (lwVar != null) {
                pr prVar = (pr) lwVar;
                prVar.getClass();
                SnsMethodCalculate.markStartTimeMs("onViewDrawed", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$51");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "sns has drawed", null);
                SnsTimeLineUI.d7(prVar.f160270a).post(new or(prVar));
                SnsMethodCalculate.markEndTimeMs("onViewDrawed", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$51");
            }
        }
        com.tencent.mm.plugin.report.service.f0.b(10);
        com.tencent.mm.plugin.report.service.f0.b(22);
        SnsMethodCalculate.markEndTimeMs("dispatchDraw", "com.tencent.mm.plugin.sns.ui.TestTimeForSns");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.ui.TestTimeForSns");
        qz3.f fVar = this.util;
        fVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getGestureDetector", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveDebugUtil");
        GestureDetector gestureDetector = fVar.f341231b;
        SnsMethodCalculate.markEndTimeMs("getGestureDetector", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveDebugUtil");
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Collections.reverse(arrayList);
        ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/TestTimeForSns", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/plugin/sns/ui/TestTimeForSns", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        SnsMethodCalculate.markEndTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.ui.TestTimeForSns");
        return zDispatchTouchEvent;
    }

    public boolean hasDrawed() {
        SnsMethodCalculate.markStartTimeMs("hasDrawed", "com.tencent.mm.plugin.sns.ui.TestTimeForSns");
        boolean z16 = this.hasDrawed;
        SnsMethodCalculate.markEndTimeMs("hasDrawed", "com.tencent.mm.plugin.sns.ui.TestTimeForSns");
        return z16;
    }

    public void setListener(lw lwVar) {
        SnsMethodCalculate.markStartTimeMs("setListener", "com.tencent.mm.plugin.sns.ui.TestTimeForSns");
        this.listener = lwVar;
        SnsMethodCalculate.markEndTimeMs("setListener", "com.tencent.mm.plugin.sns.ui.TestTimeForSns");
    }

    public TestTimeForSns(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.DEBUG = true;
        this.TAG = "MicroMsg.TestTimeForSns";
        this.util = new qz3.f(getContext());
    }
}
