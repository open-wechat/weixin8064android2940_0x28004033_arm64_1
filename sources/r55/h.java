package r55;

import android.view.ViewTreeObserver;
import com.tencent.mm.ui.kk;

/* loaded from: classes7.dex */
public class h implements ViewTreeObserver.OnScrollChangedListener {

    /* renamed from: a */
    public final /* synthetic */ t f342622a;

    public h(t tVar) {
        this.f342622a = tVar;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public void onScrollChanged() {
        t tVar = this.f342622a;
        if (tVar.f342665g != null) {
            tVar.f342664f.removeCallbacks(tVar.P);
            tVar.f342664f.getLocationInWindow(tVar.Q);
            if (tVar.f342658J) {
                if (tVar.K || tVar.L) {
                    if (tVar.L) {
                        tVar.L = false;
                        tVar.f342658J = false;
                        if (tVar.M[1] != tVar.Q[1]) {
                            tVar.K = true;
                            kk.a("SelectableTextHelper", "judge result(delay), inScrolling.", new Object[0]);
                        } else {
                            tVar.K = false;
                            kk.a("SelectableTextHelper", "judge result, click outside.", new Object[0]);
                        }
                    }
                } else if (tVar.M[1] != tVar.Q[1]) {
                    tVar.K = true;
                    tVar.f342658J = false;
                    kk.a("SelectableTextHelper", "judge result, inScrolling.", new Object[0]);
                } else {
                    tVar.L = true;
                    kk.a("SelectableTextHelper", "need delay judge.", new Object[0]);
                }
            }
            tVar.M[1] = tVar.Q[1];
        }
        if (tVar.G) {
            return;
        }
        if (tVar.H && tVar.I) {
            return;
        }
        tVar.getClass();
        tVar.G = true;
        tVar.f();
    }
}
