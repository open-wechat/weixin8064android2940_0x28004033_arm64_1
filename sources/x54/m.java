package x54;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.g0;
import s44.r1;

/* loaded from: classes10.dex */
public final class m {
    public m(kotlin.jvm.internal.i iVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0112  */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v19 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List a(android.content.Context r25) {
        /*
            Method dump skipped, instructions count: 1263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x54.m.a(android.content.Context):java.util.List");
    }

    public final List b(List list, boolean z16) {
        if (!r1.h()) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            b64.f fVar = (b64.f) list.get(i16);
            if (i16 == 0 && z16) {
                arrayList.add(fVar);
            } else if (fVar.P0()) {
                arrayList2.add(fVar);
            } else {
                arrayList3.add(fVar);
            }
        }
        m2.j("MicroMsg.TextStatus.OtherTopicFriendDataSource", "beforeSort [readList] = " + arrayList2, null);
        m2.j("MicroMsg.TextStatus.OtherTopicFriendDataSource", "beforeSort [unReadList] = " + arrayList3, null);
        l lVar = l.f420896d;
        g0.t(arrayList2, lVar);
        g0.t(arrayList3, lVar);
        m2.j("MicroMsg.TextStatus.OtherTopicFriendDataSource", "afterSort [readList] = " + arrayList2, null);
        m2.j("MicroMsg.TextStatus.OtherTopicFriendDataSource", "afterSort [unReadList] = " + arrayList3, null);
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList.add((b64.f) it.next());
        }
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            arrayList.add((b64.f) it5.next());
        }
        return arrayList;
    }
}
