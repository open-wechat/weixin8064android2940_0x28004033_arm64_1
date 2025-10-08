package tm4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class n {

    /* renamed from: d, reason: collision with root package name */
    public static final n f365912d;

    /* renamed from: e, reason: collision with root package name */
    public static final n f365913e;

    /* renamed from: f, reason: collision with root package name */
    public static final n f365914f;

    /* renamed from: g, reason: collision with root package name */
    public static final n f365915g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ n[] f365916h;

    static {
        n nVar = new n("Event_OnCreate", 0);
        f365912d = nVar;
        n nVar2 = new n("Event_OnStart", 1);
        f365913e = nVar2;
        n nVar3 = new n("Event_OnResume", 2);
        f365914f = nVar3;
        n nVar4 = new n("Event_OnPause", 3);
        n nVar5 = new n("Event_OnStop", 4);
        n nVar6 = new n("Event_OnDestroy", 5);
        n nVar7 = new n("Event_Custom", 6);
        f365915g = nVar7;
        n[] nVarArr = {nVar, nVar2, nVar3, nVar4, nVar5, nVar6, nVar7};
        f365916h = nVarArr;
        wh5.b.a(nVarArr);
    }

    public n(String str, int i16) {
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f365916h.clone();
    }
}
