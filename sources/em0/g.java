package em0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static final g f222062d;

    /* renamed from: e, reason: collision with root package name */
    public static final g f222063e;

    /* renamed from: f, reason: collision with root package name */
    public static final g f222064f;

    /* renamed from: g, reason: collision with root package name */
    public static final g f222065g;

    /* renamed from: h, reason: collision with root package name */
    public static final g f222066h;

    /* renamed from: i, reason: collision with root package name */
    public static final g f222067i;

    /* renamed from: m, reason: collision with root package name */
    public static final g f222068m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ g[] f222069n;

    static {
        g gVar = new g("Uninitialized", 0);
        f222062d = gVar;
        g gVar2 = new g("CameraGrab", 1);
        f222063e = gVar2;
        g gVar3 = new g("SwitchCamera", 2);
        f222064f = gVar3;
        g gVar4 = new g("FOCUS_ON", 3);
        f222065g = gVar4;
        g gVar5 = new g("CAMERA_OPEN", 4);
        f222066h = gVar5;
        g gVar6 = new g("ZOOM", 5);
        f222067i = gVar6;
        g gVar7 = new g("First_FRAME", 6);
        f222068m = gVar7;
        g[] gVarArr = {gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7};
        f222069n = gVarArr;
        wh5.b.a(gVarArr);
    }

    public g(String str, int i16) {
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f222069n.clone();
    }
}
