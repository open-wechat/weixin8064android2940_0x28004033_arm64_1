package k30;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f285937d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f285938e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f285939f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ d[] f285940g;

    static {
        d dVar = new d("Start", 0);
        f285937d = dVar;
        d dVar2 = new d("Progress", 1);
        f285938e = dVar2;
        d dVar3 = new d("Finish", 2);
        f285939f = dVar3;
        d[] dVarArr = {dVar, dVar2, dVar3};
        f285940g = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f285940g.clone();
    }
}
