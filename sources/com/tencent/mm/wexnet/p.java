package com.tencent.mm.wexnet;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: d, reason: collision with root package name */
    public static final p f200992d;

    /* renamed from: e, reason: collision with root package name */
    public static final p f200993e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ p[] f200994f;

    static {
        p pVar = new p("EVENT", 0);
        f200992d = pVar;
        p pVar2 = new p("CHECKING", 1);
        f200993e = pVar2;
        p[] pVarArr = {pVar, pVar2};
        f200994f = pVarArr;
        wh5.b.a(pVarArr);
    }

    public p(String str, int i16) {
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) f200994f.clone();
    }
}
