package com.tencent.mm.plugin.facedetect.views;

import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import nz1.r;
import pz1.v;
import pz1.w;

/* loaded from: classes13.dex */
public class FaceScanRect extends RelativeLayout {

    /* renamed from: d */
    public View f94614d;

    /* renamed from: e */
    public ImageView f94615e;

    /* renamed from: f */
    public ImageView f94616f;

    /* renamed from: g */
    public ImageView f94617g;

    /* renamed from: h */
    public ImageView f94618h;

    /* renamed from: i */
    public ImageView f94619i;

    /* renamed from: m */
    public ImageView f94620m;

    /* renamed from: n */
    public ImageView f94621n;

    /* renamed from: o */
    public ImageView f94622o;

    /* renamed from: p */
    public ImageView[] f94623p;

    /* renamed from: q */
    public ScaleAnimation f94624q;

    /* renamed from: r */
    public ScaleAnimation f94625r;

    /* renamed from: s */
    public ScaleAnimation f94626s;

    /* renamed from: t */
    public ScaleAnimation f94627t;

    /* renamed from: u */
    public TranslateAnimation f94628u;

    /* renamed from: v */
    public w f94629v;

    /* renamed from: w */
    public ViewGroup f94630w;

    /* renamed from: x */
    public View f94631x;

    /* renamed from: y */
    public v f94632y;

    public FaceScanRect(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(Animation.AnimationListener animationListener) {
        v vVar = this.f94632y;
        v vVar2 = v.CLOSED;
        if (vVar == vVar2) {
            m2.s("MicroMsg.FaceScanRect", "hy: already closed", null);
            if (animationListener != null) {
                animationListener.onAnimationEnd(null);
                return;
            }
            return;
        }
        this.f94632y = vVar2;
        int width = getWidth();
        int height = getHeight();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.x0);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.x1);
        int i16 = dimensionPixelSize * 2;
        int i17 = dimensionPixelSize2 * 2;
        float f16 = dimensionPixelSize2;
        float f17 = (((width - i16) - i17) + dimensionPixelSize2) / f16;
        float f18 = (((height - i16) - i17) + dimensionPixelSize2) / f16;
        m2.j("MicroMsg.FaceScanRect", "hy: horizontalScale : %f, verticalScale : %f", Float.valueOf(f17), Float.valueOf(f18));
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, f17, 1.0f, 1.0f, 1, 0.0f, 1, 0.0f);
        this.f94624q = scaleAnimation;
        scaleAnimation.setFillAfter(true);
        this.f94624q.setDuration(1500L);
        this.f94624q.setInterpolator(getContext(), android.R.interpolator.accelerate_decelerate);
        this.f94624q.setAnimationListener(animationListener);
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.0f, f17, 1.0f, 1.0f, 1, 1.0f, 1, 0.0f);
        this.f94625r = scaleAnimation2;
        scaleAnimation2.setFillAfter(true);
        this.f94625r.setDuration(1500L);
        this.f94625r.setInterpolator(getContext(), android.R.interpolator.accelerate_decelerate);
        ScaleAnimation scaleAnimation3 = new ScaleAnimation(1.0f, 1.0f, 1.0f, f18, 1, 0.0f, 1, 0.0f);
        this.f94626s = scaleAnimation3;
        scaleAnimation3.setFillAfter(true);
        this.f94626s.setDuration(1500L);
        this.f94626s.setInterpolator(getContext(), android.R.interpolator.accelerate_decelerate);
        ScaleAnimation scaleAnimation4 = new ScaleAnimation(1.0f, 1.0f, 1.0f, f18, 1, 0.0f, 1, 1.0f);
        this.f94627t = scaleAnimation4;
        scaleAnimation4.setFillAfter(true);
        this.f94627t.setDuration(1500L);
        this.f94627t.setInterpolator(getContext(), android.R.interpolator.accelerate_decelerate);
        this.f94615e.startAnimation(this.f94624q);
        this.f94618h.startAnimation(this.f94627t);
        this.f94619i.startAnimation(this.f94626s);
        this.f94622o.startAnimation(this.f94625r);
        View view = this.f94631x;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/facedetect/views/FaceScanRect", "stopScanLine", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/facedetect/views/FaceScanRect", "stopScanLine", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f94614d.setBackground(null);
        this.f94631x.clearAnimation();
        for (ImageView imageView : this.f94623p) {
            imageView.setBackgroundColor(getResources().getColor(R.color.lp));
        }
    }

    public ViewGroup getCenterHintHolder() {
        return this.f94630w;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        w wVar = this.f94629v;
        if (wVar != null) {
            FaceDetectView faceDetectView = ((r) wVar).f315571a.f94544r;
            RectF rectF = new RectF(r5.f94545s.getLeft(), r5.f94545s.getTop(), r5.f94545s.getRight(), r5.f94545s.getBottom());
            FaceDetectDecorView faceDetectDecorView = faceDetectView.f94584e;
            faceDetectDecorView.f94578e = true;
            faceDetectDecorView.f94579f = true;
            faceDetectDecorView.f94580g = rectF;
            faceDetectDecorView.invalidate();
        }
    }

    public void setOnRefreshRectListener(w wVar) {
        this.f94629v = wVar;
    }

    public FaceScanRect(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f94614d = null;
        this.f94615e = null;
        this.f94616f = null;
        this.f94617g = null;
        this.f94618h = null;
        this.f94619i = null;
        this.f94620m = null;
        this.f94621n = null;
        this.f94622o = null;
        this.f94623p = null;
        this.f94624q = null;
        this.f94625r = null;
        this.f94626s = null;
        this.f94627t = null;
        this.f94628u = null;
        this.f94629v = null;
        this.f94630w = null;
        this.f94631x = null;
        LayoutInflater.from(context).inflate(R.layout.aaj, (ViewGroup) this, true);
        this.f94614d = findViewById(R.id.dom);
        this.f94615e = (ImageView) findViewById(R.id.dok);
        this.f94616f = (ImageView) findViewById(R.id.dol);
        this.f94617g = (ImageView) findViewById(R.id.doh);
        this.f94618h = (ImageView) findViewById(R.id.dog);
        this.f94619i = (ImageView) findViewById(R.id.doj);
        this.f94620m = (ImageView) findViewById(R.id.doi);
        this.f94621n = (ImageView) findViewById(R.id.doe);
        this.f94622o = (ImageView) findViewById(R.id.dof);
        this.f94631x = findViewById(R.id.dn7);
        this.f94630w = (ViewGroup) findViewById(R.id.dmq);
        this.f94623p = new ImageView[]{this.f94615e, this.f94616f, this.f94617g, this.f94618h, this.f94619i, this.f94620m, this.f94621n, this.f94622o};
        this.f94632y = v.INIT;
        TranslateAnimation translateAnimation = new TranslateAnimation(2, 0.0f, 2, 1.0f, 2, 0.0f, 2, 0.0f);
        this.f94628u = translateAnimation;
        translateAnimation.setRepeatCount(-1);
        this.f94628u.setRepeatMode(1);
        this.f94628u.setDuration(1000L);
    }
}
