package com.tencent.mm.plugin.appbrand.jsapi.webrtc;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class i0 {

    /* renamed from: d, reason: collision with root package name */
    public static final i0 f78906d;

    /* renamed from: e, reason: collision with root package name */
    public static final i0 f78907e;

    /* renamed from: f, reason: collision with root package name */
    public static final i0 f78908f;

    /* renamed from: g, reason: collision with root package name */
    public static final i0 f78909g;

    /* renamed from: h, reason: collision with root package name */
    public static final i0 f78910h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ i0[] f78911i;

    static {
        i0 i0Var = new i0("ErrOk", 0);
        f78906d = i0Var;
        i0 i0Var2 = new i0("ErrNoWebRTCRuntime", 1);
        f78907e = i0Var2;
        i0 i0Var3 = new i0("ErrWebRTCRuntimeReleased", 2);
        f78908f = i0Var3;
        i0 i0Var4 = new i0("ErrNoMediaStreamTrackId", 3);
        f78909g = i0Var4;
        i0 i0Var5 = new i0("ErrInternal", 4);
        f78910h = i0Var5;
        i0[] i0VarArr = {i0Var, i0Var2, i0Var3, i0Var4, i0Var5};
        f78911i = i0VarArr;
        wh5.b.a(i0VarArr);
    }

    public i0(String str, int i16) {
    }

    public static i0 valueOf(String str) {
        return (i0) Enum.valueOf(i0.class, str);
    }

    public static i0[] values() {
        return (i0[]) f78911i.clone();
    }
}
