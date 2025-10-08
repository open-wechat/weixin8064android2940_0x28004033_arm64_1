package com.tencent.mm.ui.tools;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public class CustomFitTextView extends TextView {

    /* renamed from: d, reason: collision with root package name */
    public Paint f196809d;

    /* renamed from: e, reason: collision with root package name */
    public String f196810e;

    /* renamed from: f, reason: collision with root package name */
    public final Rect f196811f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f196812g;

    /* renamed from: h, reason: collision with root package name */
    public int f196813h;

    /* renamed from: i, reason: collision with root package name */
    public int f196814i;

    /* renamed from: m, reason: collision with root package name */
    public Drawable f196815m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f196816n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f196817o;

    /* renamed from: p, reason: collision with root package name */
    public int f196818p;

    public CustomFitTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f196811f = new Rect();
        this.f196812g = new LinkedList();
        this.f196817o = true;
        this.f196818p = 0;
    }

    public final int a() {
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        LinkedList linkedList = this.f196812g;
        return ((int) ((linkedList.size() * ((fontMetrics.bottom - fontMetrics.top) + fontMetrics.leading)) + getPaddingTop() + getPaddingBottom())) + (Math.max(0, linkedList.size() - 1) * this.f196818p);
    }

    public final int b(String str, int i16, int i17, int i18, int i19) {
        if (i17 <= i16) {
            return i16 + 1;
        }
        float f16 = i18;
        float f17 = i19;
        if (getPaint().measureText(str, i16, i17) + f16 < f17) {
            return i17;
        }
        int length = str.length();
        while (getPaint().measureText(str, i16, i17) + f16 > f17) {
            i17 = (i17 + i16) >> 1;
        }
        while (i17 <= length && getPaint().measureText(str, i16, i17) + f16 < f17) {
            i17++;
        }
        int iMin = Math.min(length, i17) - 1;
        int i26 = iMin;
        while (i26 >= 0 && com.tencent.mm.sdk.platformtools.x8.y0(str.charAt(i26))) {
            i26--;
        }
        return (i26 < 0 || i26 == iMin) ? i17 - 1 : i26 + 1;
    }

    public final boolean c(String str, int i16) {
        if (!this.f196817o || i16 <= 0 || str == null || "".equals(str)) {
            return false;
        }
        LinkedList linkedList = this.f196812g;
        linkedList.clear();
        int length = str.length();
        int paddingLeft = (i16 - getPaddingLeft()) - getPaddingRight();
        int intrinsicWidth = this.f196816n ? this.f196815m.getIntrinsicWidth() : 0;
        float fMeasureText = getPaint().measureText(str, 0, length) + intrinsicWidth;
        int iCeil = this.f196813h;
        if (Float.compare(fMeasureText, iCeil * paddingLeft) < 0) {
            iCeil = (int) Math.ceil(fMeasureText / paddingLeft);
        }
        int i17 = iCeil;
        int i18 = 0;
        for (int i19 = 0; i19 < i17; i19++) {
            if (i19 == i17 - 1) {
                String strTrim = str.substring(i18, b(str, i18, length, intrinsicWidth, paddingLeft)).trim();
                if (linkedList != null && strTrim != null && !"".equals(strTrim)) {
                    linkedList.add(strTrim);
                }
            } else {
                int iB = b(str, i18, length, 0, paddingLeft);
                String strTrim2 = str.substring(i18, iB).trim();
                if (linkedList != null && strTrim2 != null && !"".equals(strTrim2)) {
                    linkedList.add(strTrim2);
                }
                if (iB >= length) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CustomFitTextView", "not match last line, but match text length end", null);
                    return true;
                }
                i18 = iB;
            }
        }
        return true;
    }

    public void d(String str, int i16, boolean z16, int i17, int i18) {
        this.f196813h = i16;
        this.f196810e = str;
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CustomFitTextView", "ori text is null", null);
            this.f196810e = "";
        }
        if (this.f196813h <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CustomFitTextView", "maxLines is invalid", null);
            this.f196813h = 2;
        }
        this.f196818p = getResources().getDimensionPixelSize(R.dimen.f36380f);
        this.f196816n = z16;
        this.f196814i = i17;
        if (z16) {
            this.f196815m = getResources().getDrawable(this.f196814i);
        }
        Paint paint = new Paint();
        this.f196809d = paint;
        paint.set(getPaint());
        this.f196809d.setAntiAlias(true);
        this.f196809d.setColor(i18);
        c(this.f196810e, getWidth());
        setHeight(Math.max(a(), is4.a.b(getContext(), 32)));
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        String str;
        if (!this.f196817o || (str = this.f196810e) == null || "".equals(str)) {
            return;
        }
        LinkedList linkedList = this.f196812g;
        if (linkedList.size() == 0) {
            return;
        }
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        float f16 = fontMetrics.descent - fontMetrics.ascent;
        float paddingLeft = getPaddingLeft();
        float paddingTop = getPaddingTop();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            paddingTop += fontMetrics.leading + f16;
            canvas.drawText(str2, paddingLeft, paddingTop, this.f196809d);
        }
        if (this.f196816n) {
            TextPaint paint = getPaint();
            String str3 = (String) linkedList.getLast();
            int length = ((String) linkedList.getLast()).length();
            Rect rect = this.f196811f;
            paint.getTextBounds(str3, 0, length, rect);
            int paddingLeft2 = getPaddingLeft() + rect.right;
            int intrinsicWidth = this.f196815m.getIntrinsicWidth() + paddingLeft2;
            int i16 = (int) ((paddingTop - f16) - fontMetrics.leading);
            this.f196815m.setBounds(paddingLeft2, i16, intrinsicWidth, this.f196815m.getIntrinsicHeight() + i16);
            this.f196815m.draw(canvas);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        int size = View.MeasureSpec.getSize(i16);
        int iB = is4.a.b(getContext(), 32);
        if (c(this.f196810e, size)) {
            iB = Math.max(a(), iB);
        }
        setMeasuredDimension(size, iB);
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        boolean z16 = (i16 == i18 && i17 == i19) ? false : true;
        this.f196817o = z16;
        if (z16) {
            c(this.f196810e, i16);
        }
    }

    public CustomFitTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f196811f = new Rect();
        this.f196812g = new LinkedList();
        this.f196817o = true;
        this.f196818p = 0;
    }
}
