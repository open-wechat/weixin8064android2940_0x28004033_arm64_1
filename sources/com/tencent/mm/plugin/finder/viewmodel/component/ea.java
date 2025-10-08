package com.tencent.mm.plugin.finder.viewmodel.component;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class ea {

    /* renamed from: e, reason: collision with root package name */
    public static final ea f126214e;

    /* renamed from: f, reason: collision with root package name */
    public static final ea f126215f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ ea[] f126216g;

    /* renamed from: d, reason: collision with root package name */
    public final int f126217d;

    static {
        ea eaVar = new ea("FAVORITE", 0, 1);
        f126214e = eaVar;
        ea eaVar2 = new ea("LIKE", 1, 2);
        f126215f = eaVar2;
        ea[] eaVarArr = {eaVar, eaVar2};
        f126216g = eaVarArr;
        wh5.b.a(eaVarArr);
    }

    public ea(String str, int i16, int i17) {
        this.f126217d = i17;
    }

    public static ea valueOf(String str) {
        return (ea) Enum.valueOf(ea.class, str);
    }

    public static ea[] values() {
        return (ea[]) f126216g.clone();
    }
}
