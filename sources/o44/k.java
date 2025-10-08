package o44;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final k f316489d;

    /* renamed from: e, reason: collision with root package name */
    public static final k f316490e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ k[] f316491f;

    static {
        k kVar = new k("Succeeded", 0, 100);
        f316489d = kVar;
        k kVar2 = new k("Failed", 1, 101);
        f316490e = kVar2;
        k[] kVarArr = {kVar, kVar2, new k("Error", 2, 102), new k("Help", 3, 103)};
        f316491f = kVarArr;
        wh5.b.a(kVarArr);
    }

    public k(String str, int i16, int i17) {
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f316491f.clone();
    }
}
