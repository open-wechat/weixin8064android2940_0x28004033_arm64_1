package p42;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f324228d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f324229e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f324230f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ d[] f324231g;

    static {
        d dVar = new d("Finder", 0);
        f324228d = dVar;
        d dVar2 = new d("Live", 1);
        f324229e = dVar2;
        d dVar3 = new d("Other", 2);
        f324230f = dVar3;
        d[] dVarArr = {dVar, dVar2, dVar3};
        f324231g = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f324231g.clone();
    }
}
