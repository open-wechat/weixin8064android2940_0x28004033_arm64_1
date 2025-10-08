package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.TypedValue;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Objects;

/* loaded from: classes12.dex */
public class b implements w71.h {

    /* renamed from: i */
    public static final ThreadLocal f75953i = new a();

    /* renamed from: d */
    public final TextPaint f75954d;

    /* renamed from: e */
    public final Resources f75955e;

    /* renamed from: f */
    public final xg0.e f75956f;

    /* renamed from: g */
    public CharSequence f75957g;

    /* renamed from: h */
    public pe1.a f75958h;

    public b(Resources resources, int i16) {
        this.f75957g = "";
        this.f75955e = resources;
        TextPaint textPaint = (TextPaint) f75953i.get();
        Objects.requireNonNull(textPaint);
        this.f75954d = textPaint;
        this.f75957g = "";
        xg0.e eVarC = xg0.e.c();
        eVarC.f423328b = "";
        eVarC.f423329c = 0;
        eVarC.f423330d = "".length();
        eVarC.f423331e = textPaint;
        eVarC.f423332f = i16;
        this.f75956f = eVarC;
    }

    public final void a() {
        pe1.a aVar = this.f75958h;
        xg0.e eVar = this.f75956f;
        if (aVar != null) {
            SpannableString spannableString = new SpannableString(this.f75957g);
            spannableString.setSpan(this.f75958h, 0, spannableString.length(), 18);
            eVar.f423328b = spannableString;
            eVar.f423329c = 0;
            eVar.f423330d = spannableString.length();
            return;
        }
        CharSequence charSequence = this.f75957g;
        if (charSequence == null) {
            eVar.getClass();
            return;
        }
        eVar.f423328b = charSequence;
        eVar.f423329c = 0;
        eVar.f423330d = charSequence.length();
    }

    @Override // w71.h
    public float getTextSize() {
        return this.f75954d.getTextSize();
    }

    @Override // w71.h
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        xg0.e eVar = this.f75956f;
        if (truncateAt != null) {
            eVar.f423335i = truncateAt;
        } else {
            eVar.getClass();
        }
    }

    @Override // w71.h
    public void setFakeBoldText(boolean z16) {
        this.f75954d.setFakeBoldText(z16);
    }

    @Override // w71.h
    public void setFontFamily(Typeface typeface) {
        this.f75954d.setTypeface(typeface);
    }

    @Override // w71.h
    public void setFontWeight(int i16) {
        if (Build.VERSION.SDK_INT < 28) {
            m2.e("luggage.JsApiMeasureTextString", "not support setFontWeight", null);
        } else {
            this.f75954d.setTypeface(Typeface.create(Typeface.DEFAULT, i16, false));
        }
    }

    @Override // w71.h
    public void setGravity(int i16) {
        this.f75956f.f423334h = i16;
    }

    @Override // w71.h
    public void setLineHeight(int i16) {
        pe1.a aVar = this.f75958h;
        if (aVar != null) {
            if (!(aVar.f326740d != Math.round((float) i16))) {
                return;
            }
        }
        this.f75958h = new pe1.a(i16, 16);
        a();
    }

    @Override // w71.h
    public void setSingleLine(boolean z16) {
        xg0.e eVar = this.f75956f;
        if (z16) {
            eVar.f423337k = 1;
        } else {
            eVar.f423337k = Integer.MAX_VALUE;
        }
    }

    @Override // w71.h
    public void setText(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (charSequence.equals(this.f75957g)) {
            return;
        }
        this.f75957g = charSequence;
        a();
    }

    @Override // w71.h
    public void setTextColor(int i16) {
        this.f75954d.setColor(i16);
    }

    @Override // w71.h
    public void setTextSize(int i16, float f16) {
        this.f75954d.setTextSize(TypedValue.applyDimension(i16, f16, this.f75955e.getDisplayMetrics()));
    }
}
