package ge4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final k f237849d;

    /* renamed from: e, reason: collision with root package name */
    public static final k f237850e;

    /* renamed from: f, reason: collision with root package name */
    public static final k f237851f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ k[] f237852g;

    static {
        k kVar = new k("Direct", 0);
        f237849d = kVar;
        k kVar2 = new k("ShowPanel", 1);
        f237850e = kVar2;
        k kVar3 = new k("DirectIfEnoughCoin", 2);
        f237851f = kVar3;
        k[] kVarArr = {kVar, kVar2, kVar3};
        f237852g = kVarArr;
        wh5.b.a(kVarArr);
    }

    public k(String str, int i16) {
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f237852g.clone();
    }
}
