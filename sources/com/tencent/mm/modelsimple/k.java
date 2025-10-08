package com.tencent.mm.modelsimple;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ k[] f67217d;

    static {
        k[] kVarArr = {new k("kExtDeviceOpLogDefault", 0, 0), new k("kExtDeviceOpLogPushLoginUrlAutoLogin", 1, 1), new k("kExtDeviceOpLogKeepLoggedIn", 2, 2)};
        f67217d = kVarArr;
        wh5.b.a(kVarArr);
    }

    public k(String str, int i16, int i17) {
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f67217d.clone();
    }
}
