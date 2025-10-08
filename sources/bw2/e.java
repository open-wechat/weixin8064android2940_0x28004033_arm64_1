package bw2;

import android.content.Context;
import android.content.res.Resources;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.text.method.SingleLineTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f18586a;

    /* renamed from: b, reason: collision with root package name */
    public final TextPaint f18587b;

    /* renamed from: c, reason: collision with root package name */
    public float f18588c;

    /* renamed from: d, reason: collision with root package name */
    public int f18589d;

    /* renamed from: e, reason: collision with root package name */
    public float f18590e;

    /* renamed from: f, reason: collision with root package name */
    public float f18591f;

    /* renamed from: g, reason: collision with root package name */
    public float f18592g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f18593h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f18594i;

    /* renamed from: j, reason: collision with root package name */
    public ArrayList f18595j;

    /* renamed from: k, reason: collision with root package name */
    public final TextWatcher f18596k = new c(this, null);

    public e(TextView textView) {
        float f16 = textView.getContext().getResources().getDisplayMetrics().scaledDensity;
        this.f18586a = textView;
        this.f18587b = new TextPaint();
        float textSize = textView.getTextSize();
        if (this.f18588c != textSize) {
            this.f18588c = textSize;
        }
        TransformationMethod transformationMethod = textView.getTransformationMethod();
        this.f18589d = (transformationMethod == null || !(transformationMethod instanceof SingleLineTransformationMethod)) ? textView.getMaxLines() : 1;
        this.f18590e = f16 * 8.0f;
        this.f18591f = this.f18588c;
        this.f18592g = 0.5f;
    }

    public static float b(CharSequence charSequence, TextPaint textPaint, float f16, int i16, float f17, float f18, float f19, DisplayMetrics displayMetrics) {
        StaticLayout staticLayout;
        int lineCount;
        float fMeasureText;
        float f26 = (f17 + f18) / 2.0f;
        textPaint.setTextSize(TypedValue.applyDimension(0, f26, displayMetrics));
        if (i16 != 1) {
            staticLayout = new StaticLayout(charSequence, textPaint, (int) f16, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            lineCount = staticLayout.getLineCount();
        } else {
            staticLayout = null;
            lineCount = 1;
        }
        if (lineCount > i16) {
            return f18 - f17 < f19 ? f17 : b(charSequence, textPaint, f16, i16, f17, f26, f19, displayMetrics);
        }
        if (lineCount < i16) {
            return b(charSequence, textPaint, f16, i16, f26, f18, f19, displayMetrics);
        }
        if (i16 == 1) {
            fMeasureText = textPaint.measureText(charSequence, 0, charSequence.length());
        } else {
            float lineWidth = 0.0f;
            for (int i17 = 0; i17 < lineCount; i17++) {
                if (staticLayout.getLineWidth(i17) > lineWidth) {
                    lineWidth = staticLayout.getLineWidth(i17);
                }
            }
            fMeasureText = lineWidth;
        }
        return f18 - f17 < f19 ? f17 : fMeasureText > f16 ? b(charSequence, textPaint, f16, i16, f17, f26, f19, displayMetrics) : fMeasureText < f16 ? b(charSequence, textPaint, f16, i16, f26, f18, f19, displayMetrics) : f26;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() {
        /*
            Method dump skipped, instructions count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bw2.e.a():void");
    }

    public e c(boolean z16) {
        if (this.f18593h != z16) {
            this.f18593h = z16;
            TextWatcher textWatcher = this.f18596k;
            TextView textView = this.f18586a;
            if (z16) {
                textView.addTextChangedListener(textWatcher);
                a();
            } else {
                textView.removeTextChangedListener(textWatcher);
                textView.setTextSize(0, this.f18588c);
            }
        }
        return this;
    }

    public e d(int i16, float f16) {
        Context context = this.f18586a.getContext();
        Resources system = Resources.getSystem();
        if (context != null) {
            system = context.getResources();
        }
        float fApplyDimension = TypedValue.applyDimension(i16, f16, system.getDisplayMetrics());
        if (fApplyDimension != this.f18590e) {
            this.f18590e = fApplyDimension;
            a();
        }
        return this;
    }
}
