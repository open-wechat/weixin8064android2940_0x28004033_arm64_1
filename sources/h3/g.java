package h3;

import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class g {

    /* renamed from: b, reason: collision with root package name */
    public static final g f258617b = new g(0);

    /* renamed from: c, reason: collision with root package name */
    public static final g f258618c = new g(1);

    /* renamed from: d, reason: collision with root package name */
    public static final g f258619d = new g(2);

    /* renamed from: a, reason: collision with root package name */
    public final int f258620a;

    public g(int i16) {
        this.f258620a = i16;
    }

    public final boolean a(g other) {
        o.g(other, "other");
        int i16 = other.f258620a;
        int i17 = this.f258620a;
        return (i16 | i17) == i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            return this.f258620a == ((g) obj).f258620a;
        }
        return false;
    }

    public int hashCode() {
        return this.f258620a;
    }

    public String toString() {
        int i16 = this.f258620a;
        if (i16 == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((i16 & 1) != 0) {
            arrayList.add("Underline");
        }
        if ((i16 & 2) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() == 1) {
            return "TextDecoration." + ((String) arrayList.get(0));
        }
        StringBuilder sb6 = new StringBuilder("TextDecoration[");
        StringBuilder sb7 = new StringBuilder();
        sb7.append((CharSequence) "");
        int size = arrayList.size();
        int i17 = 0;
        for (int i18 = 0; i18 < size; i18++) {
            Object obj = arrayList.get(i18);
            i17++;
            if (i17 > 1) {
                sb7.append((CharSequence) ", ");
            }
            if (obj == null ? true : obj instanceof CharSequence) {
                sb7.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb7.append(((Character) obj).charValue());
            } else {
                sb7.append((CharSequence) String.valueOf(obj));
            }
        }
        sb7.append((CharSequence) "");
        String string = sb7.toString();
        o.f(string, "fastJoinTo(StringBuilder\u2026form)\n        .toString()");
        sb6.append(string);
        sb6.append(']');
        return sb6.toString();
    }
}
