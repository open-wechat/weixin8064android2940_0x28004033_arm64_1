package eo;

import com.tencent.cso.CsoLoader;

/* loaded from: classes6.dex */
public class z extends b0 {
    public z(x xVar) {
        super(null);
    }

    @Override // eo.b0
    public void b(String str) {
        CsoLoader.e(str);
    }

    @Override // eo.b0
    public String c(String str) {
        String strH = CsoLoader.h(str);
        return strH.equals("<skipped>") ? str : strH;
    }

    @Override // eo.b0
    public String d(String str) {
        String strI = CsoLoader.i(str);
        return strI.equals("<skipped>") ? str : strI;
    }
}
