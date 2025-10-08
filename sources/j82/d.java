package j82;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f278524d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f278525e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ d[] f278526f;

    static {
        d dVar = new d("MORE_THAN_GIFT", 0);
        f278524d = dVar;
        d dVar2 = new d("LESS_THAN_GIFT", 1);
        d dVar3 = new d("EQUAL_GIFT", 2);
        f278525e = dVar3;
        d[] dVarArr = {dVar, dVar2, dVar3};
        f278526f = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f278526f.clone();
    }
}
