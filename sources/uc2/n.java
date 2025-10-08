package uc2;

import android.content.res.Resources;
import androidx.lifecycle.k0;
import ld2.u;
import org.json.JSONException;
import zd2.k5;

/* loaded from: classes.dex */
public final class n implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f372103d;

    public n(r rVar) {
        this.f372103d = rVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws JSONException, Resources.NotFoundException {
        k5 k5Var = (k5) obj;
        int iOrdinal = k5Var.f443885a.ordinal();
        r rVar = this.f372103d;
        if (iOrdinal == 0) {
            r.s1(rVar, k5Var);
            return;
        }
        if (iOrdinal == 1) {
            rVar.l0(1, k5Var.f443886b, new l(k5Var, rVar));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            long j16 = k5Var.f443886b;
            m mVar = new m(k5Var, rVar);
            rVar.getClass();
            u.n(rVar, null, null, new f(rVar, j16, mVar, null), 3, null);
        }
    }
}
