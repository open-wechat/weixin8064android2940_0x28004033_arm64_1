package com.tencent.mm.plugin.appbrand.report.quality;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class u {

    /* renamed from: e, reason: collision with root package name */
    public static final t f83270e;

    /* renamed from: f, reason: collision with root package name */
    public static final u f83271f;

    /* renamed from: g, reason: collision with root package name */
    public static final u f83272g;

    /* renamed from: h, reason: collision with root package name */
    public static final u f83273h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ u[] f83274i;

    /* renamed from: d, reason: collision with root package name */
    public final int f83275d;

    static {
        u uVar = new u("Is_32BitRuntime_3GUserSpace", 0, 1);
        f83271f = uVar;
        u uVar2 = new u("Is_32BitRuntime_4GUserSpace", 1, 2);
        f83272g = uVar2;
        u uVar3 = new u("Is_64BitRuntime", 2, 3);
        f83273h = uVar3;
        u[] uVarArr = {uVar, uVar2, uVar3};
        f83274i = uVarArr;
        wh5.b.a(uVarArr);
        f83270e = new t(null);
    }

    public u(String str, int i16, int i17) {
        this.f83275d = i17;
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) f83274i.clone();
    }
}
