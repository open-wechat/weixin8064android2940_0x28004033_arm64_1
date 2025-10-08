package com.tencent.mm.ui.report;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class d {

    /* renamed from: e, reason: collision with root package name */
    public static final d f196480e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ d[] f196481f;

    /* renamed from: d, reason: collision with root package name */
    public final int f196482d;

    static {
        d dVar = new d("UI_TYPE_NEW", 0, 1);
        d dVar2 = new d("UI_TYPE_OLD", 1, 2);
        f196480e = dVar2;
        d[] dVarArr = {dVar, dVar2};
        f196481f = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16, int i17) {
        this.f196482d = i17;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f196481f.clone();
    }
}
