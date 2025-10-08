package i55;

import java.text.BreakIterator;
import java.util.Locale;

/* loaded from: classes12.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public int f267138a;

    /* renamed from: b, reason: collision with root package name */
    public int f267139b;

    /* renamed from: c, reason: collision with root package name */
    public CharSequence f267140c;

    /* renamed from: d, reason: collision with root package name */
    public final BreakIterator f267141d;

    public b(Locale locale) {
        this.f267141d = BreakIterator.getWordInstance(locale);
    }

    public static boolean h(int i16) {
        int type = Character.getType(i16);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public final void a(int i16) {
        if (this.f267138a > i16 || i16 > this.f267139b) {
            throw new IllegalArgumentException("Invalid offset: " + i16 + ". Valid range is [" + this.f267138a + ", " + this.f267139b + "]");
        }
    }

    public final int b(int i16, boolean z16) {
        a(i16);
        try {
            boolean zF = f(i16);
            BreakIterator breakIterator = this.f267141d;
            if (zF) {
                return (!breakIterator.isBoundary(i16) || (d(i16) && z16)) ? breakIterator.preceding(i16) : i16;
            }
            if (d(i16)) {
                return breakIterator.preceding(i16);
            }
            return -1;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public final int c(int i16, boolean z16) {
        a(i16);
        boolean zD = d(i16);
        BreakIterator breakIterator = this.f267141d;
        if (zD) {
            return (!breakIterator.isBoundary(i16) || (f(i16) && z16)) ? breakIterator.following(i16) : i16;
        }
        if (f(i16)) {
            return breakIterator.following(i16);
        }
        return -1;
    }

    public final boolean d(int i16) {
        return this.f267138a < i16 && i16 <= this.f267139b && Character.isLetterOrDigit(Character.codePointBefore(this.f267140c, i16));
    }

    public boolean e(int i16) {
        if (this.f267138a >= i16 || i16 > this.f267139b) {
            return false;
        }
        return h(Character.codePointBefore(this.f267140c, i16));
    }

    public final boolean f(int i16) {
        return this.f267138a <= i16 && i16 < this.f267139b && Character.isLetterOrDigit(Character.codePointAt(this.f267140c, i16));
    }

    public boolean g(int i16) {
        if (this.f267138a > i16 || i16 >= this.f267139b) {
            return false;
        }
        return h(Character.codePointAt(this.f267140c, i16));
    }

    public void i(CharSequence charSequence, int i16, int i17) {
        if (i16 < 0 || i17 > charSequence.length()) {
            throw new IndexOutOfBoundsException("input indexes are outside the CharSequence");
        }
        this.f267140c = charSequence;
        this.f267138a = Math.max(0, i16 - 50);
        int iMin = Math.min(charSequence.length(), i17 + 50);
        this.f267139b = iMin;
        this.f267141d.setText(new a(charSequence, this.f267138a, iMin));
    }
}
