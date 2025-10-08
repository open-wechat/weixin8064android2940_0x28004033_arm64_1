package qa2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final k f334070d;

    /* renamed from: e, reason: collision with root package name */
    public static final k f334071e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ k[] f334072f;

    static {
        k kVar = new k("RED_TEAM", 0, 1);
        f334070d = kVar;
        k kVar2 = new k("BLUE_TEAM", 1, 2);
        f334071e = kVar2;
        k[] kVarArr = {kVar, kVar2};
        f334072f = kVarArr;
        wh5.b.a(kVarArr);
    }

    public k(String str, int i16, int i17) {
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f334072f.clone();
    }
}
