package sf2;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import wq4.yk2;

/* loaded from: classes2.dex */
public final class n2 {
    public n2(kotlin.jvm.internal.i iVar) {
    }

    public static /* synthetic */ yk2 b(n2 n2Var, List list, com.tencent.mm.protobuf.g gVar, int i16, int i17, int i18, Object obj) {
        if ((i18 & 2) != 0) {
            gVar = null;
        }
        if ((i18 & 4) != 0) {
            i16 = 0;
        }
        if ((i18 & 8) != 0) {
            i17 = 0;
        }
        return n2Var.a(list, gVar, i16, i17);
    }

    public final yk2 a(List feeds, com.tencent.mm.protobuf.g gVar, int i16, int i17) {
        kotlin.jvm.internal.o.g(feeds, "feeds");
        yk2 yk2Var = new yk2();
        qb2.l lVar = qb2.l.f334578a;
        String str = null;
        if (!feeds.isEmpty()) {
            ArrayList arrayList = new ArrayList(ph5.d0.q(feeds, 10));
            Iterator it = feeds.iterator();
            while (it.hasNext()) {
                arrayList.add(((o2) it.next()).f355502n);
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append(System.currentTimeMillis());
            sb6.append('-');
            sb6.append(arrayList.hashCode());
            String string = sb6.toString();
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveActivityDataTransaction", "storeReplayFeedList " + string + ",size:" + arrayList.size() + '!', null);
            HashMap map = qb2.l.f334579b;
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                arrayList2.add(((FinderObject) it5.next()).toByteArray());
            }
            map.put(string, arrayList2);
            str = string;
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveActivityDataTransaction", "storeReplayFeedList feeds is empty!", null);
        }
        yk2Var.set(0, str);
        yk2Var.set(2, gVar);
        yk2Var.set(3, Integer.valueOf(i16));
        yk2Var.set(4, Integer.valueOf(i17));
        return yk2Var;
    }
}
