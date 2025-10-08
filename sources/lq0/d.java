package lq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f299251d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f299252e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f299253f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ d[] f299254g;

    static {
        d dVar = new d("None", 0);
        f299251d = dVar;
        d dVar2 = new d("Normal", 1);
        f299252e = dVar2;
        d dVar3 = new d("Snapped", 2);
        f299253f = dVar3;
        d[] dVarArr = {dVar, dVar2, dVar3};
        f299254g = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f299254g.clone();
    }
}
