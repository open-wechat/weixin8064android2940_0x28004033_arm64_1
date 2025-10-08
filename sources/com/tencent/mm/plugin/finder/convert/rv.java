package com.tencent.mm.plugin.finder.convert;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class rv {

    /* renamed from: d, reason: collision with root package name */
    public static final rv f98791d;

    /* renamed from: e, reason: collision with root package name */
    public static final rv f98792e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ rv[] f98793f;

    static {
        rv rvVar = new rv("TEXT", 0);
        f98791d = rvVar;
        rv rvVar2 = new rv("ARROW", 1);
        f98792e = rvVar2;
        rv[] rvVarArr = {rvVar, rvVar2};
        f98793f = rvVarArr;
        wh5.b.a(rvVarArr);
    }

    public rv(String str, int i16) {
    }

    public static rv valueOf(String str) {
        return (rv) Enum.valueOf(rv.class, str);
    }

    public static rv[] values() {
        return (rv[]) f98793f.clone();
    }
}
