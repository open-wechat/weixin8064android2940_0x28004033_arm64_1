package nl;

/* loaded from: classes11.dex */
public final class m extends Enum {

    /* renamed from: f */
    public static final m f312592f;

    /* renamed from: g */
    public static final m f312593g;

    /* renamed from: h */
    public static final m f312594h;

    /* renamed from: i */
    public static final m f312595i;

    /* renamed from: m */
    public static final m f312596m;

    /* renamed from: n */
    public static final m f312597n;

    /* renamed from: o */
    public static final m f312598o;

    /* renamed from: p */
    public static final /* synthetic */ m[] f312599p;

    /* renamed from: d */
    public final String f312600d;

    /* renamed from: e */
    public final int f312601e;

    static {
        m mVar = new m("PowerStat", 0, "powerStat", 50);
        f312592f = mVar;
        m mVar2 = new m("PowerCompare", 1, "powerCompare", 50);
        f312593g = mVar2;
        m mVar3 = new m("PowerTest", 2, "powerTest", 10);
        f312594h = mVar3;
        m mVar4 = new m("PowerAcc", 3, "powerAcc", 10);
        f312595i = mVar4;
        m mVar5 = new m("ExcessiveCpuUsage", 4, "excessiveCpuUsage", 10);
        m mVar6 = new m("ProcLifeAcc", 5, "procLifeAcc", 10);
        f312596m = mVar6;
        m mVar7 = new m("ProcLifeSampling", 6, "procLifeSampling", 50);
        f312597n = mVar7;
        m mVar8 = new m("ProcLifeSamplingLess", 7, "procLifeSamplingLess", 200);
        f312598o = mVar8;
        m[] mVarArr = {mVar, mVar2, mVar3, mVar4, mVar5, mVar6, mVar7, mVar8};
        f312599p = mVarArr;
        wh5.b.a(mVarArr);
    }

    public m(String str, int i16, String str2, int i17) {
        super(str, i16);
        this.f312600d = str2;
        this.f312601e = i17;
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f312599p.clone();
    }

    public final boolean h() {
        return o.d(this.f312600d, this.f312601e);
    }
}
