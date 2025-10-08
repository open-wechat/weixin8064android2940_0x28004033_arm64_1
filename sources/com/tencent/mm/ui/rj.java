package com.tencent.mm.ui;

import android.graphics.Rect;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.util.List;

/* loaded from: classes8.dex */
public class rj implements View.OnApplyWindowInsetsListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f196559d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f196560e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ck f196561f;

    public rj(int i16, View view, ck ckVar) {
        this.f196559d = i16;
        this.f196560e = view;
        this.f196561f = ckVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        DisplayCutout displayCutout;
        List<Rect> boundingRects;
        synchronized (oj.f196305e) {
            oj.f196303c.put(this.f196559d, this.f196560e.getRootWindowInsets());
            if (this.f196560e.getRootWindowInsets() != null && (displayCutout = this.f196560e.getRootWindowInsets().getDisplayCutout()) != null && (boundingRects = displayCutout.getBoundingRects()) != null && boundingRects.size() > 0) {
                oj.f196302b = true;
                com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putBoolean("has_cutout", oj.f196302b);
            }
        }
        this.f196561f.d(this);
        return windowInsets;
    }
}
