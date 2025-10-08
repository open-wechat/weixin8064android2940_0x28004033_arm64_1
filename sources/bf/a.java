package bf;

/* loaded from: classes8.dex */
public final class a extends Enum {

    /* renamed from: e */
    public static final a f14841e;

    /* renamed from: f */
    public static final a f14842f;

    /* renamed from: g */
    public static final a f14843g;

    /* renamed from: h */
    public static final a f14844h;

    /* renamed from: i */
    public static final a f14845i;

    /* renamed from: m */
    public static final a f14846m;

    /* renamed from: n */
    public static final a f14847n;

    /* renamed from: o */
    public static final /* synthetic */ a[] f14848o;

    /* renamed from: d */
    public final int f14849d;

    static {
        a aVar = new a("ShowCastButton", 0, 1);
        a aVar2 = new a("ClickCastButton", 1, 2);
        f14841e = aVar2;
        a aVar3 = new a("ClickDeviceButton", 2, 3);
        f14842f = aVar3;
        a aVar4 = new a("ClickSwitchButton", 3, 4);
        f14843g = aVar4;
        a aVar5 = new a("ClickReconnectButton", 4, 5);
        f14844h = aVar5;
        a aVar6 = new a("ClickExitButton", 5, 6);
        f14845i = aVar6;
        a aVar7 = new a("ClickHelpButton", 6, 7);
        f14846m = aVar7;
        a aVar8 = new a("ChangeCastSource", 7, 8);
        f14847n = aVar8;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8};
        f14848o = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, int i17) {
        super(str, i16);
        this.f14849d = i17;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f14848o.clone();
    }
}
