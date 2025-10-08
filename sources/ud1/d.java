package ud1;

import android.view.View;
import td1.h;
import td1.k0;
import td1.n0;

/* loaded from: classes9.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Runnable f372165d;

    /* renamed from: e */
    public final /* synthetic */ f f372166e;

    public d(f fVar, Runnable runnable) {
        this.f372166e = fVar;
        this.f372165d = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        k0 k0Var;
        f fVar = this.f372166e;
        a aVar = fVar.f372174d;
        if (aVar != null) {
            View view = fVar.f372172b;
            int i16 = fVar.f372177g;
            int i17 = fVar.f372178h;
            Object obj = fVar.f372175e;
            h hVar = (h) aVar;
            hVar.getClass();
            if ((obj instanceof n0) && ((n0) obj).f363665b == 2 && (k0Var = hVar.f363647a.H) != null) {
                k0Var.c(i16, i17, obj);
            }
        }
        Runnable runnable = this.f372165d;
        if (runnable != null) {
            runnable.run();
        }
    }
}
