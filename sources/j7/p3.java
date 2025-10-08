package j7;

import java.util.Locale;

/* loaded from: classes14.dex */
public class p3 {

    /* renamed from: a, reason: collision with root package name */
    public final String f277913a;

    /* renamed from: c, reason: collision with root package name */
    public final int f277915c;

    /* renamed from: b, reason: collision with root package name */
    public int f277914b = 0;

    /* renamed from: d, reason: collision with root package name */
    public final z f277916d = new z();

    public p3(String str) {
        this.f277915c = 0;
        String strTrim = str.trim();
        this.f277913a = strTrim;
        this.f277915c = strTrim.length();
    }

    public int a() {
        int i16 = this.f277914b;
        int i17 = this.f277915c;
        if (i16 == i17) {
            return -1;
        }
        int i18 = i16 + 1;
        this.f277914b = i18;
        if (i18 < i17) {
            return this.f277913a.charAt(i18);
        }
        return -1;
    }

    public Boolean b(Object obj) {
        if (obj == null) {
            return null;
        }
        p();
        int i16 = this.f277914b;
        if (i16 == this.f277915c) {
            return null;
        }
        char cCharAt = this.f277913a.charAt(i16);
        if (cCharAt != '0' && cCharAt != '1') {
            return null;
        }
        this.f277914b++;
        return Boolean.valueOf(cCharAt == '1');
    }

    public float c(float f16) {
        if (Float.isNaN(f16)) {
            return Float.NaN;
        }
        p();
        return i();
    }

    public boolean d(char c16) {
        int i16 = this.f277914b;
        boolean z16 = i16 < this.f277915c && this.f277913a.charAt(i16) == c16;
        if (z16) {
            this.f277914b++;
        }
        return z16;
    }

    public boolean e(String str) {
        int length = str.length();
        int i16 = this.f277914b;
        boolean z16 = i16 <= this.f277915c - length && this.f277913a.substring(i16, i16 + length).equals(str);
        if (z16) {
            this.f277914b += length;
        }
        return z16;
    }

    public boolean f() {
        return this.f277914b == this.f277915c;
    }

    public boolean g(int i16) {
        return i16 == 32 || i16 == 10 || i16 == 13 || i16 == 9;
    }

    public Integer h() {
        int i16 = this.f277914b;
        if (i16 == this.f277915c) {
            return null;
        }
        this.f277914b = i16 + 1;
        return Integer.valueOf(this.f277913a.charAt(i16));
    }

    public float i() {
        int i16 = this.f277914b;
        int i17 = this.f277915c;
        z zVar = this.f277916d;
        float fA = zVar.a(this.f277913a, i16, i17);
        if (!Float.isNaN(fA)) {
            this.f277914b = zVar.f278050a;
        }
        return fA;
    }

    public t0 j() {
        float fI = i();
        if (Float.isNaN(fI)) {
            return null;
        }
        q2 q2VarN = n();
        return q2VarN == null ? new t0(fI, q2.px) : new t0(fI, q2VarN);
    }

    public String k() {
        if (f()) {
            return null;
        }
        int i16 = this.f277914b;
        String str = this.f277913a;
        char cCharAt = str.charAt(i16);
        if (cCharAt != '\'' && cCharAt != '\"') {
            return null;
        }
        int iA = a();
        while (iA != -1 && iA != cCharAt) {
            iA = a();
        }
        if (iA == -1) {
            this.f277914b = i16;
            return null;
        }
        int i17 = this.f277914b + 1;
        this.f277914b = i17;
        return str.substring(i16 + 1, i17 - 1);
    }

    public String l() {
        return m(' ', false);
    }

    public String m(char c16, boolean z16) {
        if (f()) {
            return null;
        }
        int i16 = this.f277914b;
        String str = this.f277913a;
        char cCharAt = str.charAt(i16);
        if ((!z16 && g(cCharAt)) || cCharAt == c16) {
            return null;
        }
        int i17 = this.f277914b;
        int iA = a();
        while (iA != -1 && iA != c16 && (z16 || !g(iA))) {
            iA = a();
        }
        return str.substring(i17, this.f277914b);
    }

    public q2 n() {
        if (f()) {
            return null;
        }
        int i16 = this.f277914b;
        String str = this.f277913a;
        if (str.charAt(i16) == '%') {
            this.f277914b++;
            return q2.percent;
        }
        int i17 = this.f277914b;
        if (i17 > this.f277915c - 2) {
            return null;
        }
        try {
            q2 q2VarValueOf = q2.valueOf(str.substring(i17, i17 + 2).toLowerCase(Locale.US));
            this.f277914b += 2;
            return q2VarValueOf;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public float o() {
        p();
        int i16 = this.f277914b;
        int i17 = this.f277915c;
        z zVar = this.f277916d;
        float fA = zVar.a(this.f277913a, i16, i17);
        if (!Float.isNaN(fA)) {
            this.f277914b = zVar.f278050a;
        }
        return fA;
    }

    public boolean p() {
        q();
        int i16 = this.f277914b;
        if (i16 == this.f277915c || this.f277913a.charAt(i16) != ',') {
            return false;
        }
        this.f277914b++;
        q();
        return true;
    }

    public void q() {
        while (true) {
            int i16 = this.f277914b;
            if (i16 >= this.f277915c || !g(this.f277913a.charAt(i16))) {
                return;
            } else {
                this.f277914b++;
            }
        }
    }
}
