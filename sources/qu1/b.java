package qu1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f340172d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f340173e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f340174f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ b[] f340175g;

    static {
        b bVar = new b("Up", 0);
        f340172d = bVar;
        b bVar2 = new b("Down", 1);
        f340173e = bVar2;
        b bVar3 = new b("None", 2);
        f340174f = bVar3;
        b[] bVarArr = {bVar, bVar2, bVar3};
        f340175g = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f340175g.clone();
    }
}
