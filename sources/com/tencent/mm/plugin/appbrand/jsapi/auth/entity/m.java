package com.tencent.mm.plugin.appbrand.jsapi.auth.entity;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class m {

    /* renamed from: e, reason: collision with root package name */
    public static final m f75049e;

    /* renamed from: f, reason: collision with root package name */
    public static final m f75050f;

    /* renamed from: g, reason: collision with root package name */
    public static final m f75051g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ m[] f75052h;

    /* renamed from: d, reason: collision with root package name */
    public final int f75053d;

    static {
        m mVar = new m("NO_ACTION", 0, 1);
        f75049e = mVar;
        m mVar2 = new m("CREATE_FAIL", 1, 2);
        f75050f = mVar2;
        m mVar3 = new m("CREATE_SUCCESS", 2, 3);
        f75051g = mVar3;
        m[] mVarArr = {mVar, mVar2, mVar3};
        f75052h = mVarArr;
        wh5.b.a(mVarArr);
    }

    public m(String str, int i16, int i17) {
        this.f75053d = i17;
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f75052h.clone();
    }
}
