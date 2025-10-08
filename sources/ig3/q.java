package ig3;

import androidx.lifecycle.k0;
import com.tencent.mm.plugin.profile.ui.tab.list.BizProfileTabMsgFragment;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.b5;
import wq4.e5;
import wq4.fk;
import wq4.h5;
import wq4.hk;
import wq4.sj;

/* loaded from: classes13.dex */
public final class q implements k0 {

    /* renamed from: d */
    public final /* synthetic */ BizProfileTabMsgFragment f269988d;

    public q(BizProfileTabMsgFragment bizProfileTabMsgFragment) {
        this.f269988d = bizProfileTabMsgFragment;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        fk fkVar;
        e5 e5Var;
        b5 b5Var;
        e5 e5Var2;
        b5 b5Var2;
        hk hkVar = (hk) obj;
        if (hkVar == null) {
            return;
        }
        BizProfileTabMsgFragment bizProfileTabMsgFragment = this.f269988d;
        sj sjVar = bizProfileTabMsgFragment.O().f400832f;
        sj sjVar2 = bizProfileTabMsgFragment.f145277q;
        if (sjVar == null) {
            hkVar.f400832f = hkVar.f400832f;
        } else {
            sj sjVar3 = hkVar.f400832f;
            if (sjVar3 != null && (fkVar = sjVar3.f409898g) != null) {
                sjVar2.f409898g = fkVar;
                bizProfileTabMsgFragment.O().f400832f.f409898g = fkVar;
            }
        }
        sj sjVar4 = hkVar.f400832f;
        if (sjVar4 != null) {
            LinkedList linkedList = sjVar4.f409895d;
            boolean z16 = false;
            if (linkedList != null) {
                sjVar2.f409895d.addAll(linkedList);
                LinkedList linkedList2 = bizProfileTabMsgFragment.f145278r;
                Iterator it = linkedList2.iterator();
                kotlin.jvm.internal.o.f(it, "iterator(...)");
                while (it.hasNext()) {
                    h5 h5Var = ((hg3.h) it.next()).f261474a;
                    LinkedList linkedList3 = sjVar2.f409895d;
                    if (linkedList3 != null) {
                        Iterator it5 = linkedList3.iterator();
                        while (it5.hasNext()) {
                            if (((h5) it5.next()).f400534i.f397929d.f395306d == ((h5Var == null || (e5Var2 = h5Var.f400534i) == null || (b5Var2 = e5Var2.f397929d) == null) ? 0 : b5Var2.f395306d)) {
                                com.tencent.mm.plugin.profile.ui.tab.m.f145284a.a((h5Var == null || (e5Var = h5Var.f400534i) == null || (b5Var = e5Var.f397929d) == null) ? 0 : b5Var.f395306d);
                                it.remove();
                            }
                        }
                    }
                }
                j jVar = bizProfileTabMsgFragment.f145276p;
                if (jVar == null) {
                    kotlin.jvm.internal.o.o("mAdapter");
                    throw null;
                }
                jVar.x(sjVar2, Integer.valueOf(bizProfileTabMsgFragment.O().f400832f.f409900i), bizProfileTabMsgFragment.O().f400832f.f409899h, linkedList2);
            }
            fk fkVar2 = sjVar4.f409898g;
            if (fkVar2 != null && fkVar2.f399127e == 0) {
                z16 = true;
            }
            if (z16) {
                return;
            }
            bizProfileTabMsgFragment.S().addFooterView(bizProfileTabMsgFragment.N());
        }
    }
}
