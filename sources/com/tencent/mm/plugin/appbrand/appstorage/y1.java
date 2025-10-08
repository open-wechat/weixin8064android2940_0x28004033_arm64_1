package com.tencent.mm.plugin.appbrand.appstorage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class y1 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ y1[] f71925d;

    static {
        y1[] y1VarArr = {new y1("APP", 0, 0), new y1("GAME", 1, 0), new y1("OPEN_DATA", 2, 1), new y1("SINGLE_PAGE", 3, 2), new y1("CACHE", 4, 3), new y1("IDAAS", 5, 4)};
        f71925d = y1VarArr;
        wh5.b.a(y1VarArr);
    }

    public y1(String str, int i16, int i17) {
    }

    public static y1 valueOf(String str) {
        return (y1) Enum.valueOf(y1.class, str);
    }

    public static y1[] values() {
        return (y1[]) f71925d.clone();
    }
}
