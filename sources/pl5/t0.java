package pl5;

import java.io.IOException;

/* loaded from: classes14.dex */
public final class t0 extends ql5.b {

    /* renamed from: e, reason: collision with root package name */
    public final o f328620e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u0 f328621f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(u0 u0Var, o oVar) {
        super("OkHttp %s", u0Var.f328630h.f328656a.n());
        this.f328621f = u0Var;
        this.f328620e = oVar;
    }

    @Override // ql5.b
    public void a() {
        q0 q0Var;
        o oVar = this.f328620e;
        u0 u0Var = this.f328621f;
        u0Var.f328628f.i();
        boolean z16 = false;
        try {
            try {
                try {
                    oVar.d(u0Var, u0Var.c());
                    q0Var = u0Var.f328626d;
                } catch (IOException e16) {
                    e = e16;
                    z16 = true;
                    IOException iOExceptionD = u0Var.d(e);
                    if (z16) {
                        xl5.k.f424770a.l(4, "Callback failure for " + u0Var.e(), iOExceptionD);
                    } else {
                        u0Var.f328629g.getClass();
                        oVar.a(u0Var, iOExceptionD);
                    }
                    q0Var = u0Var.f328626d;
                    q0Var.f328562d.a(this);
                } catch (Throwable th6) {
                    th = th6;
                    z16 = true;
                    u0Var.a();
                    if (!z16) {
                        oVar.a(u0Var, new IOException("canceled due to " + th));
                    }
                    throw th;
                }
            } catch (IOException e17) {
                e = e17;
            } catch (Throwable th7) {
                th = th7;
            }
            q0Var.f328562d.a(this);
        } catch (Throwable th8) {
            u0Var.f328626d.f328562d.a(this);
            throw th8;
        }
    }
}
