package androidx.appcompat.widget;

import android.view.View;

/* loaded from: classes12.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final n f5481d;

    /* renamed from: e */
    public final /* synthetic */ q f5482e;

    public k(q qVar, n nVar) {
        this.f5482e = qVar;
        this.f5481d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        l0.p pVar;
        q qVar = this.f5482e;
        l0.r rVar = qVar.f294858f;
        if (rVar != null && (pVar = rVar.f294949h) != null) {
            pVar.c(rVar);
        }
        View view = (View) qVar.f294863n;
        if (view != null && view.getWindowToken() != null) {
            n nVar = this.f5481d;
            boolean z16 = true;
            if (!nVar.b()) {
                if (nVar.f294873f == null) {
                    z16 = false;
                } else {
                    nVar.d(0, 0, false, false);
                }
            }
            if (z16) {
                qVar.A = nVar;
            }
        }
        qVar.C = null;
    }
}
