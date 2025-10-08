package k21;

import com.tencent.mm.plugin.appbrand.k6;

/* loaded from: classes8.dex */
public final class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k6 f285794d;

    public q(k6 k6Var) {
        this.f285794d = k6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final g gVar = this.f285794d.f79178z2;
        if (gVar != null) {
            if (gVar.f285773c.ordinal() >= 2) {
                gVar.a();
                return;
            }
            Runnable runnable = new Runnable() { // from class: k21.g$$b
                @Override // java.lang.Runnable
                public final void run() {
                    gVar.a();
                }
            };
            if (gVar.f285773c.ordinal() >= 3) {
                runnable.run();
            } else {
                gVar.f285774d.add(runnable);
            }
        }
    }
}
