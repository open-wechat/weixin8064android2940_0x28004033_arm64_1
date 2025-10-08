package com.tencent.mm.plugin.appbrand.menu;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class s {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ s[] f81025d;

    static {
        s[] sVarArr = {new s("GameLiveStateChangeEndReason_Unkown", 0), new s("GameLiveStateChangeEndReason_WeAppMenu", 1), new s("GameLiveStateChangeEndReason_WeAppExit", 2), new s("GameLiveStateChangeEndReason_JsApi", 3), new s("GameLiveStateChangeEndReason_Finder", 4)};
        f81025d = sVarArr;
        wh5.b.a(sVarArr);
    }

    public s(String str, int i16) {
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) f81025d.clone();
    }
}
