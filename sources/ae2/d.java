package ae2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f2591d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f2592e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f2593f;

    /* renamed from: g, reason: collision with root package name */
    public static final d f2594g;

    /* renamed from: h, reason: collision with root package name */
    public static final d f2595h;

    /* renamed from: i, reason: collision with root package name */
    public static final d f2596i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ d[] f2597m;

    static {
        d dVar = new d("Success", 0);
        f2591d = dVar;
        d dVar2 = new d("Note_Empty", 1);
        f2592e = dVar2;
        d dVar3 = new d("Note_Parse_Error", 2);
        f2593f = dVar3;
        d dVar4 = new d("Qrc_Empty", 3);
        f2594g = dVar4;
        d dVar5 = new d("Qrc_Parse_Error", 4);
        f2595h = dVar5;
        d dVar6 = new d("Unkown", 5);
        f2596i = dVar6;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5, dVar6};
        f2597m = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f2597m.clone();
    }
}
