package b84;

import com.tencent.mm.vfs.w6;
import f74.u4;
import gf5.d10;
import gf5.f30;
import gf5.fz;
import gf5.kb0;
import kotlin.jvm.internal.o;
import wk5.n0;
import x74.l;

/* loaded from: classes9.dex */
public abstract class a {
    public static final String a(kb0 kb0Var) {
        String url;
        int i16;
        String url2;
        String strI;
        o.g(kb0Var, "<this>");
        String strD = null;
        if (kb0Var.d() == null) {
            return null;
        }
        if (l.j(kb0Var.d().f240146e)) {
            String filePath = kb0Var.d().i().getFilePath();
            String strI2 = w6.i(filePath, false);
            return strI2 == null ? filePath : strI2;
        }
        boolean z16 = true;
        if (u4.h(kb0Var)) {
            String url3 = kb0Var.e().getUrl();
            if (url3 != null && url3.length() != 0) {
                z16 = false;
            }
            if (z16) {
                f30 f30VarM = kb0Var.d().m();
                url2 = f30VarM.f239827o[5] ? f30VarM.f239823h : "";
            } else {
                url2 = kb0Var.e().getUrl();
            }
            return (!kb0Var.d().m().f239822g || (strI = w6.i(url2, false)) == null) ? url2 : strI;
        }
        String url4 = kb0Var.e().getUrl();
        if (url4 == null || url4.length() == 0) {
            d10 d10VarJ = kb0Var.d().j();
            url = d10VarJ != null ? d10VarJ.i() : null;
        } else {
            url = kb0Var.e().getUrl();
        }
        if (url != null && !n0.K(url)) {
            return url;
        }
        fz fzVarD = kb0Var.d();
        if (fzVarD != null && ((i16 = fzVarD.f240146e) == 2 || i16 == 3)) {
            strD = fzVarD.b().d();
        }
        return strD;
    }
}
