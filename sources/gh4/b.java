package gh4;

import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import nt0.g9;

/* loaded from: classes8.dex */
public abstract class b extends c {
    public String d(String str, i8 i8Var) {
        int iT;
        String strTrim;
        return (!d3.E4(str) || (iT = g9.t(i8Var.j())) == -1 || (strTrim = i8Var.j().substring(0, iT).trim()) == null || strTrim.length() <= 0) ? str : strTrim;
    }
}
