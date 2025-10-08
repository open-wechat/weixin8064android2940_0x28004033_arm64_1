package d53;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f208203d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f208204e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f208205f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ d[] f208206g;

    static {
        d dVar = new d("DOWNLOAD_ING", 0);
        f208203d = dVar;
        d dVar2 = new d("DOWNLOAD_SUCCESS", 1);
        f208204e = dVar2;
        d dVar3 = new d("DOWNLOAD_FAILED", 2);
        f208205f = dVar3;
        d[] dVarArr = {dVar, dVar2, dVar3};
        f208206g = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f208206g.clone();
    }
}
