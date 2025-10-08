package b41;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f11847d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f11848e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f11849f;

    /* renamed from: g, reason: collision with root package name */
    public static final d f11850g;

    /* renamed from: h, reason: collision with root package name */
    public static final d f11851h;

    /* renamed from: i, reason: collision with root package name */
    public static final d f11852i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ d[] f11853m;

    static {
        d dVar = new d("Phone", 0);
        f11847d = dVar;
        d dVar2 = new d("VOIP", 1);
        f11848e = dVar2;
        d dVar3 = new d("LivePusher", 2);
        f11849f = dVar3;
        d dVar4 = new d("AppBrandVOIP", 3);
        f11850g = dVar4;
        d dVar5 = new d("AppBrandLivePusher", 4);
        f11851h = dVar5;
        d dVar6 = new d("AppBrandLivePlayer", 5);
        f11852i = dVar6;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5, dVar6};
        f11853m = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f11853m.clone();
    }
}
