package ah1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f3525d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f3526e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.r0 f3527f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.n0 f3528g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f3529h;

    public x0(a1 a1Var, long j16, com.tencent.wechat.aff.affroam.r0 r0Var, com.tencent.wechat.aff.affroam.n0 n0Var, String str) {
        this.f3525d = a1Var;
        this.f3526e = j16;
        this.f3527f = r0Var;
        this.f3528g = n0Var;
        this.f3529h = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        tt.h0 next;
        String str = this.f3525d.f3309a;
        StringBuilder sb6 = new StringBuilder("notifyStatusChanged pkgId=");
        sb6.append(this.f3526e);
        sb6.append(", taskType=");
        com.tencent.wechat.aff.affroam.r0 r0Var = this.f3527f;
        sb6.append(r0Var);
        sb6.append(", status=");
        com.tencent.wechat.aff.affroam.n0 n0Var = this.f3528g;
        sb6.append(n0Var);
        sb6.append(", summary=");
        sb6.append(this.f3529h);
        tt.f0 f0Var = null;
        m2.j(str, sb6.toString(), null);
        ut.o1 o1Var = (ut.o1) bv4.n0.c(ut.o1.class);
        long j16 = this.f3526e;
        tt.g0 g0Var = tt.h0.f366900e;
        int i16 = r0Var.f202573d;
        g0Var.getClass();
        Iterator it = ((ph5.h) tt.h0.f366905m).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = 0;
                break;
            } else {
                next = it.next();
                if (((tt.h0) next).f366906d == i16) {
                    break;
                }
            }
        }
        tt.h0 h0Var = next;
        kotlin.jvm.internal.o.d(h0Var);
        tt.e0 e0Var = tt.f0.f366888e;
        int i17 = n0Var.f202515d;
        e0Var.getClass();
        Iterator it5 = ((ph5.h) tt.f0.f366896p).iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            ?? next2 = it5.next();
            if (((tt.f0) next2).f366897d == i17) {
                f0Var = next2;
                break;
            }
        }
        tt.f0 f0Var2 = f0Var;
        kotlin.jvm.internal.o.d(f0Var2);
        o1Var.ga(j16, h0Var, f0Var2, this.f3529h);
    }
}
