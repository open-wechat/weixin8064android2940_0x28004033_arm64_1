package fl0;

import android.os.Handler;
import com.tencent.matrix.hook.junwind.PthreadHackJni;

/* loaded from: classes8.dex */
public final class r6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ z6 f231172d;

    /* renamed from: e */
    public final /* synthetic */ Handler f231173e;

    public r6(z6 z6Var, Handler handler) {
        this.f231172d = z6Var;
        this.f231173e = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f231172d.getClass();
        z6.f231257f = this.f231173e;
        z6.f231262n = gh.c.d();
        if (PthreadHackJni.d()) {
            z6.f231258g = gh.e.b().f247105a == 0;
            if (gh.c.a(z6.f231262n)) {
                z6.f231259h = gh.e.a().f247105a == 0;
            }
        }
    }
}
