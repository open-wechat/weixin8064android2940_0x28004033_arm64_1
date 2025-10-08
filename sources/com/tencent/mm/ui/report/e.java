package com.tencent.mm.ui.report;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class e {

    /* renamed from: e, reason: collision with root package name */
    public static final e f196489e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f196490f;

    /* renamed from: g, reason: collision with root package name */
    public static final e f196491g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ e[] f196492h;

    /* renamed from: d, reason: collision with root package name */
    public final int f196493d;

    static {
        e eVar = new e("FILE_CLICK_OPEN_MODE_UNKNOWN", 0, 0);
        f196489e = eVar;
        e eVar2 = new e("FILE_CLICK_OPEN_MODE_MANUAL", 1, 1);
        f196490f = eVar2;
        e eVar3 = new e("FILE_CLICK_OPEN_MODE_AUTO", 2, 2);
        f196491g = eVar3;
        e[] eVarArr = {eVar, eVar2, eVar3};
        f196492h = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16, int i17) {
        this.f196493d = i17;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f196492h.clone();
    }
}
