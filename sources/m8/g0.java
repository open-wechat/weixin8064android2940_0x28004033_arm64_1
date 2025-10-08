package m8;

/* loaded from: classes15.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f303144a;

    /* renamed from: b, reason: collision with root package name */
    public final int f303145b;

    /* renamed from: c, reason: collision with root package name */
    public final int f303146c;

    /* renamed from: d, reason: collision with root package name */
    public int f303147d;

    /* renamed from: e, reason: collision with root package name */
    public String f303148e;

    public g0(int i16, int i17) {
        this(Integer.MIN_VALUE, i16, i17);
    }

    public void a() {
        int i16 = this.f303147d;
        this.f303147d = i16 == Integer.MIN_VALUE ? this.f303145b : i16 + this.f303146c;
        this.f303148e = this.f303144a + this.f303147d;
    }

    public final void b() {
        if (this.f303147d == Integer.MIN_VALUE) {
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
    }

    public g0(int i16, int i17, int i18) {
        String str;
        if (i16 != Integer.MIN_VALUE) {
            str = i16 + "/";
        } else {
            str = "";
        }
        this.f303144a = str;
        this.f303145b = i17;
        this.f303146c = i18;
        this.f303147d = Integer.MIN_VALUE;
    }
}
