package n42;

import com.tencent.mm.plugin.finder.extension.reddot.l9;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import pp2.z8;
import wq4.kr2;
import wq4.nr2;

/* loaded from: classes2.dex */
public final class a {
    public a(i iVar) {
    }

    public final b a(int i16, z8 manager) {
        g gVar;
        o.g(manager, "manager");
        String strA = l9.a(i16);
        ra raVarI0 = manager.I0(strA);
        kr2 kr2VarP0 = raVarI0 != null ? raVarI0.P0(strA) : null;
        nr2 nr2Var = new nr2();
        StringBuilder sb6 = new StringBuilder("[FinderTipsShowTabExt#transform] tabType=");
        sb6.append(i16);
        sb6.append(" path=");
        sb6.append(strA);
        sb6.append(" show_ext_info_type=");
        sb6.append(kr2VarP0 != null ? Integer.valueOf(kr2VarP0.f403379n) : null);
        sb6.append(" show_ext_info=");
        int i17 = 0;
        sb6.append((kr2VarP0 != null ? kr2VarP0.f403380o : null) != null);
        m2.j("Finder.TipsShowTabExt", sb6.toString(), null);
        if ((kr2VarP0 != null && kr2VarP0.f403379n == 2) && (gVar = kr2VarP0.f403380o) != null) {
            nr2Var.parseFrom(gVar != null ? gVar.g() : null);
            m2.j("Finder.TipsShowTabExt", "tabType=" + i16 + " serverJumpPriority=" + nr2Var.f405943d, null);
        } else if (kr2VarP0 != null) {
            if (i16 == 1) {
                i17 = 700000;
            } else if (i16 == 3) {
                i17 = 600000;
            } else if (i16 == 4) {
                i17 = 500000;
            }
            nr2Var.f405943d = i17;
        }
        return new b(i16, nr2Var);
    }
}
