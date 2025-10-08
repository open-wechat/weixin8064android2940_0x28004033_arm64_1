package ig3;

import androidx.lifecycle.k0;
import com.tencent.mm.plugin.profile.ui.tab.list.BizProfileTabMsgFragment;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.h5;
import wq4.sj;

/* loaded from: classes13.dex */
public final class r implements k0 {

    /* renamed from: d */
    public final /* synthetic */ BizProfileTabMsgFragment f269989d;

    public r(BizProfileTabMsgFragment bizProfileTabMsgFragment) {
        this.f269989d = bizProfileTabMsgFragment;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        hg3.g gVar = (hg3.g) obj;
        if (gVar == null) {
            return;
        }
        BizProfileTabMsgFragment bizProfileTabMsgFragment = this.f269989d;
        bizProfileTabMsgFragment.f145278r.clear();
        sj sjVar = bizProfileTabMsgFragment.f145277q;
        LinkedList linkedList = bizProfileTabMsgFragment.f145278r;
        List<hg3.h> list = gVar.f261473a;
        if (list != null) {
            for (hg3.h hVar : list) {
                if (hVar.f261474a != null) {
                    if (hVar.f261475b == f.f269929i) {
                        LinkedList Msg = sjVar.f409895d;
                        kotlin.jvm.internal.o.f(Msg, "Msg");
                        Iterator it = Msg.iterator();
                        boolean z16 = false;
                        while (it.hasNext()) {
                            int i16 = ((h5) it.next()).f400534i.f397929d.f395306d;
                            int i17 = hVar.f261474a.f400534i.f397929d.f395306d;
                            if (i16 == i17) {
                                com.tencent.mm.plugin.profile.ui.tab.m.f145284a.a(i17);
                                z16 = true;
                            }
                        }
                        if (!z16) {
                            linkedList.add(hVar);
                        }
                    } else {
                        linkedList.add(hVar);
                    }
                }
            }
        }
        j jVar = bizProfileTabMsgFragment.f145276p;
        if (jVar == null) {
            kotlin.jvm.internal.o.o("mAdapter");
            throw null;
        }
        sj sjVar2 = bizProfileTabMsgFragment.O().f400832f;
        Integer numValueOf = sjVar2 != null ? Integer.valueOf(sjVar2.f409900i) : null;
        sj sjVar3 = bizProfileTabMsgFragment.O().f400832f;
        jVar.x(sjVar, numValueOf, sjVar3 != null ? sjVar3.f409899h : null, linkedList);
    }
}
