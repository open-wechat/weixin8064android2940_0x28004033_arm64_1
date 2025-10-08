package wk5;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public final class t implements Serializable {

    /* renamed from: d */
    public final Pattern f393312d;

    public t(Pattern nativePattern) {
        kotlin.jvm.internal.o.g(nativePattern, "nativePattern");
        this.f393312d = nativePattern;
    }

    public static vk5.l b(t tVar, CharSequence input, int i16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            i16 = 0;
        }
        tVar.getClass();
        kotlin.jvm.internal.o.g(input, "input");
        if (i16 >= 0 && i16 <= input.length()) {
            return new vk5.k(new r(tVar, input, i16), s.f393311d);
        }
        throw new IndexOutOfBoundsException("Start index out of bounds: " + i16 + ", input length: " + input.length());
    }

    public final m a(CharSequence input, int i16) {
        kotlin.jvm.internal.o.g(input, "input");
        Matcher matcher = this.f393312d.matcher(input);
        kotlin.jvm.internal.o.f(matcher, "matcher(...)");
        return u.a(matcher, i16, input);
    }

    public final m c(CharSequence input) {
        kotlin.jvm.internal.o.g(input, "input");
        Matcher matcher = this.f393312d.matcher(input);
        kotlin.jvm.internal.o.f(matcher, "matcher(...)");
        if (matcher.matches()) {
            return new q(matcher, input);
        }
        return null;
    }

    public final boolean d(CharSequence input) {
        kotlin.jvm.internal.o.g(input, "input");
        return this.f393312d.matcher(input).matches();
    }

    public final List e(CharSequence input, int i16) {
        kotlin.jvm.internal.o.g(input, "input");
        n0.Y(i16);
        Matcher matcher = this.f393312d.matcher(input);
        if (i16 == 1 || !matcher.find()) {
            return ph5.b0.c(input.toString());
        }
        int i17 = 10;
        if (i16 > 0 && i16 <= 10) {
            i17 = i16;
        }
        ArrayList arrayList = new ArrayList(i17);
        int i18 = i16 - 1;
        int iEnd = 0;
        do {
            arrayList.add(input.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i18 >= 0 && arrayList.size() == i18) {
                break;
            }
        } while (matcher.find());
        arrayList.add(input.subSequence(iEnd, input.length()).toString());
        return arrayList;
    }

    public String toString() {
        String string = this.f393312d.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public t(String pattern) {
        kotlin.jvm.internal.o.g(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        this(patternCompile);
    }
}
