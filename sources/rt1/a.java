package rt1;

import wh5.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f349408d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f349409e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f349410f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f349411g;

    /* renamed from: h, reason: collision with root package name */
    public static final a f349412h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ a[] f349413i;

    static {
        a aVar = new a("None", 0);
        f349408d = aVar;
        a aVar2 = new a("Trim", 1);
        f349409e = aVar2;
        a aVar3 = new a("Preview", 2);
        f349410f = aVar3;
        a aVar4 = new a("Clip", 3);
        f349411g = aVar4;
        a aVar5 = new a("AddText", 4);
        f349412h = aVar5;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5};
        f349413i = aVarArr;
        b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f349413i.clone();
    }
}
