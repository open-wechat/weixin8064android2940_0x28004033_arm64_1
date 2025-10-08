package ah1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f3517d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f3518e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f3519f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f3520g;

    public w0(a1 a1Var, long j16, String str, int i16) {
        this.f3517d = a1Var;
        this.f3518e = j16;
        this.f3519f = str;
        this.f3520g = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f3517d.f3309a;
        StringBuilder sb6 = new StringBuilder("notifyProgressChanged pkgId=");
        long j16 = this.f3518e;
        sb6.append(j16);
        sb6.append(", transferStatus=");
        String str2 = this.f3519f;
        sb6.append(str2);
        sb6.append(", progress=");
        int i16 = this.f3520g;
        sb6.append(i16);
        m2.j(str, sb6.toString(), null);
        ((ut.o1) bv4.n0.c(ut.o1.class)).fa(j16, str2, i16);
    }
}
