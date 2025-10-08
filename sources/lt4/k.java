package lt4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final k f300490d;

    /* renamed from: e, reason: collision with root package name */
    public static final k f300491e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ k[] f300492f;

    static {
        k kVar = new k("AND", 0);
        f300490d = kVar;
        k kVar2 = new k("OR", 1);
        f300491e = kVar2;
        k[] kVarArr = {kVar, kVar2};
        f300492f = kVarArr;
        wh5.b.a(kVarArr);
    }

    public k(String str, int i16) {
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f300492f.clone();
    }
}
