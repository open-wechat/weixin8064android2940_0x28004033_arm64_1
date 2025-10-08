package ap;

/* loaded from: classes2.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f8427d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f8428e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f8429f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f8430g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f8431h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.y f8432i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f8433m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.q f8434n;

    public z(String str, int i16, String str2, int i17, di5.l lVar, androidx.lifecycle.y yVar, kotlin.jvm.internal.f0 f0Var, di5.q qVar) {
        this.f8427d = str;
        this.f8428e = i16;
        this.f8429f = str2;
        this.f8430g = i17;
        this.f8431h = lVar;
        this.f8432i = yVar;
        this.f8433m = f0Var;
        this.f8434n = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f8429f;
        int i16 = this.f8430g;
        di5.l lVar = this.f8431h;
        androidx.lifecycle.y yVar = this.f8432i;
        kotlin.jvm.internal.f0 f0Var = this.f8433m;
        di5.q qVar = this.f8434n;
        String currentFileMD5 = this.f8427d;
        kotlin.jvm.internal.o.f(currentFileMD5, "$currentFileMD5");
        m0.i(str, i16, lVar, yVar, f0Var, qVar, currentFileMD5, this.f8428e, 0);
    }
}
