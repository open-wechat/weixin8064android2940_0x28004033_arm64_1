package com.tencent.mm.storage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class y {

    /* renamed from: d, reason: collision with root package name */
    public static final y f183901d;

    /* renamed from: e, reason: collision with root package name */
    public static final y f183902e;

    /* renamed from: f, reason: collision with root package name */
    public static final y f183903f;

    /* renamed from: g, reason: collision with root package name */
    public static final y f183904g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ y[] f183905h;

    static {
        y yVar = new y("Unknown", 0, 1);
        f183901d = yVar;
        y yVar2 = new y("VisibleChangeInMainSessionList", 1, 2);
        f183902e = yVar2;
        y yVar3 = new y("VisibleChangeForAppState", 2, 3);
        f183903f = yVar3;
        y yVar4 = new y("VisibleChangeForReplaceWithNewMsg", 3, 4);
        f183904g = yVar4;
        y[] yVarArr = {yVar, yVar2, yVar3, yVar4, new y("VisibleChangeForMainTabChanged", 4, 5)};
        f183905h = yVarArr;
        wh5.b.a(yVarArr);
    }

    public y(String str, int i16, int i17) {
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) f183905h.clone();
    }
}
