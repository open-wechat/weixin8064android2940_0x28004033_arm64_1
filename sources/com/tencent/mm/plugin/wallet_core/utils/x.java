package com.tencent.mm.plugin.wallet_core.utils;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class x {

    /* renamed from: e, reason: collision with root package name */
    public static final w f170961e;

    /* renamed from: f, reason: collision with root package name */
    public static final x f170962f;

    /* renamed from: g, reason: collision with root package name */
    public static final x f170963g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ x[] f170964h;

    /* renamed from: d, reason: collision with root package name */
    public final int f170965d;

    static {
        x xVar = new x("Continue", 0, 0);
        f170962f = xVar;
        x xVar2 = new x("Abort", 1, 1);
        x xVar3 = new x("Cancel", 2, 2);
        x xVar4 = new x("Exit", 3, 3);
        f170963g = xVar4;
        x[] xVarArr = {xVar, xVar2, xVar3, xVar4};
        f170964h = xVarArr;
        wh5.b.a(xVarArr);
        f170961e = new w(null);
    }

    public x(String str, int i16, int i17) {
        this.f170965d = i17;
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) f170964h.clone();
    }
}
