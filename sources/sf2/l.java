package sf2;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;

/* loaded from: classes2.dex */
public final class l {
    public l(kotlin.jvm.internal.i iVar) {
    }

    public final m a(ArrayList arrayList, ArrayList arrayList2) {
        m mVar = new m();
        if (arrayList == null && arrayList2 == null) {
            return mVar;
        }
        if (arrayList == null && arrayList2 != null) {
            mVar.f355458a = arrayList2;
            mVar.f355460c = b(arrayList2);
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveList", "[updateLiveList]increment list:" + arrayList2, null);
            return mVar;
        }
        if (arrayList != null && arrayList2 == null) {
            mVar.f355459b = arrayList;
            mVar.f355461d = b(arrayList);
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveList", "[updateLiveList]remove list:" + arrayList, null);
            return mVar;
        }
        kotlin.jvm.internal.o.d(arrayList);
        ArrayList arrayList3 = new ArrayList(arrayList);
        ArrayList arrayList4 = new ArrayList(arrayList);
        kotlin.jvm.internal.o.d(arrayList2);
        ArrayList arrayList5 = new ArrayList(arrayList2);
        arrayList3.retainAll(arrayList5);
        arrayList4.removeAll(arrayList3);
        arrayList5.removeAll(arrayList3);
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveList", "[updateLiveList]mix list:" + arrayList3, null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveList", "[updateLiveList]remove list:" + arrayList4, null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveList", "[updateLiveList]increment list:" + arrayList5, null);
        mVar.f355459b = arrayList4;
        mVar.f355458a = arrayList5;
        mVar.f355461d = b(arrayList4);
        mVar.f355460c = b(arrayList5);
        return mVar;
    }

    public final String b(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            h1 h1Var = (h1) it.next();
            if (h1Var instanceof h1) {
                FinderContact contact = h1Var.f355383d.getContact();
                jSONArray.put(contact != null ? contact.getUsername() : null);
            }
        }
        String string = jSONArray.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
