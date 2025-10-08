package m44;

import wq4.uq3;

/* loaded from: classes6.dex */
public class g2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f302505a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f302506b;

    public g2(t1 t1Var, Runnable runnable, Runnable runnable2) {
        this.f302505a = runnable;
        this.f302506b = runnable2;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeService", "checkContactIsAdultAge cgiBack: " + ((uq3) fVar.f66523d).toJSON(), null);
        if ((fVar.f66520a == 0 && fVar.f66521b == 0) && ((uq3) fVar.f66523d).f411881d == 0) {
            Runnable runnable = this.f302505a;
            if (runnable != null) {
                runnable.run();
            }
        } else {
            Runnable runnable2 = this.f302506b;
            if (runnable2 != null) {
                runnable2.run();
            }
        }
        return fVar;
    }
}
