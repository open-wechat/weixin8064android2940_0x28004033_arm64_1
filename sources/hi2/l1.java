package hi2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public final class l1 extends androidx.recyclerview.widget.b0 {

    /* renamed from: a */
    public final /* synthetic */ List f261838a;

    /* renamed from: b */
    public final /* synthetic */ List f261839b;

    /* renamed from: c */
    public final /* synthetic */ p1 f261840c;

    /* renamed from: d */
    public final /* synthetic */ Map f261841d;

    public l1(List list, List list2, p1 p1Var, Map map) {
        this.f261838a = list;
        this.f261839b = list2;
        this.f261840c = p1Var;
        this.f261841d = map;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean a(int i16, int i17) {
        Set setKeySet;
        boolean z16 = false;
        Map map = this.f261841d;
        if (map != null && (setKeySet = map.keySet()) != null && setKeySet.contains(Integer.valueOf(i17))) {
            z16 = true;
        }
        boolean z17 = !z16;
        m2.j("Finder.DataMerger", "areContentsTheSame oldItemPosition:" + i16 + " newItemPosition:" + i17 + " isSame:" + z17, null);
        return z17;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    @Override // androidx.recyclerview.widget.b0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(int r9, int r10) {
        /*
            r8 = this;
            java.util.List r0 = r8.f261838a
            java.lang.Object r0 = r0.get(r9)
            hi2.i1 r0 = (hi2.i1) r0
            java.util.List r1 = r8.f261839b
            java.lang.Object r1 = r1.get(r10)
            sf2.j5 r1 = (sf2.j5) r1
            hi2.p1 r2 = r8.f261840c
            r2.getClass()
            sf2.j5 r2 = r0.f261818d
            boolean r3 = r2 instanceof com.tencent.mm.plugin.finder.model.BaseFinderFeed
            if (r3 == 0) goto L81
            boolean r3 = r1 instanceof com.tencent.mm.plugin.finder.model.BaseFinderFeed
            if (r3 == 0) goto L81
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r2 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r2
            com.tencent.mm.plugin.finder.storage.FinderItem r2 = r2.getFeedObject()
            long r2 = r2.field_id
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            sf2.j5 r3 = r0.f261818d
            if (r2 == 0) goto L4f
            r2 = r1
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r2 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r2
            com.tencent.mm.plugin.finder.storage.FinderItem r6 = r2.getFeedObject()
            long r6 = r6.field_id
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 == 0) goto L4f
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r3 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r3
            com.tencent.mm.plugin.finder.storage.FinderItem r0 = r3.getFeedObject()
            long r0 = r0.field_id
            com.tencent.mm.plugin.finder.storage.FinderItem r2 = r2.getFeedObject()
            long r2 = r2.field_id
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L8f
            goto L8d
        L4f:
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r3 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r3
            com.tencent.mm.plugin.finder.storage.FinderItem r2 = r3.getFeedObject()
            long r6 = r2.getLocalId()
            int r2 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r2 == 0) goto L81
            r2 = r1
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r2 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r2
            com.tencent.mm.plugin.finder.storage.FinderItem r6 = r2.getFeedObject()
            long r6 = r6.getLocalId()
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 == 0) goto L81
            com.tencent.mm.plugin.finder.storage.FinderItem r0 = r3.getFeedObject()
            long r0 = r0.getLocalId()
            com.tencent.mm.plugin.finder.storage.FinderItem r2 = r2.getFeedObject()
            long r2 = r2.getLocalId()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L8f
            goto L8d
        L81:
            long r2 = r0.getItemId()
            long r0 = r1.getItemId()
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L8f
        L8d:
            r0 = 1
            goto L90
        L8f:
            r0 = 0
        L90:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "areItemsTheSame oldItemPosition:"
            r1.<init>(r2)
            r1.append(r9)
            java.lang.String r9 = " newItemPosition:"
            r1.append(r9)
            r1.append(r10)
            java.lang.String r9 = " isSame:"
            r1.append(r9)
            r1.append(r0)
            java.lang.String r9 = r1.toString()
            r10 = 0
            java.lang.String r1 = "Finder.DataMerger"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r9, r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: hi2.l1.b(int, int):boolean");
    }

    @Override // androidx.recyclerview.widget.b0
    public Object c(int i16, int i17) {
        StringBuilder sb6 = new StringBuilder("getChangePayload oldItemPosition:");
        sb6.append(i16);
        sb6.append(" newItemPosition:");
        sb6.append(i17);
        sb6.append(" payload:");
        Map map = this.f261841d;
        sb6.append(map != null ? map.get(Integer.valueOf(i17)) : null);
        m2.j("Finder.DataMerger", sb6.toString(), null);
        if (map != null) {
            return map.get(Integer.valueOf(i17));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.b0
    public int d() {
        StringBuilder sb6 = new StringBuilder("getNewListSize: ");
        List list = this.f261839b;
        sb6.append(list.size());
        m2.j("Finder.DataMerger", sb6.toString(), null);
        return list.size();
    }

    @Override // androidx.recyclerview.widget.b0
    public int e() {
        StringBuilder sb6 = new StringBuilder("getOldListSize: ");
        List list = this.f261838a;
        sb6.append(list.size());
        m2.j("Finder.DataMerger", sb6.toString(), null);
        return list.size();
    }
}
