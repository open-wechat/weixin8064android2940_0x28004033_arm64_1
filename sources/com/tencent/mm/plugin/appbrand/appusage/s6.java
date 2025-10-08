package com.tencent.mm.plugin.appbrand.appusage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class s6 {

    /* renamed from: d, reason: collision with root package name */
    public static final r6 f72156d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ s6[] f72157e;

    static {
        s6[] s6VarArr = {new s6("TYPE_NULL", 0), new s6("TYPE_WORDING", 1), new s6("TYPE_ICON_WORDING", 2), new s6("TYPE_ICON_WORDING_ICON2", 3), new s6("TYPE_WORDING_ICON", 4)};
        f72157e = s6VarArr;
        wh5.b.a(s6VarArr);
        f72156d = new r6(null);
    }

    public s6(String str, int i16) {
    }

    public static s6 valueOf(String str) {
        return (s6) Enum.valueOf(s6.class, str);
    }

    public static s6[] values() {
        return (s6[]) f72157e.clone();
    }
}
