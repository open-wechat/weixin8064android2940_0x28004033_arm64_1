package c3;

/* loaded from: classes12.dex */
public final class w {

    /* renamed from: a */
    public String f19339a;

    /* renamed from: b */
    public i f19340b;

    /* renamed from: c */
    public int f19341c;

    /* renamed from: d */
    public int f19342d;

    public w(String text) {
        kotlin.jvm.internal.o.g(text, "text");
        this.f19339a = text;
        this.f19341c = -1;
        this.f19342d = -1;
    }

    public final int a() {
        i iVar = this.f19340b;
        return iVar == null ? this.f19339a.length() : (this.f19339a.length() - (this.f19342d - this.f19341c)) + (iVar.f19297a - (iVar.f19300d - iVar.f19299c));
    }

    public final void b(int i16, int i17, String text) {
        kotlin.jvm.internal.o.g(text, "text");
        i iVar = this.f19340b;
        if (iVar == null) {
            int iMax = Math.max(255, text.length() + 128);
            char[] cArr = new char[iMax];
            int iMin = Math.min(i16, 64);
            int iMin2 = Math.min(this.f19339a.length() - i17, 64);
            int i18 = i16 - iMin;
            j.a(this.f19339a, cArr, 0, i18, i16);
            int i19 = iMax - iMin2;
            int i26 = iMin2 + i17;
            j.a(this.f19339a, cArr, i19, i17, i26);
            j.a(text, cArr, iMin, 0, text.length());
            this.f19340b = new i(cArr, iMin + text.length(), i19);
            this.f19341c = i18;
            this.f19342d = i26;
            return;
        }
        int i27 = this.f19341c;
        int i28 = i16 - i27;
        int i29 = i17 - i27;
        if (i28 < 0 || i29 > iVar.f19297a - (iVar.f19300d - iVar.f19299c)) {
            this.f19339a = toString();
            this.f19340b = null;
            this.f19341c = -1;
            this.f19342d = -1;
            b(i16, i17, text);
            return;
        }
        int length = text.length() - (i29 - i28);
        int i36 = iVar.f19300d - iVar.f19299c;
        if (length > i36) {
            int i37 = length - i36;
            int i38 = iVar.f19297a;
            do {
                i38 *= 2;
            } while (i38 - iVar.f19297a < i37);
            char[] cArr2 = new char[i38];
            ph5.v.i(iVar.f19298b, cArr2, 0, 0, iVar.f19299c);
            int i39 = iVar.f19297a;
            int i46 = iVar.f19300d;
            int i47 = i39 - i46;
            int i48 = i38 - i47;
            ph5.v.i(iVar.f19298b, cArr2, i48, i46, i47 + i46);
            iVar.f19298b = cArr2;
            iVar.f19297a = i38;
            iVar.f19300d = i48;
        }
        int i49 = iVar.f19299c;
        if (i28 < i49 && i29 <= i49) {
            int i56 = i49 - i29;
            char[] cArr3 = iVar.f19298b;
            ph5.v.i(cArr3, cArr3, iVar.f19300d - i56, i29, i49);
            iVar.f19299c = i28;
            iVar.f19300d -= i56;
        } else if (i28 >= i49 || i29 < i49) {
            int i57 = iVar.f19300d;
            int i58 = i57 - i49;
            int i59 = i28 + i58;
            char[] cArr4 = iVar.f19298b;
            ph5.v.i(cArr4, cArr4, i49, i57, i59);
            iVar.f19299c += i59 - i57;
            iVar.f19300d = i29 + i58;
        } else {
            iVar.f19300d = i29 + (iVar.f19300d - i49);
            iVar.f19299c = i28;
        }
        j.a(text, iVar.f19298b, iVar.f19299c, 0, text.length());
        iVar.f19299c += text.length();
    }

    public String toString() {
        i iVar = this.f19340b;
        if (iVar == null) {
            return this.f19339a;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append((CharSequence) this.f19339a, 0, this.f19341c);
        sb6.append(iVar.f19298b, 0, iVar.f19299c);
        char[] cArr = iVar.f19298b;
        int i16 = iVar.f19300d;
        sb6.append(cArr, i16, iVar.f19297a - i16);
        String str = this.f19339a;
        sb6.append((CharSequence) str, this.f19342d, str.length());
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "sb.toString()");
        return string;
    }
}
