package vt0;

import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.appbrand.service.r5;
import h21.b5;

/* loaded from: classes7.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b5 f385970d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rn0.q f385971e;

    public e(b5 b5Var, rn0.q qVar) {
        this.f385970d = b5Var;
        this.f385971e = qVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.tencent.mm.app.x.INSTANCE.f51246n) {
            b5 b5Var = this.f385970d;
            if (b5Var != null) {
                try {
                    if (b5Var.D0().b()) {
                        ((h4) bv4.n0.c(h4.class)).p7(r5.I);
                    } else if (this.f385970d.D0().c()) {
                        ((h4) bv4.n0.c(h4.class)).ze(r5.I);
                    } else {
                        ((h4) bv4.n0.c(h4.class)).ng(r5.I);
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (rn0.o.b(this.f385971e.f347454m2)) {
                ((h4) bv4.n0.c(h4.class)).ze(r5.I);
                return;
            }
            h4 h4Var = (h4) bv4.n0.c(h4.class);
            r5 r5Var = r5.I;
            h4Var.ng(r5Var);
            ((h4) bv4.n0.c(h4.class)).p7(r5Var);
        }
    }
}
