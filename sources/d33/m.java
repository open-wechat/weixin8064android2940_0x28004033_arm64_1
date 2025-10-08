package d33;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import l23.a0;
import l23.b0;
import l23.x;

/* loaded from: classes4.dex */
public final class m extends b0 {
    @Override // l23.c0
    public String f() {
        return "preloadEcsJumpInfo";
    }

    @Override // l23.c0
    public boolean n() {
        return true;
    }

    @Override // l23.b0
    public void s(a0 param) {
        kotlin.jvm.internal.o.g(param, "param");
        String strOptString = param.optString("ecsJumpInfo", "");
        kotlin.jvm.internal.o.d(strOptString);
        if (strOptString.length() == 0) {
            m2.e("MBJsApiPreloadEcsJumpInfo", "error: ecsJumpInfo is empty", null);
            r().invoke(j(x.f295370d, "ecsJumpInfo is empty"));
            return;
        }
        m2.j("MBJsApiPreloadEcsJumpInfo", "preload, ecsJumpInfo: ".concat(strOptString), null);
        bv4.m mVarC = n0.c(np.m.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        np.m mVar = (np.m) mVarC;
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        np.m.Ja(mVar, new np.a(context), strOptString, null, null, 12, null);
        r().invoke(k());
    }
}
