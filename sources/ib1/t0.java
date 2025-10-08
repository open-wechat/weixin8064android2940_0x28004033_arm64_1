package ib1;

import android.content.res.Resources;
import android.util.SparseIntArray;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class t0 extends s0 {
    public t0(u0 u0Var) {
    }

    @Override // ib1.s0, ib1.p0
    public void Z5(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str) throws Resources.NotFoundException {
        if (!(lVar instanceof com.tencent.mm.plugin.appbrand.jsapi.c0)) {
            super.Z5(lVar, str);
            return;
        }
        AppBrandRuntime runtime = ((com.tencent.mm.plugin.appbrand.jsapi.c0) lVar).getRuntime();
        SparseIntArray sparseIntArray = d.f269086a;
        if (runtime == null || x8.K0(str)) {
            return;
        }
        runtime.g1(new c(runtime, a3.f181964e.getString(R.string.n1, a3.f181964e.getString(d.f269086a.get(str.hashCode())))));
    }
}
