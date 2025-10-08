package com.tencent.mm.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import y45.a2;
import y45.y1;
import y45.z1;

/* loaded from: classes3.dex */
public class MMTextView extends TextView {

    /* renamed from: d */
    public boolean f197970d;

    /* renamed from: e */
    public a2 f197971e;

    /* renamed from: f */
    public GestureDetector f197972f;

    /* renamed from: g */
    public boolean f197973g;

    public MMTextView(Context context) {
        super(context);
        this.f197970d = false;
        this.f197971e = null;
        this.f197972f = null;
        this.f197973g = false;
        a();
    }

    public final void a() {
        this.f197972f = new GestureDetector(getContext(), new y1(this), new Handler(Looper.getMainLooper()));
    }

    @Override // android.widget.TextView, android.view.View
    public void cancelLongPress() {
        this.f197970d = true;
        super.cancelLongPress();
    }

    @Override // android.widget.TextView, android.view.View
    public int getBaseline() {
        try {
            return super.getBaseline();
        } catch (Throwable th6) {
            m2.n("MicroMsg.MMTextView", th6, "", new Object[0]);
            return -1;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        try {
            super.onDraw(canvas);
        } catch (Throwable th6) {
            m2.n("MicroMsg.MMTextView", th6, "", new Object[0]);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i16, int i17) {
        try {
            super.onMeasure(i16, i17);
        } catch (Throwable th6) {
            m2.n("MicroMsg.MMTextView", th6, "", new Object[0]);
        }
    }

    @Override // android.widget.TextView, android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        try {
            return super.onPreDraw();
        } catch (Throwable unused) {
            return true;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        GestureDetector gestureDetector;
        int action = motionEvent.getAction();
        boolean zOnTouchEvent = false;
        if (action == 1 && this.f197970d) {
            return true;
        }
        if (action == 0) {
            this.f197970d = false;
        }
        if (this.f197971e != null && (gestureDetector = this.f197972f) != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(motionEvent);
            Collections.reverse(arrayList);
            ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/ui/widget/MMTextView", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
            zOnTouchEvent = gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0));
            ie0.a.g(gestureDetector, zOnTouchEvent, "com/tencent/mm/ui/widget/MMTextView", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        }
        return !zOnTouchEvent ? super.onTouchEvent(motionEvent) : zOnTouchEvent;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean performLongClick() {
        this.f197970d = true;
        return super.performLongClick();
    }

    public void setMMTextViewCallBack(z1 z1Var) {
        if (this.f197973g || z1Var == null) {
            return;
        }
        this.f197973g = true;
    }

    public void setOnDoubleClickLitsener(a2 a2Var) {
        this.f197971e = a2Var;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
    }

    public MMTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f197970d = false;
        this.f197971e = null;
        this.f197972f = null;
        this.f197973g = false;
        a();
    }

    public MMTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f197970d = false;
        this.f197971e = null;
        this.f197972f = null;
        this.f197973g = false;
        a();
    }
}
