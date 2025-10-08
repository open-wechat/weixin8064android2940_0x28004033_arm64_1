package n62;

import androidx.lifecycle.k0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import ld2.u;
import oh5.f0;
import zd2.j0;

/* loaded from: classes3.dex */
public final class c implements k0 {

    /* renamed from: d */
    public final /* synthetic */ h f309147d;

    public c(h hVar) {
        this.f309147d = hVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        j0 j0Var = (j0) obj;
        h hVar = this.f309147d;
        f0 f0Var = null;
        if (j0Var != null) {
            if (j0Var.f443849b) {
                m2.j("FinderLiveCheerAnimationPlugin", "showCheerAnimation isLandscape: " + hVar.v0() + " data : " + j0Var, null);
                q2 q2Var = hVar.f309163q;
                if (q2Var != null) {
                    o2.a(q2Var, null, 1, null);
                }
                MMPAGView mMPAGView = hVar.f309162p;
                mMPAGView.n();
                mMPAGView.setProgress(0.0d);
                hVar.f309163q = u.n(hVar, p1.f293216c, null, new g(hVar, j0Var, null), 2, null);
            } else {
                hVar.s1(true);
            }
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            hVar.s1(true);
        }
    }
}
