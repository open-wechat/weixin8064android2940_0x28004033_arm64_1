package qf2;

import bv4.n0;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.l;
import kotlinx.coroutines.p1;
import ol1.x;
import wq4.gp;
import wq4.o3;

/* loaded from: classes3.dex */
public final class a implements x {
    @Override // ol1.x
    public void Ig(LinkedList linkedList, boolean z16) {
        try {
            LinkedList linkedList2 = new LinkedList();
            if (linkedList != null) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    gp gpVar = (gp) it.next();
                    if (gpVar.f400131e == 1) {
                        o3 o3Var = new o3();
                        o3Var.parseFrom(gpVar.f400132f.f181696a);
                        linkedList2.add(o3Var);
                    }
                }
            }
            m2.j("BypMsgFinderLiveShopSyncHandler", "[onReceive] msgList.size = " + linkedList2.size(), null);
            rf2.e eVarJd = ((v4) n0.c(v4.class)).Jd();
            eVarJd.getClass();
            l.d(h2.f293122d, p1.f293216c, null, new rf2.d(linkedList2, eVarJd, null), 2, null);
        } catch (Exception e16) {
            m2.n("BypMsgFinderLiveShopSyncHandler", e16, "", new Object[0]);
        }
    }
}
