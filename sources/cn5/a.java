package cn5;

import ym5.l;

/* loaded from: classes8.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f25515a;

    /* renamed from: b, reason: collision with root package name */
    public int f25516b = 1;

    public a(Object obj) {
        this.f25515a = obj;
    }

    public static boolean a(a[] aVarArr, Object obj) {
        for (a aVar : aVarArr) {
            if (aVar.f25515a == obj) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        Object obj2 = this.f25515a;
        if (obj2.getClass() != aVar.f25515a.getClass() || this.f25516b != aVar.f25516b) {
            return false;
        }
        boolean z16 = obj2 instanceof StringBuffer;
        Object obj3 = aVar.f25515a;
        return z16 ? obj2.toString().equals(obj3.toString()) : obj2 instanceof Number ? obj2.equals(obj3) : obj2 == obj3;
    }

    public int hashCode() {
        return this.f25515a.hashCode();
    }

    public String toString() {
        String string = this.f25515a.toString();
        int i16 = this.f25516b;
        if (string == null) {
            return null;
        }
        if (i16 <= 0) {
            return "";
        }
        int length = string.length();
        if (i16 == 1 || length == 0) {
            return string;
        }
        if (length == 1 && i16 <= 8192) {
            return l.m(i16, string.charAt(0));
        }
        int i17 = length * i16;
        if (length == 1) {
            char cCharAt = string.charAt(0);
            char[] cArr = new char[i17];
            for (int i18 = i16 - 1; i18 >= 0; i18--) {
                cArr[i18] = cCharAt;
            }
            return new String(cArr);
        }
        if (length != 2) {
            bn5.a aVar = new bn5.a(i17);
            for (int i19 = 0; i19 < i16; i19++) {
                aVar.c(string);
            }
            return aVar.toString();
        }
        char cCharAt2 = string.charAt(0);
        char cCharAt3 = string.charAt(1);
        char[] cArr2 = new char[i17];
        for (int i26 = (i16 * 2) - 2; i26 >= 0; i26 = (i26 - 1) - 1) {
            cArr2[i26] = cCharAt2;
            cArr2[i26 + 1] = cCharAt3;
        }
        return new String(cArr2);
    }
}
