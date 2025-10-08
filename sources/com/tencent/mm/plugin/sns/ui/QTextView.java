package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes7.dex */
public class QTextView extends View {

    /* renamed from: d */
    public TextPaint f156843d;

    /* renamed from: e */
    public String f156844e;

    /* renamed from: f */
    public int f156845f;

    /* renamed from: g */
    public String f156846g;

    /* renamed from: h */
    public String f156847h;

    /* renamed from: i */
    public int f156848i;

    /* renamed from: m */
    public boolean f156849m;

    /* renamed from: n */
    public int f156850n;

    /* renamed from: o */
    public boolean f156851o;

    /* renamed from: p */
    public boolean f156852p;

    /* renamed from: q */
    public a8 f156853q;

    /* renamed from: r */
    public a8 f156854r;

    /* renamed from: s */
    public final Context f156855s;

    /* renamed from: t */
    public int f156856t;

    /* renamed from: u */
    public int f156857u;

    static {
        new HashMap();
    }

    public QTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f156844e = "";
        this.f156856t = -1;
        this.f156857u = 0;
        this.f156855s = context;
        b();
    }

    public final int a(int i16) {
        SnsMethodCalculate.markStartTimeMs("breakWidth", "com.tencent.mm.plugin.sns.ui.QTextView");
        if (this.f156852p) {
            a8 a8Var = this.f156853q;
            int i17 = a8.f157996h;
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.QTextView$LineBreaker");
            String str = a8Var.f158003g;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.QTextView$LineBreaker");
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                a8 a8Var2 = this.f156853q;
                String str2 = this.f156844e;
                int paddingLeft = (i16 - getPaddingLeft()) - getPaddingRight();
                TextPaint textPaint = this.f156843d;
                a8Var2.getClass();
                SnsMethodCalculate.markStartTimeMs("breakText", "com.tencent.mm.plugin.sns.ui.QTextView$LineBreaker");
                int iA = a8Var2.a(str2, null, null, -1, paddingLeft, textPaint);
                SnsMethodCalculate.markEndTimeMs("breakText", "com.tencent.mm.plugin.sns.ui.QTextView$LineBreaker");
                this.f156857u = iA;
            }
        } else {
            a8 a8Var3 = this.f156854r;
            int i18 = a8.f157996h;
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.QTextView$LineBreaker");
            String str3 = a8Var3.f158003g;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.QTextView$LineBreaker");
            if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                this.f156857u = this.f156854r.a(this.f156844e, this.f156846g, this.f156847h, this.f156848i, (i16 - getPaddingLeft()) - getPaddingRight(), this.f156843d);
            }
        }
        int paddingLeft2 = this.f156857u + getPaddingLeft() + getPaddingRight();
        SnsMethodCalculate.markEndTimeMs("breakWidth", "com.tencent.mm.plugin.sns.ui.QTextView");
        return paddingLeft2;
    }

    public final void b() {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.QTextView");
        this.f156852p = false;
        this.f156849m = true;
        this.f156851o = false;
        this.f156848i = -1;
        this.f156846g = "...";
        this.f156847h = "";
        this.f156850n = -16776961;
        this.f156853q = new a8();
        this.f156854r = new a8();
        TextPaint textPaint = new TextPaint();
        this.f156843d = textPaint;
        textPaint.setAntiAlias(true);
        if (this.f156856t == -1) {
            int iD = com.tencent.mm.sdk.platformtools.j.d(this.f156855s, 12.0f);
            this.f156856t = iD;
            this.f156843d.setTextSize(iD);
        } else {
            this.f156843d.setTextSize(13.0f);
        }
        this.f156843d.setColor(-16777216);
        this.f156843d.setTextAlign(Paint.Align.LEFT);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.QTextView");
    }

    public boolean getIsExpanded() {
        SnsMethodCalculate.markStartTimeMs("getIsExpanded", "com.tencent.mm.plugin.sns.ui.QTextView");
        boolean z16 = this.f156852p;
        SnsMethodCalculate.markEndTimeMs("getIsExpanded", "com.tencent.mm.plugin.sns.ui.QTextView");
        return z16;
    }

    public String getText() {
        SnsMethodCalculate.markStartTimeMs("getText", "com.tencent.mm.plugin.sns.ui.QTextView");
        String str = this.f156844e;
        SnsMethodCalculate.markEndTimeMs("getText", "com.tencent.mm.plugin.sns.ui.QTextView");
        return str;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        a8 a8Var;
        List listB;
        SnsMethodCalculate.markStartTimeMs("onDraw", "com.tencent.mm.plugin.sns.ui.QTextView");
        super.onDraw(canvas);
        if (this.f156852p) {
            a8Var = this.f156853q;
            listB = a8Var.b();
        } else {
            a8Var = this.f156854r;
            listB = a8Var.b();
        }
        a8 a8Var2 = a8Var;
        List list = listB;
        float paddingLeft = getPaddingLeft();
        char c16 = 0;
        float paddingTop = getPaddingTop() + (-this.f156845f);
        int i16 = 0;
        while (i16 < list.size()) {
            int[] iArr = (int[]) list.get(i16);
            int i17 = i16;
            canvas.drawText(this.f156844e, iArr[c16], iArr[1] + 1, paddingLeft, paddingTop, (Paint) this.f156843d);
            if (i17 == list.size() - 1) {
                a8Var2.getClass();
                SnsMethodCalculate.markStartTimeMs("getRequiredEllipsis", "com.tencent.mm.plugin.sns.ui.QTextView$LineBreaker");
                boolean z16 = a8Var2.f157997a;
                SnsMethodCalculate.markEndTimeMs("getRequiredEllipsis", "com.tencent.mm.plugin.sns.ui.QTextView$LineBreaker");
                if (z16) {
                    String str = this.f156846g;
                    SnsMethodCalculate.markStartTimeMs("getLengthLastEllipsizedLine", "com.tencent.mm.plugin.sns.ui.QTextView$LineBreaker");
                    float f16 = a8Var2.f157999c;
                    SnsMethodCalculate.markEndTimeMs("getLengthLastEllipsizedLine", "com.tencent.mm.plugin.sns.ui.QTextView$LineBreaker");
                    canvas.drawText(str, f16 + paddingLeft, paddingTop, this.f156843d);
                    if (this.f156849m) {
                        int color = this.f156843d.getColor();
                        this.f156843d.setColor(this.f156850n);
                        if (this.f156851o) {
                            String str2 = this.f156847h;
                            float width = canvas.getWidth();
                            SnsMethodCalculate.markStartTimeMs("getLengthEllipsisMore", "com.tencent.mm.plugin.sns.ui.QTextView$LineBreaker");
                            float f17 = a8Var2.f158001e;
                            SnsMethodCalculate.markEndTimeMs("getLengthEllipsisMore", "com.tencent.mm.plugin.sns.ui.QTextView$LineBreaker");
                            canvas.drawText(str2, width - ((f17 + getPaddingRight()) + getPaddingLeft()), paddingTop, this.f156843d);
                        } else {
                            String str3 = this.f156847h;
                            SnsMethodCalculate.markStartTimeMs("getLengthLastEllipsizedLinePlusEllipsis", "com.tencent.mm.plugin.sns.ui.QTextView$LineBreaker");
                            float f18 = a8Var2.f157999c + a8Var2.f158000d;
                            SnsMethodCalculate.markEndTimeMs("getLengthLastEllipsizedLinePlusEllipsis", "com.tencent.mm.plugin.sns.ui.QTextView$LineBreaker");
                            canvas.drawText(str3, f18 + paddingLeft, paddingTop, this.f156843d);
                        }
                        this.f156843d.setColor(color);
                    }
                }
            }
            paddingTop += (-this.f156845f) + this.f156843d.descent();
            if (paddingTop > canvas.getHeight()) {
                break;
            }
            i16 = i17 + 1;
            c16 = 0;
        }
        SnsMethodCalculate.markEndTimeMs("onDraw", "com.tencent.mm.plugin.sns.ui.QTextView");
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ui.QTextView");
        SnsMethodCalculate.markStartTimeMs("measureWidth", "com.tencent.mm.plugin.sns.ui.QTextView");
        int mode = View.MeasureSpec.getMode(i16);
        int size = View.MeasureSpec.getSize(i16);
        if (mode == 1073741824) {
            a(size);
        } else if (mode == Integer.MIN_VALUE) {
            size = Math.min(a(size), size);
        } else {
            a(size);
            size = 0;
        }
        SnsMethodCalculate.markEndTimeMs("measureWidth", "com.tencent.mm.plugin.sns.ui.QTextView");
        SnsMethodCalculate.markStartTimeMs("measureHeight", "com.tencent.mm.plugin.sns.ui.QTextView");
        int mode2 = View.MeasureSpec.getMode(i17);
        int size2 = View.MeasureSpec.getSize(i17);
        this.f156845f = (int) this.f156843d.ascent();
        if (mode2 != 1073741824) {
            int size3 = ((this.f156852p ? ((ArrayList) this.f156853q.b()).size() : ((ArrayList) this.f156854r.b()).size()) * ((int) ((-this.f156845f) + this.f156843d.descent()))) + getPaddingTop() + getPaddingBottom();
            size2 = mode2 == Integer.MIN_VALUE ? Math.min(size3, size2) : size3;
        }
        SnsMethodCalculate.markEndTimeMs("measureHeight", "com.tencent.mm.plugin.sns.ui.QTextView");
        setMeasuredDimension(size, size2);
        SnsMethodCalculate.markEndTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ui.QTextView");
    }

    public void setColorEllpsizeMore(int i16) {
        SnsMethodCalculate.markStartTimeMs("setColorEllpsizeMore", "com.tencent.mm.plugin.sns.ui.QTextView");
        this.f156850n = i16;
        SnsMethodCalculate.markEndTimeMs("setColorEllpsizeMore", "com.tencent.mm.plugin.sns.ui.QTextView");
    }

    public void setDrawEllipsizeMoreString(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setDrawEllipsizeMoreString", "com.tencent.mm.plugin.sns.ui.QTextView");
        this.f156849m = z16;
        SnsMethodCalculate.markEndTimeMs("setDrawEllipsizeMoreString", "com.tencent.mm.plugin.sns.ui.QTextView");
    }

    public void setEllipsis(String str) {
        SnsMethodCalculate.markStartTimeMs("setEllipsis", "com.tencent.mm.plugin.sns.ui.QTextView");
        this.f156846g = str;
        SnsMethodCalculate.markEndTimeMs("setEllipsis", "com.tencent.mm.plugin.sns.ui.QTextView");
    }

    public void setEllipsisMore(String str) {
        SnsMethodCalculate.markStartTimeMs("setEllipsisMore", "com.tencent.mm.plugin.sns.ui.QTextView");
        this.f156847h = str;
        SnsMethodCalculate.markEndTimeMs("setEllipsisMore", "com.tencent.mm.plugin.sns.ui.QTextView");
    }

    public void setMaxLines(int i16) {
        SnsMethodCalculate.markStartTimeMs("setMaxLines", "com.tencent.mm.plugin.sns.ui.QTextView");
        this.f156848i = i16;
        SnsMethodCalculate.markEndTimeMs("setMaxLines", "com.tencent.mm.plugin.sns.ui.QTextView");
    }

    public void setRightAlignEllipsizeMoreString(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setRightAlignEllipsizeMoreString", "com.tencent.mm.plugin.sns.ui.QTextView");
        this.f156851o = z16;
        SnsMethodCalculate.markEndTimeMs("setRightAlignEllipsizeMoreString", "com.tencent.mm.plugin.sns.ui.QTextView");
    }

    public void setText(String str) {
        SnsMethodCalculate.markStartTimeMs("setText", "com.tencent.mm.plugin.sns.ui.QTextView");
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f156844e)) {
            this.f156844e = "";
        }
        this.f156844e = str;
        a8 a8Var = this.f156853q;
        int i16 = a8.f157996h;
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.QTextView$LineBreaker");
        a8Var.f158003g = "";
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.QTextView$LineBreaker");
        a8 a8Var2 = this.f156854r;
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.QTextView$LineBreaker");
        a8Var2.f158003g = "";
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.QTextView$LineBreaker");
        requestLayout();
        invalidate();
        SnsMethodCalculate.markEndTimeMs("setText", "com.tencent.mm.plugin.sns.ui.QTextView");
    }

    public void setTextColor(int i16) {
        SnsMethodCalculate.markStartTimeMs("setTextColor", "com.tencent.mm.plugin.sns.ui.QTextView");
        this.f156843d.setColor(i16);
        invalidate();
        SnsMethodCalculate.markEndTimeMs("setTextColor", "com.tencent.mm.plugin.sns.ui.QTextView");
    }

    public void setTextSize(int i16) {
        SnsMethodCalculate.markStartTimeMs("setTextSize", "com.tencent.mm.plugin.sns.ui.QTextView");
        this.f156843d.setTextSize(i16);
        requestLayout();
        invalidate();
        SnsMethodCalculate.markEndTimeMs("setTextSize", "com.tencent.mm.plugin.sns.ui.QTextView");
    }

    public QTextView(Context context) {
        super(context);
        this.f156844e = "";
        this.f156856t = -1;
        this.f156857u = 0;
        this.f156855s = context;
        b();
    }
}
