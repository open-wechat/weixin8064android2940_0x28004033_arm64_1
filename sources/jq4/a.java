package jq4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f282295d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f282296e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a[] f282297f;

    static {
        a aVar = new a("CREATE", 0);
        f282295d = aVar;
        a aVar2 = new a("SKIP", 1);
        f282296e = aVar2;
        a[] aVarArr = {aVar, aVar2};
        f282297f = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f282297f.clone();
    }
}
