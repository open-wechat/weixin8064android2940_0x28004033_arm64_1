package vj;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class ka {

    /* renamed from: e, reason: collision with root package name */
    public static final ja f383150e;

    /* renamed from: f, reason: collision with root package name */
    public static final ka f383151f;

    /* renamed from: g, reason: collision with root package name */
    public static final ka f383152g;

    /* renamed from: h, reason: collision with root package name */
    public static final ka f383153h;

    /* renamed from: i, reason: collision with root package name */
    public static final ka f383154i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ ka[] f383155m;

    /* renamed from: d, reason: collision with root package name */
    public final int f383156d;

    static {
        ka kaVar = new ka("Idle", 0, 0);
        f383151f = kaVar;
        ka kaVar2 = new ka("Playing", 1, 1);
        f383152g = kaVar2;
        ka kaVar3 = new ka("Loading", 2, 2);
        f383153h = kaVar3;
        ka kaVar4 = new ka("Paused", 3, 3);
        f383154i = kaVar4;
        ka[] kaVarArr = {kaVar, kaVar2, kaVar3, kaVar4};
        f383155m = kaVarArr;
        wh5.b.a(kaVarArr);
        f383150e = new ja(null);
    }

    public ka(String str, int i16, int i17) {
        this.f383156d = i17;
    }

    public static ka valueOf(String str) {
        return (ka) Enum.valueOf(ka.class, str);
    }

    public static ka[] values() {
        return (ka[]) f383155m.clone();
    }

    public final boolean h() {
        return this == f383152g || this == f383153h;
    }

    public final boolean i() {
        return this == f383151f;
    }

    public final boolean j() {
        return this == f383154i;
    }
}
