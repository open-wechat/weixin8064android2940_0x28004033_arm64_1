package he2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f260755d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f260756e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f260757f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ b[] f260758g;

    static {
        b bVar = new b("H_JOIN", 0);
        f260755d = bVar;
        b bVar2 = new b("NORMAL_JOIN", 1);
        f260756e = bVar2;
        b bVar3 = new b("EXCEPT_JOIN", 2);
        f260757f = bVar3;
        b[] bVarArr = {bVar, bVar2, bVar3};
        f260758g = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f260758g.clone();
    }
}
