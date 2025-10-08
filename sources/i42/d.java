package i42;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f266699d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f266700e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f266701f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ d[] f266702g;

    static {
        d dVar = new d("NOT_DETERMINED", 0);
        f266699d = dVar;
        d dVar2 = new d("HORIZONTAL", 1);
        f266700e = dVar2;
        d dVar3 = new d("VERTICAL", 2);
        f266701f = dVar3;
        d[] dVarArr = {dVar, dVar2, dVar3};
        f266702g = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f266702g.clone();
    }
}
