package vx2;

import bv4.w;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import lt4.d0;
import lt4.i0;
import r53.i3;
import rg0.j1;
import wk5.n0;

@cv4.b
/* loaded from: classes7.dex */
public final class q extends w implements wx2.e {
    public d3 aa(String str, int i16) {
        String strQ3 = fa().Q3(str, i16);
        if (strQ3 != null) {
            d3 d3VarQ = ((u1) ((i3) j1.s(i3.class))).fa().q(strQ3);
            if (d3VarQ.u2()) {
                return d3VarQ;
            }
        }
        return null;
    }

    public String da(String userName, int i16) {
        xx2.j jVarFa = fa();
        if (userName == null || n0.K(userName)) {
            return "";
        }
        xx2.f fVar = jVarFa.f428226n;
        fVar.getClass();
        kotlin.jvm.internal.o.g(userName, "userName");
        xx2.b bVarA = fVar.a(new xx2.e(userName));
        if (bVarA == null) {
            i0 TABLE = yx2.a.f440239h;
            kotlin.jvm.internal.o.f(TABLE, "TABLE");
            lt4.a USERNAME = yx2.a.f440240i;
            kotlin.jvm.internal.o.f(USERNAME, "USERNAME");
            d0 d0VarI = TABLE.i();
            x8.n(userName);
            d0VarI.f300465d = USERNAME.j(userName);
            bVarA = (xx2.b) d0VarI.a().o(jVarFa.f182664g.L2(), xx2.b.class);
            if (bVarA != null) {
                fVar.b(bVarA);
            } else {
                bVarA = new xx2.b();
                bVarA.field_UserName = userName;
                bVarA.field_HashUserName = jVarFa.L3(userName, jVarFa.O3());
                bVarA.field_CommHashUserName = jVarFa.L3(userName, jVarFa.N3());
                bVarA.field_HardCodeHashUserName = jVarFa.L3(userName, jVarFa.P3());
                fVar.b(bVarA);
            }
        }
        return i16 != 2 ? i16 != 3 ? bVarA.field_HashUserName : bVarA.field_HardCodeHashUserName : bVarA.field_CommHashUserName;
    }

    public final xx2.j fa() {
        ug0.i iVar = ug0.k.f372754h;
        xx2.a aVar = (xx2.a) iVar.a(xx2.a.class);
        String str = xx2.j.f428222o;
        aVar.B3(xx2.j.f428222o);
        return (xx2.j) ((ug0.k) iVar.a(xx2.a.class)).C3(xx2.j.class);
    }

    public String ga(String str, int i16) {
        return fa().Q3(str, i16);
    }

    public List ma(List list, int i16) {
        xx2.j jVarFa = fa();
        LinkedList linkedList = new LinkedList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String strQ3 = jVarFa.Q3((String) it.next(), i16);
                if (strQ3 == null) {
                    strQ3 = "";
                }
                linkedList.add(strQ3);
            }
        }
        return linkedList;
    }
}
