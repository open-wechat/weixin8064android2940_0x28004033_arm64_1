package ha4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final k f260316d;

    /* renamed from: e, reason: collision with root package name */
    public static final k f260317e;

    /* renamed from: f, reason: collision with root package name */
    public static final k f260318f;

    /* renamed from: g, reason: collision with root package name */
    public static final k f260319g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ k[] f260320h;

    static {
        k kVar = new k("Initial", 0);
        f260316d = kVar;
        k kVar2 = new k("Completed", 1);
        f260317e = kVar2;
        k kVar3 = new k("Started", 2);
        f260318f = kVar3;
        k kVar4 = new k("Error", 3);
        f260319g = kVar4;
        k[] kVarArr = {kVar, kVar2, kVar3, kVar4};
        f260320h = kVarArr;
        wh5.b.a(kVarArr);
    }

    public k(String str, int i16) {
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f260320h.clone();
    }
}
