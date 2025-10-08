package xo0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f425696d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f425697e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ d[] f425698f;

    static {
        d dVar = new d("EDIT", 0, 0);
        f425696d = dVar;
        d dVar2 = new d("STYLE", 1, 1);
        f425697e = dVar2;
        d[] dVarArr = {dVar, dVar2};
        f425698f = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16, int i17) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f425698f.clone();
    }
}
