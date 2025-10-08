package od4;

/* loaded from: classes13.dex */
public class j0 implements Runnable {

    /* renamed from: d */
    public final String f318798d;

    /* renamed from: e */
    public final long f318799e;

    /* renamed from: f */
    public final boolean f318800f;

    /* renamed from: g */
    public final int f318801g;

    /* renamed from: h */
    public final /* synthetic */ k0 f318802h;

    public j0(k0 k0Var, String str, long j16, boolean z16, int i16) {
        this.f318802h = k0Var;
        this.f318798d = str;
        this.f318799e = j16;
        this.f318800f = z16;
        this.f318801g = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f318802h.e(this.f318798d, this.f318799e, this.f318800f, this.f318801g);
    }
}
