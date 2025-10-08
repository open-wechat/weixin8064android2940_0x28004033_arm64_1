package xb5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class o {

    /* renamed from: d, reason: collision with root package name */
    public static final o f422295d;

    /* renamed from: e, reason: collision with root package name */
    public static final o f422296e;

    /* renamed from: f, reason: collision with root package name */
    public static final o f422297f;

    /* renamed from: g, reason: collision with root package name */
    public static final o f422298g;

    /* renamed from: h, reason: collision with root package name */
    public static final o f422299h;

    /* renamed from: i, reason: collision with root package name */
    public static final o f422300i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ o[] f422301m;

    static {
        o oVar = new o("Invalid", 0);
        f422295d = oVar;
        o oVar2 = new o("Anchor", 1);
        f422296e = oVar2;
        o oVar3 = new o("Secondary", 2);
        f422297f = oVar3;
        o oVar4 = new o("Visitor", 3);
        f422298g = oVar4;
        o oVar5 = new o("Replay", 4);
        f422299h = oVar5;
        o oVar6 = new o("ShopReplay", 5);
        f422300i = oVar6;
        o[] oVarArr = {oVar, oVar2, oVar3, oVar4, oVar5, oVar6};
        f422301m = oVarArr;
        wh5.b.a(oVarArr);
    }

    public o(String str, int i16) {
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f422301m.clone();
    }
}
