package bf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class n {

    /* renamed from: d, reason: collision with root package name */
    public static final n f14929d;

    /* renamed from: e, reason: collision with root package name */
    public static final n f14930e;

    /* renamed from: f, reason: collision with root package name */
    public static final n f14931f;

    /* renamed from: g, reason: collision with root package name */
    public static final n f14932g;

    /* renamed from: h, reason: collision with root package name */
    public static final n f14933h;

    /* renamed from: i, reason: collision with root package name */
    public static final n f14934i;

    /* renamed from: m, reason: collision with root package name */
    public static final n f14935m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ n[] f14936n;

    static {
        n nVar = new n("ACTION_EMPTY", 0);
        n nVar2 = new n("ACTION_ADD_DEVICE", 1);
        n nVar3 = new n("ACTION_REMOVE_DEVICE", 2);
        n nVar4 = new n("ACTION_UPDATE_DEVICE", 3);
        n nVar5 = new n("ACTION_SET_VOLUME", 4);
        n nVar6 = new n("ACTION_PLAYING", 5);
        f14929d = nVar6;
        n nVar7 = new n("ACTION_PAUSED", 6);
        f14930e = nVar7;
        n nVar8 = new n("ACTION_STOPPED", 7);
        f14931f = nVar8;
        n nVar9 = new n("ACTION_VOLUME", 8);
        f14932g = nVar9;
        n nVar10 = new n("ACTION_MUTE", 9);
        f14933h = nVar10;
        n nVar11 = new n("ACTION_PROGRESS", 10);
        f14934i = nVar11;
        n nVar12 = new n("ACTION_ERROR", 11);
        f14935m = nVar12;
        n[] nVarArr = {nVar, nVar2, nVar3, nVar4, nVar5, nVar6, nVar7, nVar8, nVar9, nVar10, nVar11, nVar12};
        f14936n = nVarArr;
        wh5.b.a(nVarArr);
    }

    public n(String str, int i16) {
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f14936n.clone();
    }
}
