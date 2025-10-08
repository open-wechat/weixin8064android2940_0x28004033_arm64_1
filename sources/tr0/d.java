package tr0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f366714d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f366715e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ d[] f366716f;

    static {
        d dVar = new d("Center", 0);
        f366714d = dVar;
        d dVar2 = new d("Top", 1);
        f366715e = dVar2;
        d[] dVarArr = {dVar, dVar2};
        f366716f = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f366716f.clone();
    }
}
