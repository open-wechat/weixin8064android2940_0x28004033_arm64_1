package com.tencent.mm.plugin.finder.ui.at;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.util.Locale;
import oh5.f0;

/* loaded from: classes.dex */
public class s extends pb3.a {

    /* renamed from: d */
    public final int f121233d;

    /* renamed from: e */
    public final d3 f121234e;

    /* renamed from: f */
    public final int f121235f;

    /* renamed from: g */
    public fs2.w f121236g;

    /* renamed from: h */
    public fs2.q f121237h;

    /* renamed from: i */
    public boolean f121238i;

    /* renamed from: m */
    public int f121239m;

    /* renamed from: n */
    public String f121240n;

    /* renamed from: o */
    public String f121241o;

    /* renamed from: p */
    public String f121242p;

    public s(int i16, d3 contact, int i17) {
        kotlin.jvm.internal.o.g(contact, "contact");
        this.f121233d = i16;
        this.f121234e = contact;
        this.f121235f = i17;
        this.f121239m = 127;
        this.f121240n = "";
        this.f121241o = "";
        this.f121242p = "";
        k();
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        s other = (s) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return kotlin.jvm.internal.o.b(this.f121234e, other.f121234e) && kotlin.jvm.internal.o.b(this.f121237h, other.f121237h) && this.f121238i == other.f121238i;
    }

    @Override // pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        s other = (s) obj;
        kotlin.jvm.internal.o.g(other, "other");
        int i16 = other.f121235f;
        int i17 = this.f121235f;
        int i18 = kotlin.jvm.internal.o.i(i17, i16);
        if (i18 != 0) {
            return i18;
        }
        if (i17 == 2) {
            return kotlin.jvm.internal.o.i(this.f121233d, other.f121233d);
        }
        int i19 = kotlin.jvm.internal.o.i(this.f121239m, other.f121239m);
        return i19 == 0 ? this.f121242p.compareTo(other.f121242p) : i19;
    }

    @Override // pb3.a, c75.c
    public int h() {
        return this.f121235f;
    }

    public void k() {
        String upperCase;
        f0 f0Var;
        if (this.f121235f == 1) {
            d3 d3Var = this.f121234e;
            String strF0 = !x8.K0(d3Var.F0()) ? d3Var.F0() : d3Var.k2();
            if (strF0 != null) {
                Locale locale = Locale.getDefault();
                kotlin.jvm.internal.o.f(locale, "getDefault(...)");
                upperCase = strF0.toUpperCase(locale);
                kotlin.jvm.internal.o.f(upperCase, "toUpperCase(...)");
            } else {
                upperCase = "";
            }
            ((o10.u) ((q10.q) n0.c(q10.q.class))).getClass();
            String strJ = es2.n.j(upperCase);
            char c16 = '{';
            if (strJ != null) {
                Locale locale2 = Locale.getDefault();
                kotlin.jvm.internal.o.f(locale2, "getDefault(...)");
                String upperCase2 = strJ.toUpperCase(locale2);
                kotlin.jvm.internal.o.f(upperCase2, "toUpperCase(...)");
                this.f121242p = upperCase2.concat("\u007f");
                char[] charArray = upperCase2.toCharArray();
                kotlin.jvm.internal.o.f(charArray, "toCharArray(...)");
                Character chO = ph5.z.O(charArray, 0);
                char cCharValue = chO != null ? chO.charValue() : ' ';
                if ('a' <= cCharValue && cCharValue < '{') {
                    cCharValue = (char) (cCharValue - ' ');
                } else {
                    if (!('A' <= cCharValue && cCharValue < '[')) {
                        cCharValue = '{';
                    }
                }
                this.f121239m = cCharValue;
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                this.f121242p = upperCase.concat("\u007f");
                char[] charArray2 = upperCase.toCharArray();
                kotlin.jvm.internal.o.f(charArray2, "toCharArray(...)");
                Character chO2 = ph5.z.O(charArray2, 0);
                char cCharValue2 = chO2 != null ? chO2.charValue() : ' ';
                if ('a' <= cCharValue2 && cCharValue2 < '{') {
                    c16 = (char) (cCharValue2 - ' ');
                } else {
                    if ('A' <= cCharValue2 && cCharValue2 < '[') {
                        c16 = cCharValue2;
                    }
                }
                this.f121239m = c16;
            }
            this.f121242p += upperCase;
            int i16 = this.f121239m;
            this.f121240n = (i16 < 65 || i16 > 90) ? "#" : String.valueOf((char) i16);
            m2.j("MicroMsg.FinderAtSomeoneLiveItem", "uiDisplayName:" + upperCase + " showHeadCode:" + ((char) this.f121239m) + " compareContent:" + this.f121242p, null);
        }
    }

    @Override // pb3.d
    public String v() {
        return this.f121234e.h1() + '-' + this.f121235f;
    }
}
