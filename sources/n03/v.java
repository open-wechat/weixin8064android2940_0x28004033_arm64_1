package n03;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class v {

    /* renamed from: e, reason: collision with root package name */
    public static final u f307965e;

    /* renamed from: f, reason: collision with root package name */
    public static final v f307966f;

    /* renamed from: g, reason: collision with root package name */
    public static final v f307967g;

    /* renamed from: h, reason: collision with root package name */
    public static final v f307968h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ v[] f307969i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ wh5.a f307970m;

    /* renamed from: d, reason: collision with root package name */
    public final String f307971d;

    static {
        v vVar = new v("WALLET_CN", 0, "cn");
        f307966f = vVar;
        v vVar2 = new v("WALLET_HK", 1, "hk");
        f307967g = vVar2;
        v vVar3 = new v("WALLET_OTHER", 2, "other");
        f307968h = vVar3;
        v[] vVarArr = {vVar, vVar2, vVar3};
        f307969i = vVarArr;
        f307970m = wh5.b.a(vVarArr);
        f307965e = new u(null);
    }

    public v(String str, int i16, String str2) {
        this.f307971d = str2;
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) f307969i.clone();
    }
}
