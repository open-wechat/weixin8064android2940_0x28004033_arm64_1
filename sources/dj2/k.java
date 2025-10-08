package dj2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final k f211923d;

    /* renamed from: e, reason: collision with root package name */
    public static final k f211924e;

    /* renamed from: f, reason: collision with root package name */
    public static final k f211925f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ k[] f211926g;

    static {
        k kVar = new k("IDLE", 0);
        f211923d = kVar;
        k kVar2 = new k("ONE", 1);
        f211924e = kVar2;
        k kVar3 = new k("TWO", 2);
        f211925f = kVar3;
        k[] kVarArr = {kVar, kVar2, kVar3};
        f211926g = kVarArr;
        wh5.b.a(kVarArr);
    }

    public k(String str, int i16) {
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f211926g.clone();
    }
}
