package com.tencent.mm.plugin.sns.ad.widget.interactionlabel;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import is4.a;
import java.util.ArrayList;
import pw3.l0;
import rv3.p1;
import rv3.q1;

/* loaded from: classes4.dex */
public class SnsAdInteractionLabelView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public Context f153802d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f153803e;

    /* renamed from: f, reason: collision with root package name */
    public ViewGroup f153804f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f153805g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f153806h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f153807i;

    /* renamed from: m, reason: collision with root package name */
    public int f153808m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f153809n;

    /* renamed from: o, reason: collision with root package name */
    public long f153810o;

    /* renamed from: p, reason: collision with root package name */
    public AnimatorSet f153811p;

    /* renamed from: q, reason: collision with root package name */
    public AnimatorSet f153812q;

    /* renamed from: r, reason: collision with root package name */
    public int f153813r;

    /* renamed from: s, reason: collision with root package name */
    public final Handler f153814s;

    public SnsAdInteractionLabelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static void a(SnsAdInteractionLabelView snsAdInteractionLabelView, View view) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
        snsAdInteractionLabelView.getClass();
        SnsMethodCalculate.markStartTimeMs("doDisappearAnim", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
        float fB = a.b(snsAdInteractionLabelView.f153802d, 4);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", 0.0f, fB);
        objectAnimatorOfFloat.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationY", fB, -a.b(snsAdInteractionLabelView.f153802d, 12));
        objectAnimatorOfFloat2.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat3.setDuration(200L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).after(objectAnimatorOfFloat);
        animatorSet.addListener(new q1(snsAdInteractionLabelView, view));
        snsAdInteractionLabelView.f153812q = animatorSet;
        animatorSet.start();
        SnsMethodCalculate.markEndTimeMs("doDisappearAnim", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
    }

    public static void b(SnsAdInteractionLabelView snsAdInteractionLabelView, TextView textView) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
        snsAdInteractionLabelView.getClass();
        SnsMethodCalculate.markStartTimeMs("doAppearAnim", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
        textView.setVisibility(0);
        SnsMethodCalculate.markStartTimeMs("updateText", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
        ArrayList arrayList = snsAdInteractionLabelView.f153807i;
        if (arrayList.size() == 0) {
            textView.setText("");
            SnsMethodCalculate.markEndTimeMs("updateText", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
        } else {
            textView.setText((CharSequence) arrayList.get(snsAdInteractionLabelView.f153808m % arrayList.size()));
            SnsMethodCalculate.markEndTimeMs("updateText", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, "alpha", 0.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        int iB = a.b(snsAdInteractionLabelView.f153802d, 16);
        float f16 = -a.b(snsAdInteractionLabelView.f153802d, 2);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, "translationY", iB, f16);
        objectAnimatorOfFloat2.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(textView, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat3.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(textView, "translationY", f16, 0.0f);
        objectAnimatorOfFloat4.setDuration(200L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).after(objectAnimatorOfFloat);
        animatorSet.play(objectAnimatorOfFloat4).after(objectAnimatorOfFloat3);
        snsAdInteractionLabelView.f153811p = animatorSet;
        animatorSet.start();
        SnsMethodCalculate.markEndTimeMs("doAppearAnim", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
    }

    public final void c() {
        SnsMethodCalculate.markStartTimeMs("resetAnim", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
        try {
            AnimatorSet animatorSet = this.f153812q;
            if (animatorSet != null) {
                animatorSet.end();
            }
            AnimatorSet animatorSet2 = this.f153811p;
            if (animatorSet2 != null) {
                animatorSet2.end();
            }
        } catch (Exception unused) {
        }
        this.f153805g.setVisibility(0);
        this.f153806h.setVisibility(4);
        this.f153805g.setAlpha(1.0f);
        this.f153806h.setAlpha(1.0f);
        this.f153805g.setTranslationY(0.0f);
        this.f153806h.setTranslationY(0.0f);
        SnsMethodCalculate.markEndTimeMs("resetAnim", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
    }

    public void d() {
        SnsMethodCalculate.markStartTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
        if (l0.T(getContext())) {
            SnsMethodCalculate.markEndTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
            return;
        }
        m2.j("SnsAdInteractionLabelView", "--startAnim--", null);
        Handler handler = this.f153814s;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = this.f153807i;
        if (arrayList.size() == 0) {
            this.f153805g.setText("");
            this.f153806h.setText("");
            this.f153809n = true;
            SnsMethodCalculate.markEndTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
            return;
        }
        if (arrayList.size() == 1) {
            c();
            this.f153805g.setText((CharSequence) arrayList.get(0));
            this.f153806h.setText("");
            this.f153809n = true;
            SnsMethodCalculate.markEndTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
            return;
        }
        this.f153809n = false;
        this.f153808m = 0;
        c();
        this.f153805g.setText((CharSequence) arrayList.get(0));
        this.f153806h.setText("");
        handler.sendEmptyMessageDelayed(1, 1800L);
        SnsMethodCalculate.markEndTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        SnsMethodCalculate.markStartTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
        super.onAttachedToWindow();
        m2.j("SnsAdInteractionLabelView", "onAttachedToWindow", null);
        if (this.f153813r != 0) {
            d();
        }
        SnsMethodCalculate.markEndTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
        super.onDetachedFromWindow();
        m2.j("SnsAdInteractionLabelView", "onDetachedFromWindow", null);
        this.f153810o = 0L;
        SnsMethodCalculate.markStartTimeMs("stopAnim", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
        if (l0.T(getContext())) {
            SnsMethodCalculate.markEndTimeMs("stopAnim", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
        } else {
            m2.j("SnsAdInteractionLabelView", "stopAnim", null);
            this.f153809n = true;
            this.f153814s.removeCallbacksAndMessages(null);
            SnsMethodCalculate.markEndTimeMs("stopAnim", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
        }
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        SnsMethodCalculate.markStartTimeMs("onStartTemporaryDetach", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
        SnsMethodCalculate.markEndTimeMs("onStartTemporaryDetach", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
    }

    public SnsAdInteractionLabelView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16, 0);
        this.f153807i = new ArrayList();
        this.f153808m = 0;
        this.f153809n = false;
        this.f153814s = new p1(this, Looper.getMainLooper());
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
        setOrientation(0);
        setGravity(16);
        this.f153802d = context;
        View.inflate(context, R.layout.f45489cp3, this);
        this.f153803e = (TextView) findViewById(R.id.obc);
        this.f153804f = (ViewGroup) findViewById(R.id.f39786v9);
        this.f153805g = (TextView) findViewById(R.id.f39787va);
        TextView textView = (TextView) findViewById(R.id.f39788vb);
        this.f153806h = textView;
        textView.setVisibility(4);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView");
    }
}
