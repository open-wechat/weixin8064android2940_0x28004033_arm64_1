package fd4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static final g f227964d;

    /* renamed from: e, reason: collision with root package name */
    public static final g f227965e;

    /* renamed from: f, reason: collision with root package name */
    public static final g f227966f;

    /* renamed from: g, reason: collision with root package name */
    public static final g f227967g;

    /* renamed from: h, reason: collision with root package name */
    public static final g f227968h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ g[] f227969i;

    static {
        g gVar = new g("VoIPShortCutBluetoothState_Invalid", 0);
        f227964d = gVar;
        g gVar2 = new g("VoIPShortCutBluetoothState_CallingCome", 1);
        f227965e = gVar2;
        g gVar3 = new g("VoIPShortCutBluetoothState_Dialing", 2);
        f227966f = gVar3;
        g gVar4 = new g("VoIPShortCutBluetoothState_CalledAccept", 3);
        f227967g = gVar4;
        g gVar5 = new g("VoIPShortCutBluetoothState_CalledCancel", 4);
        f227968h = gVar5;
        g[] gVarArr = {gVar, gVar2, gVar3, gVar4, gVar5};
        f227969i = gVarArr;
        wh5.b.a(gVarArr);
    }

    public g(String str, int i16) {
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f227969i.clone();
    }
}
