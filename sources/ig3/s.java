package ig3;

import androidx.lifecycle.k0;
import com.tencent.mm.plugin.profile.ui.tab.list.BizProfileTabMsgFragment;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.d5;
import wq4.e5;
import wq4.h5;
import wq4.sj;

/* loaded from: classes13.dex */
public final class s implements k0 {

    /* renamed from: d */
    public final /* synthetic */ BizProfileTabMsgFragment f269990d;

    public s(BizProfileTabMsgFragment bizProfileTabMsgFragment) {
        this.f269990d = bizProfileTabMsgFragment;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        hg3.f fVar = (hg3.f) obj;
        if (fVar == null) {
            return;
        }
        BizProfileTabMsgFragment bizProfileTabMsgFragment = this.f269990d;
        LinkedList linkedList = bizProfileTabMsgFragment.f145277q.f409895d;
        Iterator it = linkedList.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            h5 h5Var = (h5) it.next();
            e5 e5Var = h5Var.f400534i;
            int i16 = e5Var.f397929d.f395306d;
            int i17 = fVar.f261471a;
            if (i16 == i17) {
                int size = e5Var.f397930e.size();
                boolean z16 = true;
                int i18 = fVar.f261472b;
                if (size == 1) {
                    m2.j(bizProfileTabMsgFragment.f145272i, "delete msg " + i17 + " and index " + i18, null);
                    it.remove();
                } else {
                    int iIndexOf = linkedList.indexOf(h5Var);
                    LinkedList linkedList2 = new LinkedList(h5Var.f400534i.f397930e);
                    Iterator it5 = linkedList2.iterator();
                    kotlin.jvm.internal.o.f(it5, "iterator(...)");
                    while (true) {
                        if (!it5.hasNext()) {
                            z16 = false;
                            break;
                        } else if (((d5) it5.next()).f397104g == i18) {
                            it5.remove();
                            break;
                        }
                    }
                    if (z16) {
                        h5Var.f400534i.f397930e = linkedList2;
                        if (iIndexOf != -1) {
                            linkedList.set(iIndexOf, h5Var);
                        }
                    }
                }
            }
        }
        j jVar = bizProfileTabMsgFragment.f145276p;
        if (jVar == null) {
            kotlin.jvm.internal.o.o("mAdapter");
            throw null;
        }
        sj sjVar = bizProfileTabMsgFragment.O().f400832f;
        Integer numValueOf = sjVar != null ? Integer.valueOf(sjVar.f409900i) : null;
        sj sjVar2 = bizProfileTabMsgFragment.O().f400832f;
        jVar.x(bizProfileTabMsgFragment.f145277q, numValueOf, sjVar2 != null ? sjVar2.f409899h : null, bizProfileTabMsgFragment.f145278r);
    }
}
