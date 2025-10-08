package com.tencent.mm.plugin.emoji.ui;

import android.os.LocaleList;
import java.util.ArrayList;
import java.util.Locale;

/* loaded from: classes11.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final d1 f92525d = new d1();

    public d1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ut1.t it = (ut1.t) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String hexString = Integer.toHexString(it.f375620c);
        kotlin.jvm.internal.o.f(hexString, "toHexString(...)");
        String strSubstring = hexString.substring(2);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        LocaleList localeList = LocaleList.getDefault();
        kotlin.jvm.internal.o.f(localeList, "getDefault()");
        ArrayList arrayList = new ArrayList();
        int size = localeList.size();
        for (int i16 = 0; i16 < size; i16++) {
            Locale locale = localeList.get(i16);
            kotlin.jvm.internal.o.f(locale, "localeList[i]");
            arrayList.add(new d3.a(locale));
        }
        d3.e platformLocale = (d3.e) arrayList.get(0);
        kotlin.jvm.internal.o.g(platformLocale, "platformLocale");
        String upperCase = strSubstring.toUpperCase(((d3.a) platformLocale).f207647a);
        kotlin.jvm.internal.o.f(upperCase, "this as java.lang.String).toUpperCase(locale)");
        return upperCase;
    }
}
