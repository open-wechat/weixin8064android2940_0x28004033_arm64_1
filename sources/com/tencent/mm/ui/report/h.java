package com.tencent.mm.ui.report;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class h {

    /* renamed from: e, reason: collision with root package name */
    public static final h f196502e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ h[] f196503f;

    /* renamed from: g, reason: collision with root package name */
    public static final h f196504g;

    /* renamed from: h, reason: collision with root package name */
    public static final h f196505h;

    /* renamed from: i, reason: collision with root package name */
    public static final h f196506i;

    /* renamed from: d, reason: collision with root package name */
    public final int f196507d;

    static {
        h hVar = new h("FILE_DOWNLOAD_UNKNOWN", 0, 1);
        f196502e = hVar;
        h hVar2 = new h("FILE_DOWNLOAD_START", 1, 1);
        f196504g = hVar2;
        h hVar3 = new h("FILE_DOWNLOAD_PAUSE", 2, 2);
        f196505h = hVar3;
        h hVar4 = new h("FILE_DOWNLOAD_CONTINUE", 3, 3);
        f196506i = hVar4;
        h[] hVarArr = {hVar, hVar2, hVar3, hVar4};
        f196503f = hVarArr;
        wh5.b.a(hVarArr);
    }

    public h(String str, int i16, int i17) {
        this.f196507d = i17;
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f196503f.clone();
    }
}
