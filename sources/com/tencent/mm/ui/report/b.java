package com.tencent.mm.ui.report;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final b f196449e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f196450f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f196451g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ b[] f196452h;

    /* renamed from: d, reason: collision with root package name */
    public final int f196453d;

    static {
        b bVar = new b("BUBBLE_UNKNOWN", 0, 0);
        f196449e = bVar;
        b bVar2 = new b("BUBBLE_STOP_DOWNLOAD", 1, 1);
        f196450f = bVar2;
        b bVar3 = new b("BUBBLE_CONTINUE_DOWNLOAD", 2, 2);
        f196451g = bVar3;
        b[] bVarArr = {bVar, bVar2, bVar3};
        f196452h = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16, int i17) {
        this.f196453d = i17;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f196452h.clone();
    }
}
