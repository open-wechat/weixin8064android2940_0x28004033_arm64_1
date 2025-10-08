package f94;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final k f227549d;

    /* renamed from: e, reason: collision with root package name */
    public static final k f227550e;

    /* renamed from: f, reason: collision with root package name */
    public static final k f227551f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ k[] f227552g;

    static {
        k kVar = new k("NONE", 0);
        f227549d = kVar;
        k kVar2 = new k("CLOSED", 1);
        f227550e = kVar2;
        k kVar3 = new k("LIVE", 2);
        f227551f = kVar3;
        k[] kVarArr = {kVar, kVar2, kVar3};
        f227552g = kVarArr;
        wh5.b.a(kVarArr);
    }

    public k(String str, int i16) {
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f227552g.clone();
    }
}
