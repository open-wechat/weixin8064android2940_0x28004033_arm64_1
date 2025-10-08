package com.tencent.mm.plugin.appbrand.widget.input;

import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.EditText;
import java.util.Locale;

/* loaded from: classes12.dex */
public final class d5 {

    /* renamed from: a, reason: collision with root package name */
    public final EditText f86150a;

    /* renamed from: b, reason: collision with root package name */
    public final String f86151b;

    /* renamed from: c, reason: collision with root package name */
    public final float f86152c;

    /* renamed from: d, reason: collision with root package name */
    public w71.r f86153d;

    /* renamed from: e, reason: collision with root package name */
    public MotionEvent f86154e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f86155f = false;

    /* renamed from: g, reason: collision with root package name */
    public final Runnable f86156g = new b5(this);

    /* renamed from: h, reason: collision with root package name */
    public final Runnable f86157h = new c5(this);

    public d5(EditText editText) {
        this.f86150a = editText;
        this.f86151b = "MicroMsg.AppBrand.InputFakeTapEventEmitter" + String.format(Locale.US, "[%s]", editText.toString());
        this.f86152c = (float) ViewConfiguration.get(editText.getContext()).getScaledTouchSlop();
    }

    public final boolean a(MotionEvent motionEvent, MotionEvent motionEvent2) {
        float x16 = motionEvent.getX(motionEvent.getActionIndex());
        float y16 = motionEvent.getY(motionEvent.getActionIndex());
        float x17 = motionEvent2.getX(motionEvent2.getActionIndex());
        float y17 = motionEvent2.getY(motionEvent2.getActionIndex());
        sd1.a.b(motionEvent);
        sd1.a.b(motionEvent2);
        float fAbs = Math.abs(y17 - y16);
        float f16 = this.f86152c;
        return fAbs <= f16 && Math.abs(x17 - x16) <= f16;
    }

    public final void b() {
        this.f86155f = false;
        Runnable runnable = this.f86156g;
        EditText editText = this.f86150a;
        editText.removeCallbacks(runnable);
        editText.removeCallbacks(this.f86157h);
        this.f86153d = null;
        MotionEvent motionEvent = this.f86154e;
        if (motionEvent != null) {
            motionEvent.recycle();
            this.f86154e = null;
        }
    }
}
