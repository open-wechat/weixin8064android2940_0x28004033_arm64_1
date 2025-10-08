package com.tencent.mm.plugin.sns.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class SnsAdTouchProgressView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public Context f160992d;

    /* renamed from: e, reason: collision with root package name */
    public GestureDetector f160993e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f160994f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f160995g;

    /* renamed from: h, reason: collision with root package name */
    public Handler f160996h;

    /* renamed from: i, reason: collision with root package name */
    public int f160997i;

    /* renamed from: m, reason: collision with root package name */
    public int f160998m;

    /* renamed from: n, reason: collision with root package name */
    public b1 f160999n;

    public SnsAdTouchProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f160994f = false;
        this.f160995g = false;
        this.f160997i = 500;
        this.f160998m = 500;
        a(context);
    }

    public void a(Context context) {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView");
        this.f160992d = context;
        this.f160996h = new Handler(Looper.getMainLooper());
        this.f160997i = ViewConfiguration.getLongPressTimeout();
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdTouchProgressView", "init, longPressTimeout=" + this.f160997i, null);
        if (this.f160997i < 500) {
            this.f160997i = 500;
        }
        this.f160998m = this.f160997i;
        this.f160993e = new GestureDetector(context, new a1(this));
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        SnsMethodCalculate.markStartTimeMs("dispatchDraw", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView");
        super.dispatchDraw(canvas);
        SnsMethodCalculate.markEndTimeMs("dispatchDraw", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView");
    }

    public int getLongPressTime() {
        SnsMethodCalculate.markStartTimeMs("getLongPressTime", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView");
        int i16 = this.f160997i;
        SnsMethodCalculate.markEndTimeMs("getLongPressTime", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView");
        return i16;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        b1 b1Var;
        SnsMethodCalculate.markStartTimeMs("onTouchEvent", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView");
        int action = motionEvent.getAction();
        GestureDetector gestureDetector = this.f160993e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Collections.reverse(arrayList);
        ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/widget/SnsAdTouchProgressView", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        boolean zOnTouchEvent = gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0));
        ie0.a.g(gestureDetector, zOnTouchEvent, "com/tencent/mm/plugin/sns/ui/widget/SnsAdTouchProgressView", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        if (action == 0) {
            this.f160994f = false;
        } else if (action == 1 || action == 3) {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdTouchProgressView", "onTouchEvent cancel\uff0c action=" + action + ", IsLongClicked=" + this.f160995g + ", isSuccFinish=" + this.f160994f, null);
            getParent().requestDisallowInterceptTouchEvent(false);
            this.f160996h.removeCallbacksAndMessages(null);
            if (!this.f160994f && this.f160995g && (b1Var = this.f160999n) != null) {
                b1Var.onCancel();
            }
            this.f160995g = false;
            SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView");
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdTouchProgressView", "clear", null);
            this.f160996h.removeCallbacksAndMessages(null);
            SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView");
        }
        SnsMethodCalculate.markEndTimeMs("onTouchEvent", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView");
        return zOnTouchEvent;
    }

    public void setActionListener(b1 b1Var) {
        SnsMethodCalculate.markStartTimeMs("setActionListener", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView");
        this.f160999n = b1Var;
        SnsMethodCalculate.markEndTimeMs("setActionListener", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView");
    }

    public void setPressDuration(int i16) {
        SnsMethodCalculate.markStartTimeMs("setPressDuration", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView");
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdTouchProgressView", "setPressDuration:" + i16, null);
        int i17 = this.f160997i;
        if (i16 < i17) {
            i16 = i17;
        }
        this.f160998m = i16;
        SnsMethodCalculate.markEndTimeMs("setPressDuration", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView");
    }

    public SnsAdTouchProgressView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f160994f = false;
        this.f160995g = false;
        this.f160997i = 500;
        this.f160998m = 500;
        a(context);
    }
}
