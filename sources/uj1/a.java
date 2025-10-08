package uj1;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.f7;
import com.tencent.mm.storage.h7;
import rj1.z0;

/* loaded from: classes7.dex */
public final class a implements f7 {
    @Override // com.tencent.mm.storage.f7
    public int g0(d3 d3Var, boolean z16) {
        return (d3Var != null && d3.D3(d3Var.h1())) ? 1 : -1;
    }

    @Override // com.tencent.mm.storage.f7
    public d3 get(String str) {
        d3 d3Var;
        if ((str == null || str.length() == 0) || !d3.D3(str)) {
            return null;
        }
        String strC = com.tencent.wechat.iam.biz.u.f203017b.c();
        kotlin.jvm.internal.o.f(strC, "getPersonalCenterBizSync(...)");
        xj1.a aVarX0 = z0.da().x0(!kotlin.jvm.internal.o.b(str, zj1.l.a(strC)) ? z0.ga().G0(str) : str);
        if (aVarX0 != null) {
            d3Var = new d3();
            d3Var.U1(aVarX0.field_nickname);
            x90.x xVar = (x90.x) n0.c(x90.x.class);
            Context context = a3.f181960a;
            String str2 = aVarX0.field_nickname;
            ((w90.e) xVar).getClass();
            d3Var.C2 = com.tencent.mm.pluginsdk.ui.span.a0.i(context, str2);
            d3Var.c2(aVarX0.field_openid);
            d3Var.f61774x2 = d3Var.systemRowid;
        } else {
            d3Var = new d3();
        }
        d3Var.c2(str);
        return d3Var;
    }

    @Override // com.tencent.mm.storage.f7
    public void o0(h7 h7Var, d3 d3Var) {
    }
}
