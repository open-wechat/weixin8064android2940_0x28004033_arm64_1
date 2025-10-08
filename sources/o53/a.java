package o53;

import bv4.w;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import nt0.x1;
import p53.u0;
import r53.i3;
import rg0.j1;

@cv4.b
/* loaded from: classes.dex */
public class a extends w implements u0 {
    public String aa(d3 d3Var) {
        Set set = x1.f314533a;
        String strC = x1.c(d3Var.h1());
        if (!d3.E4(d3Var.h1())) {
            return strC;
        }
        if (strC != null && !strC.equals(d3Var.h1())) {
            return strC;
        }
        List listD1 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().d1(d3Var.h1());
        if (listD1 == null || ((LinkedList) listD1).size() <= 0) {
            return a3.f181964e.getString(R.string.dw);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listD1.iterator();
        while (it.hasNext()) {
            arrayList.add(x1.c((String) it.next()));
        }
        return "(" + x8.c1(arrayList, ", ") + ")";
    }

    public String da(String str) {
        return x1.c(str);
    }

    public String fa(String str, String str2) {
        return x1.d(str, str2);
    }

    public String ga(String str) {
        Set set = x1.f314533a;
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
        return d3VarN == null ? str : !x8.K0(d3VarN.S0()) ? com.tencent.mm.contact.l.q3(d3VarN.S0()) : !x8.K0(d3VarN.y0()) ? com.tencent.mm.contact.l.q3(d3VarN.y0()) : d3.u4(str) ? " " : str;
    }

    public String ma(String str) {
        return x1.f314533a.contains(str) ? "" : str;
    }
}
