package h05;

import android.content.Context;
import android.text.SpannableString;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.Locale;
import ox0.i2;
import p53.u0;

/* loaded from: classes.dex */
public final class g extends pb3.a {

    /* renamed from: d */
    public final d3 f257296d;

    /* renamed from: e */
    public final int f257297e;

    /* renamed from: f */
    public final int f257298f;

    /* renamed from: g */
    public boolean f257299g;

    /* renamed from: h */
    public final String f257300h;

    /* renamed from: i */
    public final boolean f257301i;

    /* renamed from: m */
    public final ArrayList f257302m;

    /* renamed from: n */
    public final CharSequence f257303n;

    /* renamed from: o */
    public final CharSequence f257304o;

    /* renamed from: p */
    public final String f257305p;

    public g(d3 contact, int i16, int i17) {
        String strZ0;
        String upperCase;
        String strZ02;
        String upperCase2;
        String upperCase3;
        String upperCase4;
        String strValueOf;
        kotlin.jvm.internal.o.g(contact, "contact");
        this.f257296d = contact;
        this.f257297e = i16;
        this.f257298f = i17;
        this.f257300h = "";
        this.f257301i = true;
        ArrayList arrayList = new ArrayList(5);
        this.f257302m = arrayList;
        this.f257305p = "";
        String strAa = ((o53.a) ((u0) n0.c(u0.class))).aa(contact);
        x90.x xVar = (x90.x) n0.c(x90.x.class);
        Context context = a3.f181960a;
        float fH = is4.a.h(context, R.dimen.ia);
        ((w90.e) xVar).getClass();
        SpannableString spannableStringN = com.tencent.mm.pluginsdk.ui.span.a0.n(context, strAa, fH);
        kotlin.jvm.internal.o.f(spannableStringN, "spanForSmileyWithoutCache(...)");
        this.f257303n = spannableStringN;
        String str = contact.f248410r1;
        this.f257304o = str == null ? "" : str;
        String strG0 = contact.G0();
        if (strG0 != null && (wk5.n0.K(strG0) ^ true)) {
            strZ0 = contact.G0();
        } else {
            String strZ03 = contact.Z0();
            strZ0 = strZ03 != null && (wk5.n0.K(strZ03) ^ true) ? contact.Z0() : "";
        }
        String upperCase5 = "\u007f";
        if (strZ0 != null) {
            Locale locale = Locale.getDefault();
            kotlin.jvm.internal.o.f(locale, "getDefault(...)");
            upperCase = strZ0.toUpperCase(locale);
            kotlin.jvm.internal.o.f(upperCase, "toUpperCase(...)");
        } else {
            upperCase = "\u007f";
        }
        arrayList.add(upperCase);
        String strF0 = contact.F0();
        if (strF0 != null && (wk5.n0.K(strF0) ^ true)) {
            strZ02 = contact.F0();
        } else {
            String strZ04 = contact.Z0();
            strZ02 = strZ04 != null && (wk5.n0.K(strZ04) ^ true) ? contact.Z0() : "";
        }
        if (strZ02 != null) {
            Locale locale2 = Locale.getDefault();
            kotlin.jvm.internal.o.f(locale2, "getDefault(...)");
            upperCase2 = strZ02.toUpperCase(locale2);
            kotlin.jvm.internal.o.f(upperCase2, "toUpperCase(...)");
        } else {
            upperCase2 = "\u007f";
        }
        arrayList.add(upperCase2);
        String strZ05 = contact.Z0();
        if (strZ05 != null) {
            Locale locale3 = Locale.getDefault();
            kotlin.jvm.internal.o.f(locale3, "getDefault(...)");
            upperCase3 = strZ05.toUpperCase(locale3);
            kotlin.jvm.internal.o.f(upperCase3, "toUpperCase(...)");
        } else {
            upperCase3 = "\u007f";
        }
        arrayList.add(upperCase3);
        String strS0 = contact.S0();
        if (strS0 != null) {
            Locale locale4 = Locale.getDefault();
            kotlin.jvm.internal.o.f(locale4, "getDefault(...)");
            upperCase4 = strS0.toUpperCase(locale4);
            kotlin.jvm.internal.o.f(upperCase4, "toUpperCase(...)");
        } else {
            upperCase4 = "\u007f";
        }
        arrayList.add(upperCase4);
        String strH1 = contact.h1();
        if (strH1 != null) {
            Locale locale5 = Locale.getDefault();
            kotlin.jvm.internal.o.f(locale5, "getDefault(...)");
            upperCase5 = strH1.toUpperCase(locale5);
            kotlin.jvm.internal.o.f(upperCase5, "toUpperCase(...)");
        }
        arrayList.add(upperCase5);
        Context context2 = a3.f181960a;
        if (i17 == 123) {
            strValueOf = "#";
        } else if (i17 == 32) {
            strValueOf = context2.getString(R.string.ex);
            kotlin.jvm.internal.o.d(strValueOf);
        } else {
            strValueOf = String.valueOf((char) i17);
        }
        this.f257300h = strValueOf;
        if (d3.d4(contact.h1())) {
            mx0.b0 b0Var = (mx0.b0) n0.c(mx0.b0.class);
            String strNa = b0Var != null ? ((i2) b0Var).Na(contact.V0(), contact.O0()) : null;
            String str2 = strNa != null ? strNa : "";
            this.f257305p = str2;
            if (x8.K0(str2) || !kotlin.jvm.internal.o.b("3552365301", contact.V0())) {
                return;
            }
            this.f257305p = "@" + str2;
        }
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        g other = (g) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return kotlin.jvm.internal.o.b(this.f257296d, other.f257296d) && this.f257299g == other.f257299g && kotlin.jvm.internal.o.b(this.f257300h, other.f257300h) && this.f257301i == other.f257301i && this.f257298f == other.f257298f;
    }

    @Override // pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        g other = (g) obj;
        kotlin.jvm.internal.o.g(other, "other");
        int i16 = kotlin.jvm.internal.o.i(this.f257297e, other.f257297e);
        if (i16 == 0 && (i16 = kotlin.jvm.internal.o.i(this.f257296d.c1(), other.f257296d.c1())) == 0) {
            int i17 = 0;
            while (true) {
                ArrayList arrayList = this.f257302m;
                if (i17 < arrayList.size()) {
                    ArrayList arrayList2 = other.f257302m;
                    if (i17 < arrayList2.size()) {
                        String str = (String) arrayList.get(i17);
                        Object obj2 = arrayList2.get(i17);
                        kotlin.jvm.internal.o.f(obj2, "get(...)");
                        i16 = str.compareTo((String) obj2);
                        if (i16 != 0) {
                            break;
                        }
                        i17++;
                    } else {
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        return i16;
    }

    @Override // pb3.a, c75.c
    public int h() {
        return this.f257297e;
    }

    @Override // pb3.d
    public String v() {
        return this.f257296d.h1() + '-' + this.f257297e;
    }
}
