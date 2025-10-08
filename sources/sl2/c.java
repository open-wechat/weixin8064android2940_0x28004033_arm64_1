package sl2;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.n0;
import com.tencent.mm.plugin.finder.feed.model.internal.x;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.plugin.finder.ui.fav.ui.FinderLocalFeedLoader;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dl2.s;
import dl2.t;
import g32.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.d0;
import wq4.yq0;
import wq4.zq0;

/* loaded from: classes2.dex */
public class c extends x {

    /* renamed from: d */
    public final /* synthetic */ FinderLocalFeedLoader f357220d;

    public c(FinderLocalFeedLoader finderLocalFeedLoader) {
        this.f357220d = finderLocalFeedLoader;
    }

    public i b() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, i iVar, com.tencent.mm.protobuf.f fVar) {
        if (!(iVar instanceof r) || !(fVar instanceof zq0)) {
            return null;
        }
        d dVar = (i16 == 0 && i17 == 0) ? d.f357223f : d.f357224g;
        FinderLocalFeedLoader finderLocalFeedLoader = this.f357220d;
        finderLocalFeedLoader.getClass();
        finderLocalFeedLoader.f121543o = dVar;
        if (finderLocalFeedLoader.f121543o == d.f357223f) {
            r rVar = (r) iVar;
            int i18 = rVar.f235661u;
            if (i18 == 0) {
                int i19 = rVar.f235662v;
                finderLocalFeedLoader.f121538g = i19;
                z = i19 > 0;
                finderLocalFeedLoader.f121540i = z;
            } else if (i18 == 2) {
                int i26 = rVar.f235663w;
                finderLocalFeedLoader.f121539h = i26;
                z = i26 < c0.h(finderLocalFeedLoader.f121535d) || finderLocalFeedLoader.f121542n;
                finderLocalFeedLoader.f121541m = z;
            } else if (i18 == 1000) {
                finderLocalFeedLoader.f121540i = finderLocalFeedLoader.f121538g > 0;
                finderLocalFeedLoader.f121541m = finderLocalFeedLoader.f121539h < c0.h(finderLocalFeedLoader.f121535d) || finderLocalFeedLoader.f121542n;
                if (finderLocalFeedLoader.f121540i || finderLocalFeedLoader.f121541m) {
                    z = true;
                }
            }
        }
        b bVar = new b(i16, i17, str);
        zq0 zq0Var = (zq0) fVar;
        LinkedList<FinderObject> list = zq0Var.getList(1);
        o.f(list, "getObjects(...)");
        ArrayList arrayList = new ArrayList(d0.q(list, 10));
        for (FinderObject finderObject : list) {
            o30 o30Var = FinderItem.Companion;
            o.d(finderObject);
            arrayList.add(t.f214868a.p(o30Var.a(finderObject, 256)));
        }
        bVar.setIncrementList(arrayList);
        s sVar = t.f214868a;
        LinkedList list2 = zq0Var.getList(1);
        o.f(list2, "getObjects(...)");
        sVar.j(list2, 256, finderLocalFeedLoader.getContextObj());
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("incrementList size: ");
        List incrementList = bVar.getIncrementList();
        sb6.append(incrementList != null ? Integer.valueOf(incrementList.size()) : null);
        m2.j(tag, sb6.toString(), null);
        bVar.setLastBuffer(null);
        bVar.setHasMore(z);
        bVar.setPullType(((r) iVar).f235661u);
        return bVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetch(Object obj, n0 callback, boolean z16) {
        o.g(callback, "callback");
        super.fetch(obj, callback, z16);
        d dVar = d.f357222e;
        FinderLocalFeedLoader finderLocalFeedLoader = this.f357220d;
        finderLocalFeedLoader.getClass();
        finderLocalFeedLoader.f121543o = dVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public i genInitCgi() {
        FinderLocalFeedLoader finderLocalFeedLoader = this.f357220d;
        List listSubList = finderLocalFeedLoader.f121535d.subList(finderLocalFeedLoader.f121538g, finderLocalFeedLoader.f121539h + 1);
        ArrayList arrayList = new ArrayList(d0.q(listSubList, 10));
        Iterator it = listSubList.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            yq0 yq0Var = new yq0();
            yq0Var.set(0, Long.valueOf(jLongValue));
            arrayList.add(yq0Var);
        }
        r rVar = new r(1000, new LinkedList(arrayList), finderLocalFeedLoader.getContextObj(), 0);
        rVar.f235662v = finderLocalFeedLoader.f121538g;
        rVar.f235663w = finderLocalFeedLoader.f121539h;
        return rVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public i genLoadMoreCgi() {
        FinderLocalFeedLoader finderLocalFeedLoader = this.f357220d;
        if (finderLocalFeedLoader.f121539h >= c0.h(finderLocalFeedLoader.f121535d)) {
            return b();
        }
        int i16 = finderLocalFeedLoader.f121539h + 1;
        if (i16 < 0) {
            i16 = 0;
        }
        int iH = c0.h(finderLocalFeedLoader.f121535d);
        if (i16 > iH) {
            i16 = iH;
        }
        int i17 = finderLocalFeedLoader.f121539h + finderLocalFeedLoader.f121537f;
        if (i17 < 0) {
            i17 = 0;
        }
        int iH2 = c0.h(finderLocalFeedLoader.f121535d);
        if (i17 > iH2) {
            i17 = iH2;
        }
        List listSubList = finderLocalFeedLoader.f121535d.subList(i16, i17 + 1);
        ArrayList arrayList = new ArrayList(d0.q(listSubList, 10));
        Iterator it = listSubList.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            yq0 yq0Var = new yq0();
            yq0Var.set(0, Long.valueOf(jLongValue));
            arrayList.add(yq0Var);
        }
        r rVar = new r(2, new LinkedList(arrayList), finderLocalFeedLoader.getContextObj(), 0);
        rVar.f235662v = i16;
        rVar.f235663w = i17;
        return rVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public i genRefreshCgi() {
        FinderLocalFeedLoader finderLocalFeedLoader = this.f357220d;
        int i16 = finderLocalFeedLoader.f121538g - finderLocalFeedLoader.f121537f;
        if (i16 < 0) {
            i16 = 0;
        }
        int iH = c0.h(finderLocalFeedLoader.f121535d);
        if (i16 > iH) {
            i16 = iH;
        }
        int i17 = finderLocalFeedLoader.f121538g - 1;
        if (i17 < 0) {
            i17 = 0;
        }
        int iH2 = c0.h(finderLocalFeedLoader.f121535d);
        if (i17 > iH2) {
            i17 = iH2;
        }
        List listSubList = finderLocalFeedLoader.f121535d.subList(i16, i17 + 1);
        ArrayList arrayList = new ArrayList(d0.q(listSubList, 10));
        Iterator it = listSubList.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            yq0 yq0Var = new yq0();
            yq0Var.set(0, Long.valueOf(jLongValue));
            arrayList.add(yq0Var);
        }
        r rVar = new r(0, new LinkedList(arrayList), finderLocalFeedLoader.getContextObj(), 0);
        rVar.f235662v = i16;
        rVar.f235663w = i17;
        return rVar;
    }
}
