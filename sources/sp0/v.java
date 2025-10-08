package sp0;

import androidx.lifecycle.k0;
import com.tencent.maas.base.MJID;
import rq0.u0;

/* loaded from: classes6.dex */
public final class v implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f357861d;

    public v(d0 d0Var) {
        this.f357861d = d0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        MJID mjid;
        d0 d0Var = this.f357861d;
        if (d0Var.G3().d4() || !d0Var.R3() || (mjid = d0Var.C) == null) {
            return;
        }
        u0.c4(d0Var.C3(), mjid, false, false, 4, null);
    }
}
