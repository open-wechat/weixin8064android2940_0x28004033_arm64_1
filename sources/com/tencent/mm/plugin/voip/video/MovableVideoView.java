package com.tencent.mm.plugin.voip.video;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.ui.oj;
import eo.j0;
import is4.a;
import tw4.u7;

/* loaded from: classes3.dex */
public class MovableVideoView extends OpenGlView {
    public long A;
    public int B;
    public int C;
    public View.OnClickListener D;

    /* renamed from: u, reason: collision with root package name */
    public int f166999u;

    /* renamed from: v, reason: collision with root package name */
    public int f167000v;

    /* renamed from: w, reason: collision with root package name */
    public float f167001w;

    /* renamed from: x, reason: collision with root package name */
    public float f167002x;

    /* renamed from: y, reason: collision with root package name */
    public int f167003y;

    /* renamed from: z, reason: collision with root package name */
    public int f167004z;

    public MovableVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f166999u = km.f31538e;
        this.f167000v = 240;
        this.f167003y = 800;
        this.f167004z = 480;
        this.B = 0;
        this.C = 0;
    }

    @Override // com.tencent.mm.plugin.voip.video.OpenGlView
    public void f(int i16, int i17) {
        this.f166999u = i16;
        this.f167000v = i17;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        if (this.B == 0) {
            this.B = windowManager.getDefaultDisplay().getWidth();
            this.C = windowManager.getDefaultDisplay().getHeight();
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i16, i17);
        layoutParams.addRule(21, -1);
        int iB = a.b(getContext(), 12);
        Context context = getContext();
        Boolean bool = u7.f367813h;
        Rect rect = oj.f196301a;
        int iA = iB + j0.a(context, 25);
        layoutParams.topMargin = iA;
        layoutParams.rightMargin = iA - j0.a(getContext(), 25);
        setLayoutParams(layoutParams);
        this.f167003y = this.C - this.f167000v;
        this.f167004z = this.B - this.f166999u;
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        View.OnClickListener onClickListener;
        motionEvent.getAction();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f167001w = motionEvent.getRawX();
            this.f167002x = motionEvent.getRawY();
            this.A = System.currentTimeMillis();
        } else if (action == 1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j16 = this.A;
            if (j16 != 0 && jCurrentTimeMillis - j16 < 300 && jCurrentTimeMillis - j16 >= 0 && (onClickListener = this.D) != null) {
                onClickListener.onClick(this);
            }
            g0.INSTANCE.c(11079, 2);
        } else if (action == 2) {
            float rawX = motionEvent.getRawX() - this.f167001w;
            float rawY = motionEvent.getRawY() - this.f167002x;
            if (Math.abs(rawX) > 1.0f || Math.abs(rawY) > 1.0f) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
                int i16 = (int) (layoutParams.rightMargin - rawX);
                int i17 = (int) (layoutParams.topMargin + rawY);
                if (i16 < 0) {
                    i16 = 0;
                } else {
                    int i18 = this.f167004z;
                    if (i16 > i18) {
                        i16 = i18;
                    }
                }
                layoutParams.rightMargin = i16;
                if (i17 < 0) {
                    i17 = 0;
                } else {
                    int i19 = this.f167003y;
                    if (i17 > i19) {
                        i17 = i19;
                    }
                }
                layoutParams.topMargin = i17;
                setLayoutParams(layoutParams);
                this.f167001w = motionEvent.getRawX();
                this.f167002x = motionEvent.getRawY();
            }
        }
        return true;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.D = onClickListener;
    }
}
