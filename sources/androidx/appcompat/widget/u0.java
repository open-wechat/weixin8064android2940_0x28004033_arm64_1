package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public class u0 {

    /* renamed from: k, reason: collision with root package name */
    public static final RectF f5574k = new RectF();

    /* renamed from: l, reason: collision with root package name */
    public static final ConcurrentHashMap f5575l = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public int f5576a = 0;

    /* renamed from: b, reason: collision with root package name */
    public boolean f5577b = false;

    /* renamed from: c, reason: collision with root package name */
    public float f5578c = -1.0f;

    /* renamed from: d, reason: collision with root package name */
    public float f5579d = -1.0f;

    /* renamed from: e, reason: collision with root package name */
    public float f5580e = -1.0f;

    /* renamed from: f, reason: collision with root package name */
    public int[] f5581f = new int[0];

    /* renamed from: g, reason: collision with root package name */
    public boolean f5582g = false;

    /* renamed from: h, reason: collision with root package name */
    public TextPaint f5583h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f5584i;

    /* renamed from: j, reason: collision with root package name */
    public final Context f5585j;

    public u0(TextView textView) {
        this.f5584i = textView;
        this.f5585j = textView.getContext();
    }

    public void a() {
        if (h() && this.f5576a != 0) {
            if (this.f5577b) {
                if (this.f5584i.getMeasuredHeight() <= 0 || this.f5584i.getMeasuredWidth() <= 0) {
                    return;
                }
                TextView textView = this.f5584i;
                Object objInvoke = Boolean.FALSE;
                try {
                    objInvoke = d("getHorizontallyScrolling").invoke(textView, new Object[0]);
                } catch (Exception unused) {
                }
                int measuredWidth = ((Boolean) objInvoke).booleanValue() ? 1048576 : (this.f5584i.getMeasuredWidth() - this.f5584i.getTotalPaddingLeft()) - this.f5584i.getTotalPaddingRight();
                int height = (this.f5584i.getHeight() - this.f5584i.getCompoundPaddingBottom()) - this.f5584i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f5574k;
                synchronized (rectF) {
                    rectF.setEmpty();
                    rectF.right = measuredWidth;
                    rectF.bottom = height;
                    float fC = c(rectF);
                    if (fC != this.f5584i.getTextSize()) {
                        e(0, fC);
                    }
                }
            }
            this.f5577b = true;
        }
    }

    public final int[] b(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i16 : iArr) {
            if (i16 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i16)) < 0) {
                arrayList.add(Integer.valueOf(i16));
            }
        }
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i17 = 0; i17 < size; i17++) {
            iArr2[i17] = ((Integer) arrayList.get(i17)).intValue();
        }
        return iArr2;
    }

    public final int c(RectF rectF) {
        CharSequence transformation;
        int length = this.f5581f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i16 = length - 1;
        int i17 = 1;
        int i18 = 0;
        while (i17 <= i16) {
            int i19 = (i17 + i16) / 2;
            int i26 = this.f5581f[i19];
            TextView textView = this.f5584i;
            CharSequence text = textView.getText();
            TransformationMethod transformationMethod = textView.getTransformationMethod();
            if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, textView)) != null) {
                text = transformation;
            }
            int maxLines = textView.getMaxLines();
            TextPaint textPaint = this.f5583h;
            if (textPaint == null) {
                this.f5583h = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.f5583h.set(textView.getPaint());
            this.f5583h.setTextSize(i26);
            Object objInvoke = Layout.Alignment.ALIGN_NORMAL;
            try {
                objInvoke = d("getLayoutAlignment").invoke(textView, new Object[0]);
            } catch (Exception unused) {
            }
            Layout.Alignment alignment = (Layout.Alignment) objInvoke;
            int iRound = Math.round(rectF.right);
            Object objInvoke2 = TextDirectionHeuristics.FIRSTSTRONG_LTR;
            try {
                objInvoke2 = d("getTextDirectionHeuristic").invoke(textView, new Object[0]);
            } catch (Exception unused2) {
            }
            StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(text, 0, text.length(), this.f5583h, iRound).setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency()).setMaxLines(maxLines == -1 ? Integer.MAX_VALUE : maxLines).setTextDirection((TextDirectionHeuristic) objInvoke2).build();
            if ((maxLines == -1 || (staticLayoutBuild.getLineCount() <= maxLines && staticLayoutBuild.getLineEnd(staticLayoutBuild.getLineCount() - 1) == text.length())) && ((float) staticLayoutBuild.getHeight()) <= rectF.bottom) {
                int i27 = i19 + 1;
                i18 = i17;
                i17 = i27;
            } else {
                i18 = i19 - 1;
                i16 = i18;
            }
        }
        return this.f5581f[i18];
    }

    public final Method d(String str) throws SecurityException {
        try {
            ConcurrentHashMap concurrentHashMap = f5575l;
            Method declaredMethod = (Method) concurrentHashMap.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                declaredMethod.setAccessible(true);
                concurrentHashMap.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception unused) {
            return null;
        }
    }

    public void e(int i16, float f16) {
        Context context = this.f5585j;
        float fApplyDimension = TypedValue.applyDimension(i16, f16, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        TextView textView = this.f5584i;
        if (fApplyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(fApplyDimension);
            boolean zIsInLayout = textView.isInLayout();
            if (textView.getLayout() != null) {
                this.f5577b = false;
                try {
                    Method methodD = d("nullLayouts");
                    if (methodD != null) {
                        methodD.invoke(textView, new Object[0]);
                    }
                } catch (Exception unused) {
                }
                if (zIsInLayout) {
                    textView.forceLayout();
                } else {
                    textView.requestLayout();
                }
                textView.invalidate();
            }
        }
    }

    public final boolean f() {
        if (h() && this.f5576a == 1) {
            if (!this.f5582g || this.f5581f.length == 0) {
                float fRound = Math.round(this.f5579d);
                int i16 = 1;
                while (Math.round(this.f5578c + fRound) <= Math.round(this.f5580e)) {
                    i16++;
                    fRound += this.f5578c;
                }
                int[] iArr = new int[i16];
                float f16 = this.f5579d;
                for (int i17 = 0; i17 < i16; i17++) {
                    iArr[i17] = Math.round(f16);
                    f16 += this.f5578c;
                }
                this.f5581f = b(iArr);
            }
            this.f5577b = true;
        } else {
            this.f5577b = false;
        }
        return this.f5577b;
    }

    public final boolean g() {
        boolean z16 = this.f5581f.length > 0;
        this.f5582g = z16;
        if (z16) {
            this.f5576a = 1;
            this.f5579d = r0[0];
            this.f5580e = r0[r1 - 1];
            this.f5578c = -1.0f;
        }
        return z16;
    }

    public final boolean h() {
        return !(this.f5584i instanceof AppCompatEditText);
    }

    public final void i(float f16, float f17, float f18) {
        if (f16 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f16 + "px) is less or equal to (0px)");
        }
        if (f17 <= f16) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f17 + "px) is less or equal to minimum auto-size text size (" + f16 + "px)");
        }
        if (f18 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f18 + "px) is less or equal to (0px)");
        }
        this.f5576a = 1;
        this.f5579d = f16;
        this.f5580e = f17;
        this.f5578c = f18;
        this.f5582g = false;
    }
}
