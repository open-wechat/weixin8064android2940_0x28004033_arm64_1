package wp1;

/* loaded from: classes13.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public int f394178a;

    /* renamed from: b, reason: collision with root package name */
    public int f394179b;

    /* renamed from: c, reason: collision with root package name */
    public int f394180c;

    /* renamed from: d, reason: collision with root package name */
    public int f394181d;

    public e() {
        this.f394178a = -1;
        this.f394179b = -1;
        this.f394180c = -1;
        this.f394181d = -1;
    }

    public int a() {
        int i16;
        int i17;
        int i18;
        int i19 = this.f394178a;
        if (i19 >= 0 && (i16 = this.f394179b) >= 0 && (i17 = this.f394180c) >= 0 && (i18 = this.f394181d) >= 0 && i19 <= i17 && (i19 != i17 || i16 <= i18)) {
            qp1.a aVarL = vp1.d.q().l(this.f394178a);
            qp1.a aVarL2 = vp1.d.q().l(this.f394180c);
            if (aVarL != null && aVarL2 != null) {
                int i26 = this.f394178a;
                int i27 = this.f394180c;
                if (i26 == i27 && this.f394179b == this.f394181d) {
                    return 1;
                }
                return (i26 == i27 && aVarL.b() == 1) ? 2 : 3;
            }
        }
        return 0;
    }

    public e(int i16, int i17, int i18, int i19) {
        this.f394178a = i16;
        this.f394179b = i17;
        this.f394180c = i18;
        this.f394181d = i19;
    }
}
