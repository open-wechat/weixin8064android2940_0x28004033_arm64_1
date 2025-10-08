package qm;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class d {

    /* renamed from: e, reason: collision with root package name */
    public static final d f338057e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f338058f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ d[] f338059g;

    /* renamed from: d, reason: collision with root package name */
    public final int f338060d;

    static {
        d dVar = new d("UnTop", 0, 1);
        f338057e = dVar;
        d dVar2 = new d("Top", 1, 2);
        f338058f = dVar2;
        d[] dVarArr = {dVar, dVar2};
        f338059g = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16, int i17) {
        this.f338060d = i17;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f338059g.clone();
    }
}
