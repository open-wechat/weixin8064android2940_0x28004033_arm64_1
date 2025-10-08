package bo2;

/* loaded from: classes2.dex */
public final class r extends Enum {

    /* renamed from: d */
    public static final r f17216d;

    /* renamed from: e */
    public static final r f17217e;

    /* renamed from: f */
    public static final r f17218f;

    /* renamed from: g */
    public static final r f17219g;

    /* renamed from: h */
    public static final /* synthetic */ r[] f17220h;

    static {
        r rVar = new r("Unknown", 0);
        f17216d = rVar;
        r rVar2 = new r("ClickBG", 1);
        f17217e = rVar2;
        r rVar3 = new r("Drag", 2);
        f17218f = rVar3;
        r rVar4 = new r("BackPressed", 3);
        f17219g = rVar4;
        r[] rVarArr = {rVar, rVar2, rVar3, rVar4};
        f17220h = rVarArr;
        wh5.b.a(rVarArr);
    }

    public r(String str, int i16) {
        super(str, i16);
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f17220h.clone();
    }
}
