package rg1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f345609d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f345610e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a[] f345611f;

    static {
        a aVar = new a("PHONE", 0);
        f345609d = aVar;
        a aVar2 = new a("PC", 1);
        f345610e = aVar2;
        a[] aVarArr = {aVar, aVar2, new a("NAS", 2)};
        f345611f = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f345611f.clone();
    }
}
