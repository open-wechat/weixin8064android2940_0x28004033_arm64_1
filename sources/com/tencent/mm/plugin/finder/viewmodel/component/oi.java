package com.tencent.mm.plugin.finder.viewmodel.component;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class oi {

    /* renamed from: d, reason: collision with root package name */
    public static final oi f127298d;

    /* renamed from: e, reason: collision with root package name */
    public static final oi f127299e;

    /* renamed from: f, reason: collision with root package name */
    public static final oi f127300f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ oi[] f127301g;

    static {
        oi oiVar = new oi("Normal", 0);
        f127298d = oiVar;
        oi oiVar2 = new oi("Icon", 1);
        f127299e = oiVar2;
        oi oiVar3 = new oi("Loading", 2);
        f127300f = oiVar3;
        oi[] oiVarArr = {oiVar, oiVar2, oiVar3};
        f127301g = oiVarArr;
        wh5.b.a(oiVarArr);
    }

    public oi(String str, int i16) {
    }

    public static oi valueOf(String str) {
        return (oi) Enum.valueOf(oi.class, str);
    }

    public static oi[] values() {
        return (oi[]) f127301g.clone();
    }
}
