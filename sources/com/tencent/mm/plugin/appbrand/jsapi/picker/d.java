package com.tencent.mm.plugin.appbrand.jsapi.picker;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'e' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes11.dex */
public final class d {

    /* renamed from: e, reason: collision with root package name */
    public static final d f77830e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f77831f;

    /* renamed from: g, reason: collision with root package name */
    public static final d f77832g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ d[] f77833h;

    /* renamed from: d, reason: collision with root package name */
    public final DateFormat f77834d;

    static {
        Locale locale = Locale.US;
        d dVar = new d("YEAR", 0, new SimpleDateFormat("yyyy", locale));
        f77830e = dVar;
        d dVar2 = new d("MONTH", 1, new SimpleDateFormat("yyyy-MM", locale));
        f77831f = dVar2;
        d dVar3 = new d("DAY", 2, new SimpleDateFormat("yyyy-MM-dd", locale));
        f77832g = dVar3;
        f77833h = new d[]{dVar, dVar2, dVar3};
    }

    public d(String str, int i16, DateFormat dateFormat) {
        this.f77834d = dateFormat;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f77833h.clone();
    }
}
