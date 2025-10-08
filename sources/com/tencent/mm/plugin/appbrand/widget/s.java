package com.tencent.mm.plugin.appbrand.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public class s extends TextView implements c41.j, w71.h {

    /* renamed from: d, reason: collision with root package name */
    public boolean f86831d;

    /* renamed from: e, reason: collision with root package name */
    public pe1.a f86832e;

    public s(Context context) {
        super(com.tencent.mm.plugin.appbrand.jsapi.coverview.d.a(context));
        setIncludeFontPadding(false);
        setLineSpacing(0.0f, 1.0f);
        setSpannableFactory(new r(this));
    }

    @Override // c41.j
    public boolean a() {
        return this.f86831d;
    }

    @Override // w71.h
    public void setFakeBoldText(boolean z16) {
        getPaint().setFakeBoldText(z16);
    }

    @Override // w71.h
    public void setFontFamily(Typeface typeface) {
        setTypeface(typeface, 0);
    }

    @Override // w71.h
    public void setFontWeight(int i16) {
        if (Build.VERSION.SDK_INT >= 28) {
            setTypeface(Typeface.create(Typeface.DEFAULT, i16, false), 0);
        } else {
            m2.e("luggage.AppBrandTextView", "not support setFontWeight", null);
        }
    }

    public void setInterceptEvent(boolean z16) {
        this.f86831d = z16;
    }

    @Override // android.widget.TextView, w71.h
    public void setLineHeight(int i16) {
        if (this.f86832e == null) {
            this.f86832e = new pe1.a(i16, 17);
        }
        if (this.f86832e.f326740d != Math.round((float) i16)) {
            invalidate();
        }
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (bufferType == TextView.BufferType.NORMAL) {
            bufferType = TextView.BufferType.SPANNABLE;
        }
        super.setText(charSequence, bufferType);
    }
}
