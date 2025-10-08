package nj0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f311832d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f311833e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f311834f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ b[] f311835g;

    static {
        b bVar = new b("LOW", 0);
        f311832d = bVar;
        b bVar2 = new b("NORMAL", 1);
        f311833e = bVar2;
        b bVar3 = new b("HIGH", 2);
        f311834f = bVar3;
        b[] bVarArr = {bVar, bVar2, bVar3};
        f311835g = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f311835g.clone();
    }
}
