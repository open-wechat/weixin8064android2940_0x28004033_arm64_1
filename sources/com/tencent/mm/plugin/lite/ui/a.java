package com.tencent.mm.plugin.lite.ui;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f135726d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f135727e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f135728f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f135729g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ a[] f135730h;

    static {
        a aVar = new a("HIDE", 0);
        f135726d = aVar;
        a aVar2 = new a("TO_TOP", 1);
        f135727e = aVar2;
        a aVar3 = new a("SHOW", 2);
        f135728f = aVar3;
        a aVar4 = new a("RESUME", 3);
        f135729g = aVar4;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4};
        f135730h = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f135730h.clone();
    }
}
