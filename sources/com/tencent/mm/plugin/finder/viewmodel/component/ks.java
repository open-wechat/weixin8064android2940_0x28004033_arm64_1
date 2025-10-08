package com.tencent.mm.plugin.finder.viewmodel.component;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class ks {

    /* renamed from: d, reason: collision with root package name */
    public static final ks f126921d;

    /* renamed from: e, reason: collision with root package name */
    public static final ks f126922e;

    /* renamed from: f, reason: collision with root package name */
    public static final ks f126923f;

    /* renamed from: g, reason: collision with root package name */
    public static final ks f126924g;

    /* renamed from: h, reason: collision with root package name */
    public static final ks f126925h;

    /* renamed from: i, reason: collision with root package name */
    public static final ks f126926i;

    /* renamed from: m, reason: collision with root package name */
    public static final ks f126927m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ ks[] f126928n;

    static {
        ks ksVar = new ks("HIDE", 0);
        f126921d = ksVar;
        ks ksVar2 = new ks("PREPARE", 1);
        f126922e = ksVar2;
        ks ksVar3 = new ks("SHOWING_HEADER", 2);
        f126923f = ksVar3;
        ks ksVar4 = new ks("SHOWING_CONTENT", 3);
        f126924g = ksVar4;
        ks ksVar5 = new ks("SHOWING_SCORE", 4);
        f126925h = ksVar5;
        ks ksVar6 = new ks("SHOWING_FLUTTER", 5);
        f126926i = ksVar6;
        ks ksVar7 = new ks("SHOWING_FLUTTER_FINISH", 6);
        f126927m = ksVar7;
        ks[] ksVarArr = {ksVar, ksVar2, ksVar3, ksVar4, ksVar5, ksVar6, ksVar7};
        f126928n = ksVarArr;
        wh5.b.a(ksVarArr);
    }

    public ks(String str, int i16) {
    }

    public static ks valueOf(String str) {
        return (ks) Enum.valueOf(ks.class, str);
    }

    public static ks[] values() {
        return (ks[]) f126928n.clone();
    }
}
