package li2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.d0;
import rg0.j1;
import wq4.p66;
import wq4.pc0;

/* loaded from: classes2.dex */
public final class a {
    public a(i iVar) {
    }

    public final List a(List tabTypeList) {
        LinkedList list;
        Object next;
        o.g(tabTypeList, "tabTypeList");
        String strV = j1.u().d().v(y2.USERINFO_MY_FINDER_ORDER_TAB_COUNTS_STRING_SYNC, "");
        pc0 pc0Var = new pc0();
        try {
            pc0Var.parseFrom(x8.h(strV));
        } catch (Exception e16) {
            m2.m("safeParser", "", e16);
            pc0Var = null;
        }
        ArrayList arrayList = new ArrayList(d0.q(tabTypeList, 10));
        Iterator it = tabTypeList.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            int integer = 0;
            if (pc0Var != null && (list = pc0Var.getList(1)) != null) {
                Iterator it5 = list.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it5.next();
                    if (((p66) next).getInteger(0) == iIntValue) {
                        break;
                    }
                }
                p66 p66Var = (p66) next;
                if (p66Var != null) {
                    integer = p66Var.getInteger(1);
                }
            }
            arrayList.add(Integer.valueOf(integer));
        }
        return arrayList;
    }
}
