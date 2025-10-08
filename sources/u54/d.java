package u54;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public final class d implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public String f370167d;

    /* renamed from: e, reason: collision with root package name */
    public String f370168e;

    /* renamed from: f, reason: collision with root package name */
    public List f370169f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public ArrayList f370170g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f370171h = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f370172i = new HashMap();

    public final ArrayList a(List list) {
        ArrayList arrayList = new ArrayList();
        if (list == null || list.isEmpty()) {
            return arrayList;
        }
        arrayList.add(list.get(0));
        if (list.size() == 1) {
            return arrayList;
        }
        int size = list.size();
        for (int i16 = 1; i16 < size; i16++) {
            c cVar = (c) list.get(i16);
            String str = cVar.f370163g;
            int i17 = str != null ? Integer.parseInt(str) : 0;
            String str2 = ((c) list.get(i16 - 1)).f370163g;
            for (int iMax = Math.max(((str2 != null ? Integer.parseInt(str2) : 0) - i17) - 1, 0); iMax > 0; iMax--) {
                c cVar2 = new c(null);
                cVar2.f370163g = String.valueOf(i17 + iMax);
                arrayList.add(cVar2);
            }
            arrayList.add(cVar);
        }
        m2.j("MicroMsg.TextStatus.HistoryItem", "fillList: resultList.size:" + arrayList.size(), null);
        return arrayList;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
