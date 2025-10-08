package com.tencent.mm.ui.widget.picker;

import android.content.Context;
import java.util.Locale;

/* loaded from: classes14.dex */
public abstract class s0 implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public YADatePicker f198925a;

    /* renamed from: b, reason: collision with root package name */
    public Context f198926b;

    /* renamed from: c, reason: collision with root package name */
    public Locale f198927c;

    public s0(YADatePicker yADatePicker, Context context) {
        this.f198925a = yADatePicker;
        this.f198926b = context;
        a(Locale.getDefault());
    }

    public abstract void a(Locale locale);
}
