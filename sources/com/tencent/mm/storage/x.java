package com.tencent.mm.storage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class x {

    /* renamed from: e, reason: collision with root package name */
    public static final x f183876e;

    /* renamed from: f, reason: collision with root package name */
    public static final x f183877f;

    /* renamed from: g, reason: collision with root package name */
    public static final x f183878g;

    /* renamed from: h, reason: collision with root package name */
    public static final x f183879h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ x[] f183880i;

    /* renamed from: d, reason: collision with root package name */
    public final int f183881d;

    static {
        x xVar = new x("REDDOT_REPORT_ACT_TYPE_EXPOSE_BOX", 0, 1);
        f183876e = xVar;
        x xVar2 = new x("REDDOT_REPORT_ACT_TYPE_ENTER_BOX", 1, 2);
        f183877f = xVar2;
        x xVar3 = new x("REDDOT_REPORT_ACT_TYPE_DELETE_BOX", 2, 6);
        f183878g = xVar3;
        x xVar4 = new x("REDDOT_REPORT_ACT_TYPE_EXPOSE_END_BOX", 3, 7);
        f183879h = xVar4;
        x[] xVarArr = {xVar, xVar2, xVar3, xVar4};
        f183880i = xVarArr;
        wh5.b.a(xVarArr);
    }

    public x(String str, int i16, int i17) {
        this.f183881d = i17;
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) f183880i.clone();
    }
}
