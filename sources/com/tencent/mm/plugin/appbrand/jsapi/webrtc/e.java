package com.tencent.mm.plugin.appbrand.jsapi.webrtc;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f78874d;

    /* renamed from: e, reason: collision with root package name */
    public static final e f78875e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ e[] f78876f;

    static {
        e eVar = new e("Surface", 0);
        f78874d = eVar;
        e eVar2 = new e("Texture", 1);
        f78875e = eVar2;
        e[] eVarArr = {eVar, eVar2};
        f78876f = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f78876f.clone();
    }
}
