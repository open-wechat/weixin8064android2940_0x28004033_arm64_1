package pr2;

/* loaded from: classes12.dex */
public final class d extends Enum {

    /* renamed from: d */
    public static final c f330199d;

    /* renamed from: e */
    public static final d f330200e;

    /* renamed from: f */
    public static final d f330201f;

    /* renamed from: g */
    public static final d f330202g;

    /* renamed from: h */
    public static final d f330203h;

    /* renamed from: i */
    public static final d f330204i;

    /* renamed from: m */
    public static final d f330205m;

    /* renamed from: n */
    public static final /* synthetic */ d[] f330206n;

    static {
        d dVar = new d("Unknown", 0);
        f330200e = dVar;
        d dVar2 = new d("Inviting", 1);
        f330201f = dVar2;
        d dVar3 = new d("Waiting", 2);
        f330202g = dVar3;
        d dVar4 = new d("ConnectedFailed", 3);
        d dVar5 = new d("Connecting", 4);
        f330203h = dVar5;
        d dVar6 = new d("Connected", 5);
        f330204i = dVar6;
        d dVar7 = new d("Finished", 6);
        f330205m = dVar7;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7};
        f330206n = dVarArr;
        wh5.b.a(dVarArr);
        f330199d = new c(null);
    }

    public d(String str, int i16) {
        super(str, i16);
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f330206n.clone();
    }
}
