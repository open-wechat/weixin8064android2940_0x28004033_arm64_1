package com.tencent.mm.plugin.lite.ui;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    public static final f f135743d;

    /* renamed from: e, reason: collision with root package name */
    public static final f f135744e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ f[] f135745f;

    static {
        f fVar = new f("HORIZONTAL", 0);
        f135743d = fVar;
        f fVar2 = new f("VERTICAL", 1);
        f135744e = fVar2;
        f[] fVarArr = {fVar, fVar2};
        f135745f = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f135745f.clone();
    }
}
