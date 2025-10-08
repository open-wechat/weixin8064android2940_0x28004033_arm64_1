package com.tencent.mm.plugin.finder.gallery;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f105521d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f105522e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ c[] f105523f;

    static {
        c cVar = new c("GALLERY", 0);
        f105521d = cVar;
        c cVar2 = new c("SEARCH", 1);
        f105522e = cVar2;
        c[] cVarArr = {cVar, cVar2};
        f105523f = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f105523f.clone();
    }
}
