package com.tencent.mm.plugin.appbrand.jsapi.biz;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f75463d;

    static {
        a[] aVarArr = {new a("ENTER_INTRO", 0, 0), new a("ENTER_BIND", 1, 1)};
        f75463d = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, int i17) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f75463d.clone();
    }
}
