package b35;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class m implements di5.l {
    @Override // di5.l
    public Object invoke(Object obj) {
        ArrayList snapshotList = (ArrayList) obj;
        kotlin.jvm.internal.o.g(snapshotList, "snapshotList");
        m2.j("MicroMsg.SelectContactAddressBookRecommendStrictDupUIC", "removeRecommendChatRoomUpdater", null);
        Iterator it = snapshotList.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.o.f(next, "next(...)");
            int i16 = s25.j.I;
            int i17 = ((s25.j) next).f351529e;
            if (i17 == i16 || i17 == s25.j.f351527J) {
                it.remove();
            }
        }
        return oh5.f0.f319900a;
    }
}
