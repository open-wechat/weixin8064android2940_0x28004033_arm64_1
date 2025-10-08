package com.tencent.mm.plugin.appbrand.appusage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class i6 {

    /* renamed from: e, reason: collision with root package name */
    public static final h6 f72059e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ i6[] f72060f;

    /* renamed from: d, reason: collision with root package name */
    public final int f72061d;

    static {
        i6[] i6VarArr = {new i6("MODIFY_HISTORY_LIST", 0, 1), new i6("MODIFY_STAR_LIST", 1, 2), new i6("DELETE_HISTORY_LIST", 2, 3), new i6("DELETE_STAR_LIST", 3, 4)};
        f72060f = i6VarArr;
        wh5.b.a(i6VarArr);
        f72059e = new h6(null);
    }

    public i6(String str, int i16, int i17) {
        this.f72061d = i17;
    }

    public static i6 valueOf(String str) {
        return (i6) Enum.valueOf(i6.class, str);
    }

    public static i6[] values() {
        return (i6[]) f72060f.clone();
    }
}
