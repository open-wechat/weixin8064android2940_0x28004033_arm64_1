package com.tencent.mm.plugin.appbrand.menu;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class t {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ t[] f81028d;

    static {
        t[] tVarArr = {new t("GameLiveStateChangeEvent_End", 0), new t("GameLiveStateChangeEvent_Start", 1), new t("GameLiveStateChangeEvent_PreStart", 2), new t("GameLiveStateChangeEvent_Cancel", 3), new t("GameLiveStateChangeEvent_MenuClick", 4)};
        f81028d = tVarArr;
        wh5.b.a(tVarArr);
    }

    public t(String str, int i16) {
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) f81028d.clone();
    }
}
