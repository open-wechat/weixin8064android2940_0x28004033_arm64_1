package kp3;

import androidx.lifecycle.c1;
import bv4.n0;
import com.tencent.mm.app.q2;
import h90.h1;
import kotlin.jvm.internal.o;
import rg0.j1;

/* loaded from: classes6.dex */
public final class k extends q2 {
    @Override // com.tencent.mm.app.r2
    public void onAppBackground(String str) {
        j1.a();
    }

    @Override // com.tencent.mm.app.r2
    public void onAppForeground(String str) {
        if (j1.a()) {
            bv4.m mVarC = n0.c(h1.class);
            o.f(mVarC, "getService(...)");
            ug0.o oVar = (ug0.o) mVarC;
            if (!ug0.g.class.isAssignableFrom(j90.b.class)) {
                throw new IllegalArgumentException(oVar.getClass().getName().concat(" must extends FeatureServiceComponent"));
            }
            c1 c1VarA = new androidx.lifecycle.j1(oVar.getViewModel(), new ug0.e(oVar)).a(j90.b.class);
            o.f(c1VarA, "get(...)");
            mp3.c.f306146a.tryReport();
        }
    }
}
