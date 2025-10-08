package f3;

import a2.a0;
import a2.y;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import i3.t;
import i3.v;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public abstract class e {
    public static final float a(long j16, float f16, i3.f fVar) {
        long jB = t.b(j16);
        if (v.a(jB, 4294967296L)) {
            return fVar.M(j16);
        }
        if (v.a(jB, 8589934592L)) {
            return t.c(j16) * f16;
        }
        return Float.NaN;
    }

    public static final void b(Spannable setBackground, long j16, int i16, int i17) {
        o.g(setBackground, "$this$setBackground");
        int i18 = y.f778k;
        if (j16 != y.f777j) {
            e(setBackground, new BackgroundColorSpan(a0.h(j16)), i16, i17);
        }
    }

    public static final void c(Spannable setColor, long j16, int i16, int i17) {
        o.g(setColor, "$this$setColor");
        int i18 = y.f778k;
        if (j16 != y.f777j) {
            e(setColor, new ForegroundColorSpan(a0.h(j16)), i16, i17);
        }
    }

    public static final void d(Spannable setFontSize, long j16, i3.f density, int i16, int i17) {
        o.g(setFontSize, "$this$setFontSize");
        o.g(density, "density");
        long jB = t.b(j16);
        if (v.a(jB, 4294967296L)) {
            e(setFontSize, new AbsoluteSizeSpan(fi5.d.b(density.M(j16)), false), i16, i17);
        } else if (v.a(jB, 8589934592L)) {
            e(setFontSize, new RelativeSizeSpan(t.c(j16)), i16, i17);
        }
    }

    public static final void e(Spannable spannable, Object span, int i16, int i17) {
        o.g(spannable, "<this>");
        o.g(span, "span");
        spannable.setSpan(span, i16, i17, 33);
    }
}
