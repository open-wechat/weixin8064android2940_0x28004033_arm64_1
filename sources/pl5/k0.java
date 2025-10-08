package pl5;

import com.tencent.mm.plugin.appbrand.jsapi.appdownload.h1;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class k0 {

    /* renamed from: i, reason: collision with root package name */
    public static final char[] f328505i = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a, reason: collision with root package name */
    public final String f328506a;

    /* renamed from: b, reason: collision with root package name */
    public final String f328507b;

    /* renamed from: c, reason: collision with root package name */
    public final String f328508c;

    /* renamed from: d, reason: collision with root package name */
    public final String f328509d;

    /* renamed from: e, reason: collision with root package name */
    public final int f328510e;

    /* renamed from: f, reason: collision with root package name */
    public final List f328511f;

    /* renamed from: g, reason: collision with root package name */
    public final String f328512g;

    /* renamed from: h, reason: collision with root package name */
    public final String f328513h;

    public k0(j0 j0Var) {
        this.f328506a = j0Var.f328493a;
        String str = j0Var.f328494b;
        this.f328507b = j(str, 0, str.length(), false);
        String str2 = j0Var.f328495c;
        this.f328508c = j(str2, 0, str2.length(), false);
        this.f328509d = j0Var.f328496d;
        int i16 = j0Var.f328497e;
        this.f328510e = i16 == -1 ? c(j0Var.f328493a) : i16;
        k(j0Var.f328498f, false);
        List list = j0Var.f328499g;
        this.f328511f = list != null ? k(list, true) : null;
        String str3 = j0Var.f328500h;
        this.f328512g = str3 != null ? j(str3, 0, str3.length(), false) : null;
        this.f328513h = j0Var.toString();
    }

    public static String a(String str, int i16, int i17, String str2, boolean z16, boolean z17, boolean z18, boolean z19, Charset charset) {
        int iCharCount = i16;
        while (iCharCount < i17) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i18 = -1;
            int i19 = 128;
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && z19) || str2.indexOf(iCodePointAt) != -1 || ((iCodePointAt == 37 && (!z16 || (z17 && !l(str, iCharCount, i17)))) || (iCodePointAt == 43 && z18)))) {
                bm5.k kVar = new bm5.k();
                kVar.Q(str, i16, iCharCount);
                bm5.k kVar2 = null;
                while (iCharCount < i17) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z16 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == 43 && z18) {
                            kVar.P(z16 ? "+" : "%2B");
                        } else if (iCodePointAt2 < 32 || iCodePointAt2 == 127 || ((iCodePointAt2 >= i19 && z19) || str2.indexOf(iCodePointAt2) != i18 || (iCodePointAt2 == 37 && (!z16 || (z17 && !l(str, iCharCount, i17)))))) {
                            if (kVar2 == null) {
                                kVar2 = new bm5.k();
                            }
                            if (charset == null || charset.equals(ql5.e.f338039d)) {
                                kVar2.S(iCodePointAt2);
                            } else {
                                int iCharCount2 = Character.charCount(iCodePointAt2) + iCharCount;
                                if (!(iCharCount >= 0)) {
                                    throw new IllegalArgumentException(("beginIndex < 0: " + iCharCount).toString());
                                }
                                if (!(iCharCount2 >= iCharCount)) {
                                    throw new IllegalArgumentException(("endIndex < beginIndex: " + iCharCount2 + " < " + iCharCount).toString());
                                }
                                if (!(iCharCount2 <= str.length())) {
                                    throw new IllegalArgumentException(("endIndex > string.length: " + iCharCount2 + " > " + str.length()).toString());
                                }
                                if (kotlin.jvm.internal.o.b(charset, wk5.c.f393260a)) {
                                    kVar2.Q(str, iCharCount, iCharCount2);
                                } else {
                                    String strSubstring = str.substring(iCharCount, iCharCount2);
                                    kotlin.jvm.internal.o.f(strSubstring, "(this as java.lang.Strin\u2026ing(startIndex, endIndex)");
                                    byte[] bytes = strSubstring.getBytes(charset);
                                    kotlin.jvm.internal.o.f(bytes, "(this as java.lang.String).getBytes(charset)");
                                    kVar2.C(bytes, 0, bytes.length);
                                }
                            }
                            while (!kVar2.u1()) {
                                int i26 = kVar2.readByte() & 255;
                                kVar.E(37);
                                char[] cArr = f328505i;
                                kVar.E(cArr[(i26 >> 4) & 15]);
                                kVar.E(cArr[i26 & 15]);
                            }
                        } else {
                            kVar.S(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i18 = -1;
                    i19 = 128;
                }
                return kVar.v();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i16, i17);
    }

    public static String b(String str, String str2, boolean z16, boolean z17, boolean z18, boolean z19) {
        return a(str, 0, str.length(), str2, z16, z17, z18, z19, null);
    }

    public static int c(String str) {
        if (str.equals("http")) {
            return 80;
        }
        if (str.equals("https")) {
            return h1.CTRL_INDEX;
        }
        return -1;
    }

    public static void i(StringBuilder sb6, List list) {
        int size = list.size();
        for (int i16 = 0; i16 < size; i16 += 2) {
            String str = (String) list.get(i16);
            String str2 = (String) list.get(i16 + 1);
            if (i16 > 0) {
                sb6.append('&');
            }
            sb6.append(str);
            if (str2 != null) {
                sb6.append('=');
                sb6.append(str2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String j(java.lang.String r8, int r9, int r10, boolean r11) {
        /*
            r0 = r9
        L1:
            if (r0 >= r10) goto L60
            char r1 = r8.charAt(r0)
            r2 = 43
            r3 = 37
            if (r1 == r3) goto L15
            if (r1 != r2) goto L12
            if (r11 == 0) goto L12
            goto L15
        L12:
            int r0 = r0 + 1
            goto L1
        L15:
            bm5.k r1 = new bm5.k
            r1.<init>()
            r1.Q(r8, r9, r0)
        L1d:
            if (r0 >= r10) goto L5b
            int r9 = r8.codePointAt(r0)
            if (r9 != r3) goto L48
            int r4 = r0 + 2
            if (r4 >= r10) goto L48
            int r5 = r0 + 1
            char r5 = r8.charAt(r5)
            int r5 = ql5.e.e(r5)
            char r6 = r8.charAt(r4)
            int r6 = ql5.e.e(r6)
            r7 = -1
            if (r5 == r7) goto L52
            if (r6 == r7) goto L52
            int r0 = r5 << 4
            int r0 = r0 + r6
            r1.E(r0)
            r0 = r4
            goto L55
        L48:
            if (r9 != r2) goto L52
            if (r11 == 0) goto L52
            r4 = 32
            r1.E(r4)
            goto L55
        L52:
            r1.S(r9)
        L55:
            int r9 = java.lang.Character.charCount(r9)
            int r0 = r0 + r9
            goto L1d
        L5b:
            java.lang.String r8 = r1.v()
            return r8
        L60:
            java.lang.String r8 = r8.substring(r9, r10)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: pl5.k0.j(java.lang.String, int, int, boolean):java.lang.String");
    }

    public static boolean l(String str, int i16, int i17) {
        int i18 = i16 + 2;
        return i18 < i17 && str.charAt(i16) == '%' && ql5.e.e(str.charAt(i16 + 1)) != -1 && ql5.e.e(str.charAt(i18)) != -1;
    }

    public static List m(String str) {
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        while (i16 <= str.length()) {
            int iIndexOf = str.indexOf(38, i16);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i16);
            if (iIndexOf2 == -1 || iIndexOf2 > iIndexOf) {
                arrayList.add(str.substring(i16, iIndexOf));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i16, iIndexOf2));
                arrayList.add(str.substring(iIndexOf2 + 1, iIndexOf));
            }
            i16 = iIndexOf + 1;
        }
        return arrayList;
    }

    public String d() {
        if (this.f328508c.isEmpty()) {
            return "";
        }
        int length = this.f328506a.length() + 3;
        String str = this.f328513h;
        return str.substring(str.indexOf(58, length) + 1, str.indexOf(64));
    }

    public String e() {
        int length = this.f328506a.length() + 3;
        String str = this.f328513h;
        int iIndexOf = str.indexOf(47, length);
        return str.substring(iIndexOf, ql5.e.h(str, iIndexOf, str.length(), "?#"));
    }

    public boolean equals(Object obj) {
        return (obj instanceof k0) && ((k0) obj).f328513h.equals(this.f328513h);
    }

    public List f() {
        int length = this.f328506a.length() + 3;
        String str = this.f328513h;
        int iIndexOf = str.indexOf(47, length);
        int iH = ql5.e.h(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iH) {
            int i16 = iIndexOf + 1;
            int iG = ql5.e.g(str, i16, iH, '/');
            arrayList.add(str.substring(i16, iG));
            iIndexOf = iG;
        }
        return arrayList;
    }

    public String g() {
        if (this.f328511f == null) {
            return null;
        }
        String str = this.f328513h;
        int iIndexOf = str.indexOf(63) + 1;
        return str.substring(iIndexOf, ql5.e.g(str, iIndexOf, str.length(), '#'));
    }

    public String h() {
        if (this.f328507b.isEmpty()) {
            return "";
        }
        int length = this.f328506a.length() + 3;
        String str = this.f328513h;
        return str.substring(length, ql5.e.h(str, length, str.length(), ":@"));
    }

    public int hashCode() {
        return this.f328513h.hashCode();
    }

    public final List k(List list, boolean z16) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i16 = 0; i16 < size; i16++) {
            String str = (String) list.get(i16);
            arrayList.add(str != null ? j(str, 0, str.length(), z16) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public String n() {
        j0 j0Var;
        try {
            j0Var = new j0();
            j0Var.b(this, "/...");
        } catch (IllegalArgumentException unused) {
            j0Var = null;
        }
        j0Var.getClass();
        j0Var.f328494b = b("", " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
        j0Var.f328495c = b("", " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
        return j0Var.a().f328513h;
    }

    public URI o() {
        j0 j0Var = new j0();
        String str = this.f328506a;
        j0Var.f328493a = str;
        j0Var.f328494b = h();
        j0Var.f328495c = d();
        j0Var.f328496d = this.f328509d;
        int iC = c(str);
        int i16 = this.f328510e;
        if (i16 == iC) {
            i16 = -1;
        }
        j0Var.f328497e = i16;
        List list = j0Var.f328498f;
        ArrayList arrayList = (ArrayList) list;
        arrayList.clear();
        arrayList.addAll(f());
        String strG = g();
        String strSubstring = null;
        j0Var.f328499g = strG != null ? m(b(strG, " \"'<>#", true, false, true, true)) : null;
        if (this.f328512g != null) {
            String str2 = this.f328513h;
            strSubstring = str2.substring(str2.indexOf(35) + 1);
        }
        j0Var.f328500h = strSubstring;
        ArrayList arrayList2 = (ArrayList) list;
        int size = arrayList2.size();
        for (int i17 = 0; i17 < size; i17++) {
            arrayList2.set(i17, b((String) arrayList2.get(i17), "[]", true, true, false, true));
        }
        List list2 = j0Var.f328499g;
        if (list2 != null) {
            int size2 = list2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                String str3 = (String) j0Var.f328499g.get(i18);
                if (str3 != null) {
                    j0Var.f328499g.set(i18, b(str3, "\\^`{|}", true, true, true, true));
                }
            }
        }
        String str4 = j0Var.f328500h;
        if (str4 != null) {
            j0Var.f328500h = b(str4, " \"#<>\\^`{|}", true, true, false, false);
        }
        String string = j0Var.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e16) {
            try {
                return URI.create(string.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                throw new RuntimeException(e16);
            }
        }
    }

    public String toString() {
        return this.f328513h;
    }
}
