package pb3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final k f326432d;

    /* renamed from: e, reason: collision with root package name */
    public static final k f326433e;

    /* renamed from: f, reason: collision with root package name */
    public static final k f326434f;

    /* renamed from: g, reason: collision with root package name */
    public static final k f326435g;

    /* renamed from: h, reason: collision with root package name */
    public static final k f326436h;

    /* renamed from: i, reason: collision with root package name */
    public static final k f326437i;

    /* renamed from: m, reason: collision with root package name */
    public static final k f326438m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ k[] f326439n;

    static {
        k kVar = new k("Insert", 0);
        f326432d = kVar;
        k kVar2 = new k("Update", 1);
        f326433e = kVar2;
        k kVar3 = new k("Delete", 2);
        f326434f = kVar3;
        k kVar4 = new k("Reset", 3);
        f326435g = kVar4;
        k kVar5 = new k("RefreshAll", 4);
        f326436h = kVar5;
        k kVar6 = new k("LoadMore", 5);
        f326437i = kVar6;
        k kVar7 = new k("FirstCreate", 6);
        f326438m = kVar7;
        k[] kVarArr = {kVar, kVar2, kVar3, kVar4, kVar5, kVar6, kVar7};
        f326439n = kVarArr;
        wh5.b.a(kVarArr);
    }

    public k(String str, int i16) {
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f326439n.clone();
    }
}
