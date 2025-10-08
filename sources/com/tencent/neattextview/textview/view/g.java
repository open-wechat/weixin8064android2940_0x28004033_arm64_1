package com.tencent.neattextview.textview.view;

import android.text.TextPaint;

/* loaded from: classes12.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final TextPaint f201825d;

    /* renamed from: e, reason: collision with root package name */
    public final String f201826e;

    /* renamed from: f, reason: collision with root package name */
    public float[] f201827f;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f201828g;

    public g(String str, TextPaint textPaint) {
        TextPaint textPaint2 = new TextPaint();
        this.f201825d = textPaint2;
        this.f201828g = false;
        textPaint2.set(textPaint);
        this.f201826e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        float[] fArr = new float[this.f201826e.length()];
        this.f201827f = fArr;
        this.f201825d.getTextWidths(this.f201826e, fArr);
        this.f201828g = true;
    }
}
