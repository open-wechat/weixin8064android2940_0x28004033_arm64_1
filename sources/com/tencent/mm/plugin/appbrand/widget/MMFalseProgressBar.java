package com.tencent.mm.plugin.appbrand.widget;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.w4;

/* loaded from: classes14.dex */
public class MMFalseProgressBar extends ProgressBar {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f85758i = 0;

    /* renamed from: d, reason: collision with root package name */
    public float f85759d;

    /* renamed from: e, reason: collision with root package name */
    public float f85760e;

    /* renamed from: f, reason: collision with root package name */
    public float f85761f;

    /* renamed from: g, reason: collision with root package name */
    public float f85762g;

    /* renamed from: h, reason: collision with root package name */
    public final q3 f85763h;

    public MMFalseProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MMFalseProgressBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f85759d = 0.0f;
        this.f85763h = new j0(this, Looper.getMainLooper());
        setMax(1000);
        if (w4.A(a3.f181960a)) {
            this.f85760e = 4.0f;
            this.f85761f = 1.0f;
            this.f85762g = 0.3f;
        } else {
            this.f85760e = 2.0f;
            this.f85761f = 0.5f;
            this.f85762g = 0.15f;
        }
    }
}
