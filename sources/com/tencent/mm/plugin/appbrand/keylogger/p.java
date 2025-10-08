package com.tencent.mm.plugin.appbrand.keylogger;

import android.view.ScaleGestureDetector;

/* loaded from: classes8.dex */
public class p extends ScaleGestureDetector.SimpleOnScaleGestureListener {

    /* renamed from: d */
    public final /* synthetic */ KeyStepAnalyserDetailActivity f79300d;

    public p(KeyStepAnalyserDetailActivity keyStepAnalyserDetailActivity) {
        this.f79300d = keyStepAnalyserDetailActivity;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        KeyStepAnalyserDetailActivity keyStepAnalyserDetailActivity = this.f79300d;
        if (keyStepAnalyserDetailActivity.f79239g == null) {
            return true;
        }
        keyStepAnalyserDetailActivity.f79245p = scaleGestureDetector.getScaleFactor() * keyStepAnalyserDetailActivity.f79246q;
        float f16 = keyStepAnalyserDetailActivity.f79245p;
        if (f16 > 5.0f || f16 < 0.1f) {
            return true;
        }
        keyStepAnalyserDetailActivity.f79239g.setTranslationX(keyStepAnalyserDetailActivity.f79241i);
        keyStepAnalyserDetailActivity.f79239g.setTranslationY(keyStepAnalyserDetailActivity.f79242m);
        keyStepAnalyserDetailActivity.f79239g.setPivotX(keyStepAnalyserDetailActivity.f79243n);
        keyStepAnalyserDetailActivity.f79239g.setPivotY(keyStepAnalyserDetailActivity.f79244o);
        keyStepAnalyserDetailActivity.f79239g.setScaleX(keyStepAnalyserDetailActivity.f79245p);
        keyStepAnalyserDetailActivity.f79239g.setScaleY(keyStepAnalyserDetailActivity.f79245p);
        keyStepAnalyserDetailActivity.f79246q = keyStepAnalyserDetailActivity.f79245p;
        return false;
    }
}
