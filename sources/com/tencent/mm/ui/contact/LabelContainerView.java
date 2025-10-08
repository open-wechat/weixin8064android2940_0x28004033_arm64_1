package com.tencent.mm.ui.contact;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.tencent.mm.ui.base.MMTagPanelScrollView;

/* loaded from: classes7.dex */
public class LabelContainerView extends MMTagPanelScrollView {

    /* renamed from: g, reason: collision with root package name */
    public boolean f193514g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f193515h;

    /* renamed from: i, reason: collision with root package name */
    public float f193516i;

    /* renamed from: m, reason: collision with root package name */
    public float f193517m;

    /* renamed from: n, reason: collision with root package name */
    public int f193518n;

    /* renamed from: o, reason: collision with root package name */
    public float f193519o;

    /* renamed from: p, reason: collision with root package name */
    public float f193520p;

    /* renamed from: q, reason: collision with root package name */
    public l4 f193521q;

    public LabelContainerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f193514g = true;
        this.f193515h = false;
        int scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.f193518n = scaledTouchSlop * scaledTouchSlop;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z16 = (action & 255) == 6;
        int actionIndex = z16 ? motionEvent.getActionIndex() : -1;
        int pointerCount = motionEvent.getPointerCount();
        float x16 = 0.0f;
        float y16 = 0.0f;
        for (int i16 = 0; i16 < pointerCount; i16++) {
            if (actionIndex != i16) {
                x16 += motionEvent.getX(i16);
                y16 += motionEvent.getY(i16);
            }
        }
        if (z16) {
            pointerCount--;
        }
        float f16 = pointerCount;
        float f17 = x16 / f16;
        float f18 = y16 / f16;
        if (action == 0) {
            this.f193519o = f17;
            this.f193520p = f18;
        } else if (action == 2) {
            int i17 = (int) (f17 - this.f193519o);
            int i18 = (int) (f18 - this.f193520p);
            if ((i17 * i17) + (i18 * i18) > this.f193518n) {
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0066  */
    @Override // android.widget.ScrollView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r11) {
        /*
            r10 = this;
            int r0 = r11.getAction()
            r1 = r0 & 255(0xff, float:3.57E-43)
            r2 = 6
            r3 = 0
            r4 = 1
            if (r1 != r2) goto Ld
            r1 = r4
            goto Le
        Ld:
            r1 = r3
        Le:
            if (r1 == 0) goto L15
            int r2 = r11.getActionIndex()
            goto L16
        L15:
            r2 = -1
        L16:
            int r5 = r11.getPointerCount()
            r6 = 0
            r8 = r3
            r7 = r6
        L1d:
            if (r8 >= r5) goto L2f
            if (r2 != r8) goto L22
            goto L2c
        L22:
            float r9 = r11.getX(r8)
            float r6 = r6 + r9
            float r9 = r11.getY(r8)
            float r7 = r7 + r9
        L2c:
            int r8 = r8 + 1
            goto L1d
        L2f:
            if (r1 == 0) goto L33
            int r5 = r5 + (-1)
        L33:
            float r1 = (float) r5
            float r6 = r6 / r1
            float r7 = r7 / r1
            if (r0 == 0) goto L7a
            if (r0 == r4) goto L66
            r1 = 2
            if (r0 == r1) goto L41
            r1 = 3
            if (r0 == r1) goto L66
            goto L82
        L41:
            boolean r0 = r10.f193515h
            if (r0 != 0) goto L4d
            r10.f193514g = r4
            r10.f193516i = r6
            r10.f193517m = r7
            r10.f193515h = r4
        L4d:
            com.tencent.mm.ui.contact.l4 r0 = r10.f193521q
            if (r0 == 0) goto L54
            r0.b()
        L54:
            float r0 = r10.f193516i
            float r6 = r6 - r0
            int r0 = (int) r6
            float r1 = r10.f193517m
            float r7 = r7 - r1
            int r1 = (int) r7
            int r0 = r0 * r0
            int r1 = r1 * r1
            int r0 = r0 + r1
            int r1 = r10.f193518n
            if (r0 <= r1) goto L82
            r10.f193514g = r3
            goto L82
        L66:
            boolean r0 = r10.f193514g
            if (r0 != 0) goto L6e
            boolean r0 = r10.f193515h
            if (r0 != 0) goto L75
        L6e:
            com.tencent.mm.ui.contact.l4 r0 = r10.f193521q
            if (r0 == 0) goto L75
            r0.a()
        L75:
            r10.f193514g = r4
            r10.f193515h = r3
            goto L82
        L7a:
            r10.f193514g = r4
            r10.f193516i = r6
            r10.f193517m = r7
            r10.f193515h = r4
        L82:
            boolean r11 = super.onTouchEvent(r11)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.contact.LabelContainerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setOnLabelContainerListener(l4 l4Var) {
        this.f193521q = l4Var;
    }

    public LabelContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f193514g = true;
        this.f193515h = false;
        int scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.f193518n = scaledTouchSlop * scaledTouchSlop;
    }
}
