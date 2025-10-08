package com.tencent.mm.plugin.webview.webcompt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    public static final f f177602d;

    /* renamed from: e, reason: collision with root package name */
    public static final f f177603e;

    /* renamed from: f, reason: collision with root package name */
    public static final f f177604f;

    /* renamed from: g, reason: collision with root package name */
    public static final f f177605g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ f[] f177606h;

    static {
        f fVar = new f("NA", 0);
        f177602d = fVar;
        f fVar2 = new f("CACHE", 1);
        f177603e = fVar2;
        f fVar3 = new f("NETWORK", 2);
        f177604f = fVar3;
        f fVar4 = new f("ASSETS", 3);
        f177605g = fVar4;
        f[] fVarArr = {fVar, fVar2, fVar3, fVar4};
        f177606h = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f177606h.clone();
    }
}
