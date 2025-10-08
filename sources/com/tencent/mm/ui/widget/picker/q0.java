package com.tencent.mm.ui.widget.picker;

import android.widget.NumberPicker;
import java.util.Formatter;
import java.util.Locale;

/* loaded from: classes8.dex */
public final class q0 implements NumberPicker.Formatter {

    /* renamed from: a, reason: collision with root package name */
    public final StringBuilder f198919a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f198920b;

    /* renamed from: c, reason: collision with root package name */
    public char f198921c;

    /* renamed from: d, reason: collision with root package name */
    public Formatter f198922d;

    public q0() {
        StringBuilder sb6 = new StringBuilder();
        this.f198919a = sb6;
        this.f198920b = new Object[1];
        this.f198922d = new Formatter(sb6, Locale.getDefault());
        this.f198921c = '0';
    }

    @Override // android.widget.NumberPicker.Formatter
    public String format(int i16) {
        Locale locale = Locale.getDefault();
        char c16 = this.f198921c;
        StringBuilder sb6 = this.f198919a;
        if (c16 != '0') {
            this.f198922d = new Formatter(sb6, locale);
            this.f198921c = '0';
        }
        Integer numValueOf = Integer.valueOf(i16);
        Object[] objArr = this.f198920b;
        objArr[0] = numValueOf;
        sb6.delete(0, sb6.length());
        this.f198922d.format("%02d", objArr);
        return this.f198922d.toString();
    }
}
