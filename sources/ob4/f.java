package ob4;

import com.tencent.mm.plugin.vlog.model.p1;

/* loaded from: classes13.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f317699d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p1 f317700e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f317701f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ byte[] f317702g;

    public f(long j16, p1 p1Var, g gVar, byte[] bArr) {
        this.f317699d = j16;
        this.f317700e = p1Var;
        this.f317701f = gVar;
        this.f317702g = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p1 p1Var = this.f317700e;
        long j16 = (this.f317699d - p1Var.f165639d) + (p1Var.f165636a * 1000);
        g gVar = this.f317701f;
        di5.p pVar = gVar.f270858e;
        if (pVar != null) {
        }
        gVar.F = j16;
    }
}
