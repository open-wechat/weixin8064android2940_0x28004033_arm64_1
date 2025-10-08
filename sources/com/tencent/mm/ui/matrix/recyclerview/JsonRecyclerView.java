package com.tencent.mm.ui.matrix.recyclerview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s2;
import w15.b;

/* loaded from: classes12.dex */
public class JsonRecyclerView extends RecyclerView {
    public int U1;
    public float V1;
    public final s2 W1;

    public JsonRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static float f1(JsonRecyclerView jsonRecyclerView, MotionEvent motionEvent) {
        jsonRecyclerView.getClass();
        float x16 = motionEvent.getX(0) - motionEvent.getX(1);
        float y16 = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((x16 * x16) + (y16 * y16));
    }

    public void setBracesColor(int i16) {
    }

    public void setKeyColor(int i16) {
    }

    public void setScaleEnable(boolean z16) {
        s2 s2Var = this.W1;
        if (z16) {
            P(s2Var);
        } else {
            T0(s2Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0006 A[PHI: r0
  0x0006: PHI (r0v4 float) = (r0v0 float), (r0v1 float) binds: [B:3:0x0004, B:6:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setTextSize(float r3) {
        /*
            r2 = this;
            r0 = 1092616192(0x41200000, float:10.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto L8
        L6:
            r3 = r0
            goto Lf
        L8:
            r0 = 1106247680(0x41f00000, float:30.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto Lf
            goto L6
        Lf:
            float r0 = w15.a.f388457d
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 == 0) goto L17
            w15.a.f388457d = r3
        L17:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.matrix.recyclerview.JsonRecyclerView.setTextSize(float):void");
    }

    public void setValueBooleanColor(int i16) {
    }

    public void setValueNullColor(int i16) {
    }

    public void setValueNumberColor(int i16) {
    }

    public void setValueTextColor(int i16) {
    }

    public void setValueUrlColor(int i16) {
    }

    public JsonRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.W1 = new b(this);
        setLayoutManager(new LinearLayoutManager(getContext()));
    }
}
