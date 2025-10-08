package com.tencent.mm.plugin.sns.ui;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class pd implements com.tencent.mm.plugin.sns.ui.widget.b1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ sd f160191a;

    public pd(sd sdVar) {
        this.f160191a = sdVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.b1
    public void onCancel() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onCancel", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl$2");
        sd sdVar = this.f160191a;
        if (sd.b(sdVar) != null) {
            sd.b(sdVar).setBackground(null);
        }
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
        Handler handler = sdVar.f160554g;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
        handler.removeCallbacksAndMessages(null);
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdPressGestureCtrl", "onCancel, isCalledOnFinish=" + sdVar.f160560m, null);
        if (sdVar.f160560m) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdPressGestureCtrl", "onCancel, isCalledOnFinish==true", null);
            SnsMethodCalculate.markEndTimeMs("onCancel", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl$2");
            return;
        }
        if (sd.a(sdVar) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdPressGestureCtrl", "onCancel, mGestureInfo == null", null);
            SnsMethodCalculate.markEndTimeMs("onCancel", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl$2");
            return;
        }
        com.tencent.mm.plugin.sns.ui.widget.b1 b1Var = sdVar.f160562o;
        if (b1Var != null) {
            b1Var.onCancel();
        }
        SnsInfo snsInfoC = sd.c(sdVar);
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - sdVar.f160558k);
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
        sd.f(snsInfoC, 1, iCurrentTimeMillis, sdVar.f160553f);
        SnsMethodCalculate.markEndTimeMs("onCancel", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl$2");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.b1
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl$2");
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdPressGestureCtrl", "onClick", null);
        com.tencent.mm.plugin.sns.ui.widget.b1 b1Var = this.f160191a.f160562o;
        if (b1Var != null) {
            b1Var.onClick(view);
        }
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl$2");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.b1
    public void onFinish() throws JSONException {
        int longPressTime;
        SnsMethodCalculate.markStartTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl$2");
        StringBuilder sb6 = new StringBuilder("onFinish, isCalledOnFinish=");
        sd sdVar = this.f160191a;
        sb6.append(sdVar.f160560m);
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdPressGestureCtrl", sb6.toString(), null);
        if (sdVar.f160560m) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdPressGestureCtrl", "onFinish, secondTimes", null);
        } else {
            sdVar.f160560m = true;
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
            Handler handler = sdVar.f160554g;
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
            handler.postDelayed(new od(this), 100L);
            com.tencent.mm.plugin.sns.ui.widget.b1 b1Var = sdVar.f160562o;
            if (b1Var != null) {
                b1Var.onFinish();
            }
            SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
            SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
            SnsAdTouchProgressView snsAdTouchProgressView = sdVar.f160551d;
            if (snsAdTouchProgressView == null) {
                longPressTime = 0;
            } else {
                SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
                SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
                longPressTime = snsAdTouchProgressView.getLongPressTime();
            }
            SnsInfo snsInfoC = sd.c(sdVar);
            int iCurrentTimeMillis = (int) ((longPressTime + System.currentTimeMillis()) - sdVar.f160558k);
            SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
            SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
            sd.f(snsInfoC, 2, iCurrentTimeMillis, sdVar.f160553f);
        }
        SnsMethodCalculate.markEndTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl$2");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.b1
    public void onStart() {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl$2");
        long jCurrentTimeMillis = System.currentTimeMillis();
        sd sdVar = this.f160191a;
        sdVar.f160558k = jCurrentTimeMillis;
        sdVar.f160560m = false;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
        Handler handler = sdVar.f160554g;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
        handler.removeCallbacksAndMessages(null);
        if (sd.a(sdVar) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdPressGestureCtrl", "onStart, mGestureInfo == null", null);
            SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl$2");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdPressGestureCtrl", "onStart, isCalledOnFinish=" + sdVar.f160560m, null);
        com.tencent.mm.plugin.sns.ui.widget.b1 b1Var = sdVar.f160562o;
        if (b1Var != null) {
            b1Var.onStart();
        }
        pw3.x0.H0(new long[]{0, 60});
        if (sd.b(sdVar) != null) {
            View viewB = sd.b(sdVar);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewB, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdPressGestureCtrl$2", "onStart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewB.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewB, "com/tencent/mm/plugin/sns/ui/SnsAdPressGestureCtrl$2", "onStart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewB2 = sd.b(sdVar);
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
            Drawable drawable = sdVar.f160557j;
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
            viewB2.setBackground(drawable);
        }
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl$2");
    }
}
