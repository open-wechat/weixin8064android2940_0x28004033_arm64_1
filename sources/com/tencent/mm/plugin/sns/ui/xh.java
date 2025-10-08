package com.tencent.mm.plugin.sns.ui;

import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class xh implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsInfoFlip f161647d;

    public xh(SnsInfoFlip snsInfoFlip) {
        this.f161647d = snsInfoFlip;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$7");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsInfoFlip$7", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 0) {
            nt0.i2 i2VarC = nt0.k2.d().c("basescanui@datacenter", true);
            SnsInfoFlip snsInfoFlip = this.f161647d;
            if (SnsInfoFlip.A(snsInfoFlip) instanceof View) {
                PointF pointFC = go3.z2.c((View) SnsInfoFlip.A(snsInfoFlip), motionEvent.getRawX(), motionEvent.getRawY());
                if (pointFC != null) {
                    i2VarC.i("key_basescanui_touch_normalize_x", Float.valueOf(pointFC.x));
                    i2VarC.i("key_basescanui_touch_normalize_y", Float.valueOf(pointFC.y));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsInfoFlip", "get touchCoordinate is invalid", null);
                    i2VarC.i("key_basescanui_screen_position", Boolean.TRUE);
                    i2VarC.i("key_basescanui_screen_x", Float.valueOf(motionEvent.getRawX()));
                    i2VarC.i("key_basescanui_screen_y", Float.valueOf(motionEvent.getRawY()));
                }
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/SnsInfoFlip$7", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$7");
        return false;
    }
}
