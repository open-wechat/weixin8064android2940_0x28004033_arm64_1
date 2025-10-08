package s74;

import com.tencent.mm.sdk.platformtools.w1;

/* loaded from: classes9.dex */
public final class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f353696d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f353697e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f353698f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ wu0.g f353699g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w1 f353700h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ xu0.k f353701i;

    public z0(long j16, String str, String str2, wu0.g gVar, w1 w1Var, xu0.k kVar) {
        this.f353696d = j16;
        this.f353697e = str;
        this.f353698f = str2;
        this.f353699g = gVar;
        this.f353700h = w1Var;
        this.f353701i = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d1 d1Var = d1.f353575a;
        long j16 = this.f353696d;
        String str = this.f353697e;
        String str2 = this.f353698f;
        wu0.g gVar = this.f353699g;
        d1.b(d1Var, j16, str, str2, gVar, new y0(j16, str, str2, gVar, this.f353700h, this.f353701i));
    }
}
