package com.tencent.mm.plugin.finder.ui.at;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import java.util.Locale;
import oh5.f0;
import rg0.j1;

/* loaded from: classes.dex */
public final class w extends s {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(int i16, d3 contact, int i17, String groupId) {
        String strI0;
        f0 f0Var;
        super(i16, contact, i17);
        kotlin.jvm.internal.o.g(contact, "contact");
        kotlin.jvm.internal.o.g(groupId, "groupId");
        if (i17 == 3) {
            if (x8.K0(contact.F0())) {
                e2 e2VarG0 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().G0(groupId);
                strI0 = e2VarG0 != null ? e2VarG0.I0(contact.h1()) : null;
            } else {
                strI0 = contact.F0();
            }
            String upperCase = "";
            strI0 = strI0 == null ? "" : strI0;
            this.f121241o = strI0;
            if (x8.K0(strI0)) {
                String strK2 = contact.k2();
                kotlin.jvm.internal.o.f(strK2, "getDisplayNick(...)");
                this.f121241o = strK2;
            }
            String str = this.f121241o;
            if (str != null) {
                Locale locale = Locale.getDefault();
                kotlin.jvm.internal.o.f(locale, "getDefault(...)");
                upperCase = str.toUpperCase(locale);
                kotlin.jvm.internal.o.f(upperCase, "toUpperCase(...)");
            }
            ((o10.u) ((q10.q) n0.c(q10.q.class))).getClass();
            String strJ = es2.n.j(upperCase);
            char c16 = '{';
            if (strJ != null) {
                Locale locale2 = Locale.getDefault();
                kotlin.jvm.internal.o.f(locale2, "getDefault(...)");
                String upperCase2 = strJ.toUpperCase(locale2);
                kotlin.jvm.internal.o.f(upperCase2, "toUpperCase(...)");
                String strConcat = upperCase2.concat("\u007f");
                kotlin.jvm.internal.o.g(strConcat, "<set-?>");
                this.f121242p = strConcat;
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
                String strConcat2 = upperCase.concat("\u007f");
                kotlin.jvm.internal.o.g(strConcat2, "<set-?>");
                this.f121242p = strConcat2;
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
            String str2 = this.f121242p + upperCase;
            kotlin.jvm.internal.o.g(str2, "<set-?>");
            this.f121242p = str2;
            int i18 = this.f121239m;
            String strValueOf = (i18 < 65 || i18 > 90) ? "#" : String.valueOf((char) i18);
            kotlin.jvm.internal.o.g(strValueOf, "<set-?>");
            this.f121240n = strValueOf;
            m2.j("MicroMsg.FinderGroupAtSomeoneLiveItem", "displayName:" + upperCase + " showHeadCode:" + ((char) this.f121239m) + " compareContent:" + this.f121242p, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.at.s, pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // com.tencent.mm.plugin.finder.ui.at.s
    public void k() {
    }
}
