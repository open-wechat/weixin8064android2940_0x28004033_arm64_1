package com.tencent.mm.ui.report;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class j {

    /* renamed from: e, reason: collision with root package name */
    public static final j f196515e;

    /* renamed from: f, reason: collision with root package name */
    public static final j f196516f;

    /* renamed from: g, reason: collision with root package name */
    public static final j f196517g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ j[] f196518h;

    /* renamed from: d, reason: collision with root package name */
    public final int f196519d;

    static {
        j jVar = new j("FILE_OPEN_UNKNOWN", 0, 0);
        f196515e = jVar;
        j jVar2 = new j("FILE_OPEN_BY_OTHER_APP", 1, 1);
        f196516f = jVar2;
        j jVar3 = new j("FILE_OPEN_BY_SELF", 2, 2);
        f196517g = jVar3;
        j[] jVarArr = {jVar, jVar2, jVar3};
        f196518h = jVarArr;
        wh5.b.a(jVarArr);
    }

    public j(String str, int i16, int i17) {
        this.f196519d = i17;
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f196518h.clone();
    }
}
