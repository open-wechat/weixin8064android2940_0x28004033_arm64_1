package rg0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.Iterator;
import nt0.lc;
import nt0.mc;

/* loaded from: classes9.dex */
public class s implements vs4.a {
    public s(y yVar) {
    }

    public void a(String str) {
        m2.s("MMKernel.CoreNetwork", "CallbackForReset errorStack %s ", str);
        j1.i();
        if (j1.f() != null) {
            j1.i();
            mc mcVarF = j1.f();
            mcVarF.f314334a = true;
            Iterator it = ((HashSet) mcVarF.f314335b).iterator();
            while (it.hasNext()) {
                lc lcVar = (lc) it.next();
                if (lcVar != null) {
                    lcVar.a();
                }
            }
            mcVarF.f314334a = false;
        }
        j1.i();
        if (j1.u() != null) {
            j1.i();
            j1.u().b(str);
        }
    }
}
