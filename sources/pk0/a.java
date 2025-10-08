package pk0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f327853d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f327854e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a[] f327855f;

    static {
        a aVar = new a("OK", 0);
        f327853d = aVar;
        a aVar2 = new a("FAIL", 1);
        f327854e = aVar2;
        a[] aVarArr = {aVar, aVar2};
        f327855f = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f327855f.clone();
    }
}
