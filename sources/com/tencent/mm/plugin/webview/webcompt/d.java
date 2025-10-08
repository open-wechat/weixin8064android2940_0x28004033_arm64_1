package com.tencent.mm.plugin.webview.webcompt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f177583d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f177584e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f177585f;

    /* renamed from: g, reason: collision with root package name */
    public static final d f177586g;

    /* renamed from: h, reason: collision with root package name */
    public static final d f177587h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ d[] f177588i;

    static {
        d dVar = new d("NA", 0);
        f177583d = dVar;
        d dVar2 = new d("PARAM", 1);
        f177584e = dVar2;
        d dVar3 = new d("SDCARD", 2);
        f177585f = dVar3;
        d dVar4 = new d("SDCARD_PKG", 3);
        f177586g = dVar4;
        d dVar5 = new d("COMMAND", 4);
        f177587h = dVar5;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5};
        f177588i = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f177588i.clone();
    }
}
