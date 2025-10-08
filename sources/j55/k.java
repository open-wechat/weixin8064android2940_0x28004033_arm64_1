package j55;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final k f277377d;

    /* renamed from: e, reason: collision with root package name */
    public static final k f277378e;

    /* renamed from: f, reason: collision with root package name */
    public static final k f277379f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ k[] f277380g;

    static {
        k kVar = new k("CENTER_CROP", 0);
        f277377d = kVar;
        k kVar2 = new k("CENTER_INSIDE", 1);
        f277378e = kVar2;
        k kVar3 = new k("ALIGN_START", 2);
        f277379f = kVar3;
        k[] kVarArr = {kVar, kVar2, kVar3};
        f277380g = kVarArr;
        wh5.b.a(kVarArr);
    }

    public k(String str, int i16) {
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f277380g.clone();
    }
}
