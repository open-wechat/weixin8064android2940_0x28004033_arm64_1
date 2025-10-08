package com.tencent.mm.plugin.ipcall.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import java.math.BigDecimal;
import java.text.DecimalFormat;

/* loaded from: classes10.dex */
public class IPCallDynamicTextView extends TextView {

    /* renamed from: d, reason: collision with root package name */
    public double f134139d;

    /* renamed from: e, reason: collision with root package name */
    public String f134140e;

    /* renamed from: f, reason: collision with root package name */
    public double f134141f;

    /* renamed from: g, reason: collision with root package name */
    public double f134142g;

    /* renamed from: h, reason: collision with root package name */
    public final int f134143h;

    /* renamed from: i, reason: collision with root package name */
    public final int f134144i;

    /* renamed from: m, reason: collision with root package name */
    public final DecimalFormat f134145m;

    /* renamed from: n, reason: collision with root package name */
    public String f134146n;

    /* renamed from: o, reason: collision with root package name */
    public String f134147o;

    /* renamed from: p, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f134148p;

    public IPCallDynamicTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f134143h = 4000;
        this.f134144i = 50;
        this.f134145m = new DecimalFormat("0.00");
        this.f134146n = "";
        this.f134147o = "";
        this.f134148p = new t1(this);
        getViewTreeObserver().addOnGlobalLayoutListener(new u1(this));
    }

    public static void a(IPCallDynamicTextView iPCallDynamicTextView, double d16) {
        if (d16 == iPCallDynamicTextView.f134142g) {
            iPCallDynamicTextView.setText(iPCallDynamicTextView.f134140e);
            return;
        }
        iPCallDynamicTextView.setText(iPCallDynamicTextView.f134146n + iPCallDynamicTextView.f134145m.format(d16) + iPCallDynamicTextView.f134147o);
    }

    public void b(String str, String str2) throws NumberFormatException {
        if (str == null || str.length() <= 0 || str2 == null || str2.length() <= 0) {
            setText(str2);
            return;
        }
        String str3 = "";
        for (int i16 = 0; i16 < str.length() && !Character.isDigit(str.charAt(i16)); i16++) {
            try {
                str3 = str3 + str.charAt(i16);
            } catch (NumberFormatException unused) {
                setText(str2);
                return;
            }
        }
        String str4 = "";
        for (int length = str.length() - 1; length > 0 && !Character.isDigit(str.charAt(length)); length--) {
            str4 = str4 + str.charAt(length);
        }
        this.f134141f = Double.parseDouble(str.substring(str3.length(), str.length() - str4.length()));
        this.f134146n = "";
        for (int i17 = 0; i17 < str2.length() && !Character.isDigit(str2.charAt(i17)); i17++) {
            this.f134146n += str2.charAt(i17);
        }
        this.f134147o = "";
        for (int length2 = str2.length() - 1; length2 > 0 && !Character.isDigit(str2.charAt(length2)); length2--) {
            this.f134147o += str2.charAt(length2);
        }
        try {
            double d16 = Double.parseDouble(str2.substring(this.f134146n.length(), str2.length() - this.f134147o.length()));
            this.f134142g = d16;
            this.f134140e = str2;
            double d17 = (d16 - this.f134141f) / (this.f134143h / this.f134144i);
            this.f134139d = d17;
            if (d17 == 0.0d) {
                setText(str2);
                return;
            }
            this.f134139d = new BigDecimal(this.f134139d).setScale(2, 4).doubleValue();
            if (isShown()) {
                this.f134148p.sendEmptyMessage(1);
            }
        } catch (NumberFormatException unused2) {
            setText(str2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        getMeasuredHeight();
    }

    public void setLocHeight(int i16) {
    }

    public IPCallDynamicTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f134143h = 4000;
        this.f134144i = 50;
        this.f134145m = new DecimalFormat("0.00");
        this.f134146n = "";
        this.f134147o = "";
        this.f134148p = new t1(this);
        getViewTreeObserver().addOnGlobalLayoutListener(new u1(this));
    }
}
