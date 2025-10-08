package bh1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f15871d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f15872e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f15873f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ b[] f15874g;

    static {
        b bVar = new b("PACKAGE", 0);
        f15871d = bVar;
        b bVar2 = new b("DATA_ALL", 1);
        f15872e = bVar2;
        b bVar3 = new b("DATA_PART", 2);
        f15873f = bVar3;
        b[] bVarArr = {bVar, bVar2, bVar3};
        f15874g = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f15874g.clone();
    }
}
