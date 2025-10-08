package np2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f313279d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f313280e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f313281f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ d[] f313282g;

    static {
        d dVar = new d("NewLife", 0);
        f313279d = dVar;
        d dVar2 = new d("Finder", 1);
        f313280e = dVar2;
        d dVar3 = new d("Live", 2);
        f313281f = dVar3;
        d[] dVarArr = {dVar, dVar2, dVar3};
        f313282g = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f313282g.clone();
    }
}
