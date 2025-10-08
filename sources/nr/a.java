package nr;

import bv4.w;
import com.tencent.mm.storage.i;
import gl.n;
import java.util.Iterator;
import java.util.List;
import xu4.a0;

@cv4.b
/* loaded from: classes4.dex */
public class a extends w implements or.e {
    public void aa(List list) {
        i iVarAa = e11.e.da().aa();
        iVarAa.getClass();
        if (list == null || list.size() == 0) {
            return;
        }
        long id6 = Thread.currentThread().getId();
        a0 a0Var = iVarAa.f183465e;
        long jB = a0Var.b(id6);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            iVarAa.replace((n) it.next());
        }
        a0Var.h(jB);
    }

    public void da(String str, int i16, String str2) {
        e11.e.da().aa().O0(str, i16, str2);
    }
}
