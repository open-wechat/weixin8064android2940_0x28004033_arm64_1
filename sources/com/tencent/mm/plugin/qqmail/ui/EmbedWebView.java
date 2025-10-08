package com.tencent.mm.plugin.qqmail.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import bh3.h1;
import bh3.j1;
import com.tencent.mm.ui.widget.MMWebView;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class EmbedWebView extends MMWebView {
    public final GestureDetector F;
    public boolean G;
    public final float[] H;
    public final float[] I;

    /* renamed from: J */
    public final float[] f145655J;
    public final float[] K;

    public EmbedWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.G = false;
        this.H = new float[2];
        this.I = new float[2];
        this.f145655J = new float[2];
        this.K = new float[2];
        this.F = new GestureDetector(new h1(this));
        postDelayed(new j1(this), 100L);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float[] fArr;
        float[] fArr2;
        boolean z16;
        GestureDetector gestureDetector = this.F;
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Collections.reverse(arrayList);
        a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/plugin/qqmail/ui/EmbedWebView", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        int i16 = 0;
        a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/plugin/qqmail/ui/EmbedWebView", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        if (this.G) {
            int action = motionEvent.getAction() & 255;
            int pointerCount = motionEvent.getPointerCount();
            if (pointerCount != 2) {
                z16 = true;
            } else {
                float[] fArr3 = this.I;
                float[] fArr4 = this.H;
                if (action != 2) {
                    if (action == 5) {
                        while (i16 < pointerCount) {
                            fArr4[i16] = motionEvent.getX(i16);
                            fArr3[i16] = motionEvent.getY(i16);
                            i16++;
                        }
                    }
                    z16 = true;
                } else {
                    int i17 = 0;
                    while (true) {
                        fArr = this.K;
                        fArr2 = this.f145655J;
                        if (i17 >= pointerCount) {
                            break;
                        }
                        fArr2[i17] = motionEvent.getX(i17);
                        fArr[i17] = motionEvent.getY(i17);
                        i17++;
                    }
                    float fPow = (float) (Math.pow(fArr4[1] - fArr4[0], 2.0d) + Math.pow(fArr3[1] - fArr3[0], 2.0d));
                    float fPow2 = (float) (Math.pow(fArr2[1] - fArr2[0], 2.0d) + Math.pow(fArr[1] - fArr[0], 2.0d));
                    if (fPow - fPow2 > 20000.0f) {
                        zoomOut();
                    } else if (fPow2 - fPow > 20000.0f) {
                        zoomIn();
                    }
                    fArr4[0] = fArr2[0];
                    z16 = true;
                    fArr4[1] = fArr2[1];
                    fArr3[0] = fArr[0];
                    fArr3[1] = fArr[1];
                }
                i16 = z16 ? 1 : 0;
            }
            if (i16 != 0) {
                return z16;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
