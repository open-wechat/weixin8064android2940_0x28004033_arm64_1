package androidx.core.widget;

import android.graphics.Paint;
import android.os.Build;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.view.ActionMode;
import android.widget.TextView;

/* loaded from: classes12.dex */
public abstract class a0 {
    public static e4.d a(TextView textView) {
        TextDirectionHeuristic textDirectionHeuristic;
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 28) {
            return new e4.d(y.c(textView));
        }
        TextPaint textPaint = new TextPaint(textView.getPaint());
        TextDirectionHeuristic textDirectionHeuristic2 = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int iA = v.a(textView);
        int iD = v.d(textView);
        if (textView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else {
            if (i16 < 28 || (textView.getInputType() & 15) != 3) {
                boolean z16 = u.b(textView) == 1;
                switch (u.c(textView)) {
                    case 2:
                        textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                        break;
                    case 3:
                        textDirectionHeuristic = TextDirectionHeuristics.LTR;
                        break;
                    case 4:
                        textDirectionHeuristic = TextDirectionHeuristics.RTL;
                        break;
                    case 5:
                        textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                        break;
                    case 6:
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
                        break;
                    case 7:
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                        break;
                    default:
                        if (!z16) {
                            textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
                            break;
                        } else {
                            textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                            break;
                        }
                }
            } else {
                byte directionality = Character.getDirectionality(y.b(w.a(u.d(textView)))[0].codePointAt(0));
                textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            }
        }
        return new e4.d(textPaint, textDirectionHeuristic, iA, iD);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(TextView textView, int i16, int i17, int i18, int i19) {
        if (Build.VERSION.SDK_INT >= 27) {
            x.f(textView, i16, i17, i18, i19);
        } else if (textView instanceof d) {
            ((d) textView).setAutoSizeTextTypeUniformWithConfiguration(i16, i17, i18, i19);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void c(TextView textView, int i16) {
        if (Build.VERSION.SDK_INT >= 27) {
            x.h(textView, i16);
        } else if (textView instanceof d) {
            ((d) textView).setAutoSizeTextTypeWithDefaults(i16);
        }
    }

    public static void d(TextView textView, int i16) {
        if (i16 < 0) {
            throw new IllegalArgumentException();
        }
        if (Build.VERSION.SDK_INT >= 28) {
            y.d(textView, i16);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i17 = t.a(textView) ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i16 > Math.abs(i17)) {
            textView.setPadding(textView.getPaddingLeft(), i16 + i17, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static void e(TextView textView, int i16) {
        if (i16 < 0) {
            throw new IllegalArgumentException();
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i17 = t.a(textView) ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i16 > Math.abs(i17)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i16 - i17);
        }
    }

    public static ActionMode.Callback f(TextView textView, ActionMode.Callback callback) {
        int i16 = Build.VERSION.SDK_INT;
        return (i16 < 26 || i16 > 27 || (callback instanceof z) || callback == null) ? callback : new z(callback, textView);
    }
}
