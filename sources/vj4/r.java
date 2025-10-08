package vj4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class r {

    /* renamed from: e, reason: collision with root package name */
    public static final r f383551e;

    /* renamed from: f, reason: collision with root package name */
    public static final r f383552f;

    /* renamed from: g, reason: collision with root package name */
    public static final r f383553g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ r[] f383554h;

    /* renamed from: d, reason: collision with root package name */
    public final int f383555d;

    static {
        r rVar = new r("Unknown", 0, -1);
        f383551e = rVar;
        r rVar2 = new r("Main", 1, 1);
        f383552f = rVar2;
        r rVar3 = new r("Tools", 2, 2);
        f383553g = rVar3;
        r[] rVarArr = {rVar, rVar2, rVar3};
        f383554h = rVarArr;
        wh5.b.a(rVarArr);
    }

    public r(String str, int i16, int i17) {
        this.f383555d = i17;
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f383554h.clone();
    }
}
