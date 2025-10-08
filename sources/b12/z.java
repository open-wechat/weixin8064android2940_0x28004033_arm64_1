package b12;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.plugin.fav.ui.c3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import vz1.d2;
import vz1.x3;
import xp4.h1;

@cv4.b
/* loaded from: classes7.dex */
public class z extends bv4.w implements x3 {
    public void aa(Context context, String str, d2 d2Var, int i16, boolean z16, final ds2.x xVar) throws Resources.NotFoundException {
        cn.a aVarA;
        c3 c3Var = c3.f94974a;
        if (c3Var.b(d2Var) && (aVarA = c3Var.a(d2Var, 302)) != null) {
            ArrayList arrayListP1 = x8.P1(str.split(","));
            ds2.a0 a0Var = (ds2.a0) n0.c(ds2.a0.class);
            ds2.t tVar = new ds2.t();
            tVar.f215826b = xVar;
            tVar.f215829e.f215830a = 6;
            ((b45.b0) a0Var).da(context, aVarA, arrayListP1, tVar);
            return;
        }
        h1 h1Var = new h1(context);
        h1Var.l(str);
        y.k(h1Var, context, d2Var);
        y.l(h1Var, context, -1, d2Var, -1L, "");
        h1Var.g(Boolean.valueOf(z16));
        h1Var.j(i16);
        h1Var.a(new com.tencent.mm.ui.widget.dialog.g() { // from class: b12.z$$a
            @Override // com.tencent.mm.ui.widget.dialog.g
            public final void a(boolean z17, String str2, int i17) {
                ds2.x xVar2 = xVar;
                if (xVar2 != null) {
                    xVar2.a(z17, str2, new Bundle());
                }
            }
        });
        h1Var.k();
    }
}
