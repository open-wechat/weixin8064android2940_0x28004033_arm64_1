package mo0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f306027d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f306028e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f306029f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ d[] f306030g;

    static {
        d dVar = new d("BEGIN", 0);
        f306027d = dVar;
        d dVar2 = new d("IN_PROGRESS", 1);
        f306028e = dVar2;
        d dVar3 = new d("END", 2);
        f306029f = dVar3;
        d[] dVarArr = {dVar, dVar2, dVar3};
        f306030g = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f306030g.clone();
    }
}
