package xb5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class n {

    /* renamed from: d, reason: collision with root package name */
    public static final n f422288d;

    /* renamed from: e, reason: collision with root package name */
    public static final n f422289e;

    /* renamed from: f, reason: collision with root package name */
    public static final n f422290f;

    /* renamed from: g, reason: collision with root package name */
    public static final n f422291g;

    /* renamed from: h, reason: collision with root package name */
    public static final n f422292h;

    /* renamed from: i, reason: collision with root package name */
    public static final n f422293i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ n[] f422294m;

    static {
        n nVar = new n("Charge", 0);
        f422288d = nVar;
        n nVar2 = new n("Replay", 1);
        f422289e = nVar2;
        n nVar3 = new n("ReplayAuditing", 2);
        f422290f = nVar3;
        n nVar4 = new n("Living", 3);
        f422291g = nVar4;
        n nVar5 = new n("LiveEnd", 4);
        f422292h = nVar5;
        n nVar6 = new n("NewLive", 5);
        f422293i = nVar6;
        n[] nVarArr = {nVar, nVar2, nVar3, nVar4, nVar5, nVar6};
        f422294m = nVarArr;
        wh5.b.a(nVarArr);
    }

    public n(String str, int i16) {
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f422294m.clone();
    }
}
