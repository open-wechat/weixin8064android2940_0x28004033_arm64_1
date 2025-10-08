package com.tencent.mm.plugin.appbrand.utils;

import android.content.Context;
import android.view.OrientationEventListener;

/* loaded from: classes8.dex */
public class g4 extends OrientationEventListener {

    /* renamed from: a, reason: collision with root package name */
    public e4 f85206a;

    /* renamed from: b, reason: collision with root package name */
    public int f85207b;

    /* renamed from: c, reason: collision with root package name */
    public final f4 f85208c;

    public g4(Context context, f4 f4Var) {
        super(com.tencent.mm.plugin.appbrand.jsapi.coverview.d.a(context));
        this.f85206a = e4.NONE;
        this.f85207b = 45;
        this.f85208c = f4Var;
    }

    @Override // android.view.OrientationEventListener
    public void disable() {
        super.disable();
        this.f85206a = e4.NONE;
    }

    @Override // android.view.OrientationEventListener
    public void enable() {
        super.enable();
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i16) {
        if (i16 == -1) {
            return;
        }
        e4 e4Var = this.f85206a;
        int i17 = this.f85207b;
        e4 e4Var2 = ((i16 < 360 - i17 || i16 >= 360) && (i16 < 0 || i16 > i17 + 0)) ? (i16 < 270 - i17 || i16 > i17 + 270) ? (i16 < 180 - i17 || i16 > i17 + 180) ? (i16 < 90 - i17 || i16 > i17 + 90) ? e4Var : e4.REVERSE_LANDSCAPE : e4.REVERSE_PORTRAIT : e4.LANDSCAPE : e4.PORTRAIT;
        if (e4Var2 != e4Var) {
            f4 f4Var = this.f85208c;
            if (f4Var != null && e4Var != e4.NONE) {
                f4Var.a(e4Var, e4Var2);
            }
            this.f85206a = e4Var2;
        }
    }
}
