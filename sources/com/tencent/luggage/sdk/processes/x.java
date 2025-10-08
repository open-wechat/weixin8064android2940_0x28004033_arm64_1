package com.tencent.luggage.sdk.processes;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class x {

    /* renamed from: d, reason: collision with root package name */
    public static final x f29215d;

    /* renamed from: e, reason: collision with root package name */
    public static final x f29216e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ x[] f29217f;

    static {
        x xVar = new x("CREATE_NEW", 0);
        f29215d = xVar;
        x xVar2 = new x("RESUME_EXISTED", 1);
        f29216e = xVar2;
        x[] xVarArr = {xVar, xVar2};
        f29217f = xVarArr;
        wh5.b.a(xVarArr);
    }

    public x(String str, int i16) {
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) f29217f.clone();
    }
}
