package com.tencent.mm.plugin.webview.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f172723d;

    static {
        a[] aVarArr = {new a("MP_ARTICLE", 0, 1), new a("H5_LINK", 1, 2)};
        f172723d = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, int i17) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f172723d.clone();
    }
}
