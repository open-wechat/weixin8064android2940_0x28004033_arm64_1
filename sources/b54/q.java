package b54;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.f7;
import com.tencent.mm.storage.h7;
import wk5.n0;

/* loaded from: classes7.dex */
public final class q implements f7 {
    @Override // com.tencent.mm.storage.f7
    public int g0(d3 d3Var, boolean z16) {
        return (d3Var != null && d3.x4(d3Var.h1())) ? 1 : -1;
    }

    @Override // com.tencent.mm.storage.f7
    public d3 get(String str) {
        d3 d3Var;
        if ((str == null || n0.K(str)) || !d3.x4(str)) {
            return null;
        }
        b64.r rVarDa = ((x) bv4.n0.c(x.class)).da(str);
        if (rVarDa != null) {
            d3Var = new d3();
            String str2 = rVarDa.field_nickname;
            d3Var.U1(str2 == null || n0.K(str2) ? "\u200b" : rVarDa.field_nickname);
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = a3.f181960a;
            String str3 = rVarDa.field_nickname;
            ((w90.e) xVar).getClass();
            d3Var.C2 = com.tencent.mm.pluginsdk.ui.span.a0.i(context, str3);
            d3Var.c2(rVarDa.field_userName);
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
