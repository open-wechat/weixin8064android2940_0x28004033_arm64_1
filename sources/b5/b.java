package b5;

/* loaded from: classes11.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f12497a;

    /* renamed from: b, reason: collision with root package name */
    public int f12498b;

    /* renamed from: c, reason: collision with root package name */
    public int f12499c;

    /* renamed from: d, reason: collision with root package name */
    public int f12500d;

    /* renamed from: e, reason: collision with root package name */
    public int f12501e;

    /* renamed from: f, reason: collision with root package name */
    public int f12502f;

    /* renamed from: g, reason: collision with root package name */
    public int f12503g;

    /* renamed from: h, reason: collision with root package name */
    public int f12504h;

    /* renamed from: i, reason: collision with root package name */
    public int f12505i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ c f12506j;

    public b(c cVar, int i16, int i17) {
        this.f12506j = cVar;
        this.f12497a = i16;
        this.f12498b = i17;
        a();
    }

    public final void a() {
        c cVar = this.f12506j;
        int[] iArr = cVar.f12508a;
        int[] iArr2 = cVar.f12509b;
        int i16 = Integer.MAX_VALUE;
        int i17 = Integer.MIN_VALUE;
        int i18 = Integer.MIN_VALUE;
        int i19 = 0;
        int i26 = Integer.MAX_VALUE;
        int i27 = Integer.MAX_VALUE;
        int i28 = Integer.MIN_VALUE;
        for (int i29 = this.f12497a; i29 <= this.f12498b; i29++) {
            int i36 = iArr[i29];
            i19 += iArr2[i36];
            int i37 = (i36 >> 10) & 31;
            int i38 = (i36 >> 5) & 31;
            int i39 = i36 & 31;
            if (i37 > i28) {
                i28 = i37;
            }
            if (i37 < i16) {
                i16 = i37;
            }
            if (i38 > i17) {
                i17 = i38;
            }
            if (i38 < i26) {
                i26 = i38;
            }
            if (i39 > i18) {
                i18 = i39;
            }
            if (i39 < i27) {
                i27 = i39;
            }
        }
        this.f12500d = i16;
        this.f12501e = i28;
        this.f12502f = i26;
        this.f12503g = i17;
        this.f12504h = i27;
        this.f12505i = i18;
        this.f12499c = i19;
    }
}
