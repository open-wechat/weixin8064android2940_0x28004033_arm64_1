package com.tencent.mm.ui.chatting.atsomeone;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import es2.n;
import fs2.q;
import java.util.Locale;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import o10.u;
import oh5.f0;
import ph5.z;

/* loaded from: classes.dex */
public final class b extends pb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final int f186830d;

    /* renamed from: e, reason: collision with root package name */
    public final d3 f186831e;

    /* renamed from: f, reason: collision with root package name */
    public final int f186832f;

    /* renamed from: g, reason: collision with root package name */
    public q f186833g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f186834h;

    /* renamed from: i, reason: collision with root package name */
    public final int f186835i;

    /* renamed from: m, reason: collision with root package name */
    public final String f186836m;

    /* renamed from: n, reason: collision with root package name */
    public final String f186837n;

    public b(int i16, d3 contact, int i17, e2 e2Var, int i18, i iVar) {
        f0 f0Var;
        e2Var = (i18 & 8) != 0 ? null : e2Var;
        o.g(contact, "contact");
        this.f186830d = i16;
        this.f186831e = contact;
        this.f186832f = i17;
        this.f186835i = 127;
        String upperCase = "";
        this.f186836m = "";
        this.f186837n = "";
        if (i17 == 2) {
            String strF0 = !x8.K0(contact.F0()) ? contact.F0() : e2Var != null ? e2Var.I0(contact.h1()) : null;
            strF0 = x8.K0(strF0) ? contact.k2() : strF0;
            if (strF0 != null) {
                Locale locale = Locale.getDefault();
                o.f(locale, "getDefault(...)");
                upperCase = strF0.toUpperCase(locale);
                o.f(upperCase, "toUpperCase(...)");
            }
            ((u) ((q10.q) n0.c(q10.q.class))).getClass();
            String strJ = n.j(upperCase);
            char c16 = '{';
            if (strJ != null) {
                Locale locale2 = Locale.getDefault();
                o.f(locale2, "getDefault(...)");
                String upperCase2 = strJ.toUpperCase(locale2);
                o.f(upperCase2, "toUpperCase(...)");
                this.f186837n = upperCase2.concat("\u007f");
                char[] charArray = upperCase2.toCharArray();
                o.f(charArray, "toCharArray(...)");
                Character chO = z.O(charArray, 0);
                char cCharValue = chO != null ? chO.charValue() : ' ';
                if ('a' <= cCharValue && cCharValue < '{') {
                    cCharValue = (char) (cCharValue - ' ');
                } else {
                    if (!('A' <= cCharValue && cCharValue < '[')) {
                        cCharValue = '{';
                    }
                }
                this.f186835i = cCharValue;
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                this.f186837n = upperCase.concat("\u007f");
                char[] charArray2 = upperCase.toCharArray();
                o.f(charArray2, "toCharArray(...)");
                Character chO2 = z.O(charArray2, 0);
                char cCharValue2 = chO2 != null ? chO2.charValue() : ' ';
                if ('a' <= cCharValue2 && cCharValue2 < '{') {
                    c16 = (char) (cCharValue2 - ' ');
                } else {
                    if ('A' <= cCharValue2 && cCharValue2 < '[') {
                        c16 = cCharValue2;
                    }
                }
                this.f186835i = c16;
            }
            String str = this.f186837n + upperCase;
            this.f186837n = str;
            int i19 = this.f186835i;
            this.f186836m = (i19 < 65 || i19 > 90) ? "#" : String.valueOf((char) i19);
            m2.j("MicroMsg.AtSomeoneLiveItem", "uiDisplayName:" + upperCase + " showHeadCode:" + ((char) this.f186835i) + " compareContent:" + str, null);
        }
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        b other = (b) obj;
        o.g(other, "other");
        return o.b(this.f186831e, other.f186831e) && o.b(this.f186833g, other.f186833g) && this.f186834h == other.f186834h;
    }

    @Override // pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        b other = (b) obj;
        o.g(other, "other");
        int i16 = other.f186832f;
        int i17 = this.f186832f;
        int i18 = o.i(i17, i16);
        if (i18 != 0) {
            return i18;
        }
        if (i17 == 1) {
            return o.i(this.f186830d, other.f186830d);
        }
        int i19 = o.i(this.f186835i, other.f186835i);
        return i19 == 0 ? this.f186837n.compareTo(other.f186837n) : i19;
    }

    @Override // pb3.a, c75.c
    public int h() {
        return this.f186832f;
    }

    @Override // pb3.d
    public String v() {
        return this.f186831e.h1() + '-' + this.f186832f;
    }
}
