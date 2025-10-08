package kj3;

import com.google.android.gms.stats.CodePackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class e {

    /* renamed from: e, reason: collision with root package name */
    public static final e f290623e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f290624f;

    /* renamed from: g, reason: collision with root package name */
    public static final e f290625g;

    /* renamed from: h, reason: collision with root package name */
    public static final e f290626h;

    /* renamed from: i, reason: collision with root package name */
    public static final e f290627i;

    /* renamed from: m, reason: collision with root package name */
    public static final e f290628m;

    /* renamed from: n, reason: collision with root package name */
    public static final e f290629n;

    /* renamed from: o, reason: collision with root package name */
    public static final e f290630o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ e[] f290631p;

    /* renamed from: d, reason: collision with root package name */
    public final int f290632d;

    static {
        e eVar = new e("TEXT", 0, 1);
        f290623e = eVar;
        e eVar2 = new e("EMOJI", 1, 2);
        f290624f = eVar2;
        e eVar3 = new e(CodePackage.LOCATION, 2, 3);
        f290625g = eVar3;
        e eVar4 = new e("TIP", 3, 4);
        f290626h = eVar4;
        e eVar5 = new e("LYRICS", 4, 5);
        f290627i = eVar5;
        e eVar6 = new e("CAPTION", 5, 6);
        f290628m = eVar6;
        e eVar7 = new e("RECORD_CAPTION", 6, 7);
        f290629n = eVar7;
        e eVar8 = new e("PAG_STICKER", 7, 8);
        f290630o = eVar8;
        e[] eVarArr = {eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7, eVar8};
        f290631p = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16, int i17) {
        this.f290632d = i17;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f290631p.clone();
    }
}
