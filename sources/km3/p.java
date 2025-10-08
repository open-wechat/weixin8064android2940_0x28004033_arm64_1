package km3;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import java.util.Locale;
import o10.u;
import oh5.f0;
import ph5.z;

/* loaded from: classes.dex */
public final class p extends pb3.a {

    /* renamed from: d */
    public final int f291509d;

    /* renamed from: e */
    public final d3 f291510e;

    /* renamed from: f */
    public final int f291511f;

    /* renamed from: g */
    public fs2.q f291512g;

    /* renamed from: h */
    public boolean f291513h;

    /* renamed from: i */
    public final int f291514i;

    /* renamed from: m */
    public final String f291515m;

    /* renamed from: n */
    public final String f291516n;

    public p(int i16, d3 contact, int i17, e2 e2Var, int i18, kotlin.jvm.internal.i iVar) {
        f0 f0Var;
        e2Var = (i18 & 8) != 0 ? null : e2Var;
        kotlin.jvm.internal.o.g(contact, "contact");
        this.f291509d = i16;
        this.f291510e = contact;
        this.f291511f = i17;
        this.f291514i = 127;
        String upperCase = "";
        this.f291515m = "";
        this.f291516n = "";
        if (i17 == 2) {
            String strF0 = !x8.K0(contact.F0()) ? contact.F0() : e2Var != null ? e2Var.I0(contact.h1()) : null;
            strF0 = x8.K0(strF0) ? contact.k2() : strF0;
            if (strF0 != null) {
                Locale locale = Locale.getDefault();
                kotlin.jvm.internal.o.f(locale, "getDefault(...)");
                upperCase = strF0.toUpperCase(locale);
                kotlin.jvm.internal.o.f(upperCase, "toUpperCase(...)");
            }
            ((u) ((q10.q) n0.c(q10.q.class))).getClass();
            String strJ = es2.n.j(upperCase);
            char c16 = '{';
            if (strJ != null) {
                Locale locale2 = Locale.getDefault();
                kotlin.jvm.internal.o.f(locale2, "getDefault(...)");
                String upperCase2 = strJ.toUpperCase(locale2);
                kotlin.jvm.internal.o.f(upperCase2, "toUpperCase(...)");
                this.f291516n = upperCase2.concat("\u007f");
                char[] charArray = upperCase2.toCharArray();
                kotlin.jvm.internal.o.f(charArray, "toCharArray(...)");
                Character chO = z.O(charArray, 0);
                char cCharValue = chO != null ? chO.charValue() : ' ';
                if ('a' <= cCharValue && cCharValue < '{') {
                    cCharValue = (char) (cCharValue - ' ');
                } else {
                    if (!('A' <= cCharValue && cCharValue < '[')) {
                        cCharValue = '{';
                    }
                }
                this.f291514i = cCharValue;
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                this.f291516n = upperCase.concat("\u007f");
                char[] charArray2 = upperCase.toCharArray();
                kotlin.jvm.internal.o.f(charArray2, "toCharArray(...)");
                Character chO2 = z.O(charArray2, 0);
                char cCharValue2 = chO2 != null ? chO2.charValue() : ' ';
                if ('a' <= cCharValue2 && cCharValue2 < '{') {
                    c16 = (char) (cCharValue2 - ' ');
                } else {
                    if ('A' <= cCharValue2 && cCharValue2 < '[') {
                        c16 = cCharValue2;
                    }
                }
                this.f291514i = c16;
            }
            String str = this.f291516n + upperCase;
            this.f291516n = str;
            int i19 = this.f291514i;
            this.f291515m = (i19 < 65 || i19 > 90) ? "#" : String.valueOf((char) i19);
            m2.j("MicroMsg.RingtoneAtSomeoneLiveItem", "uiDisplayName:" + upperCase + " showHeadCode:" + ((char) this.f291514i) + " compareContent:" + str, null);
        }
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        p other = (p) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return kotlin.jvm.internal.o.b(this.f291510e, other.f291510e) && kotlin.jvm.internal.o.b(this.f291512g, other.f291512g) && this.f291513h == other.f291513h;
    }

    @Override // pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        p other = (p) obj;
        kotlin.jvm.internal.o.g(other, "other");
        int i16 = other.f291511f;
        int i17 = this.f291511f;
        int i18 = kotlin.jvm.internal.o.i(i17, i16);
        if (i18 != 0) {
            return i18;
        }
        if (i17 == 1) {
            return kotlin.jvm.internal.o.i(this.f291509d, other.f291509d);
        }
        int i19 = kotlin.jvm.internal.o.i(this.f291514i, other.f291514i);
        return i19 == 0 ? this.f291516n.compareTo(other.f291516n) : i19;
    }

    @Override // pb3.a, c75.c
    public int h() {
        return this.f291511f;
    }

    @Override // pb3.d
    public String v() {
        return this.f291510e.h1() + '-' + this.f291511f;
    }
}
