package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import dz0.pa;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import wq4.al2;
import wq4.fn0;

/* loaded from: classes2.dex */
public final class t4 extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d */
    public final /* synthetic */ FinderMemberFeedLoader f102483d;

    public t4(FinderMemberFeedLoader finderMemberFeedLoader) {
        this.f102483d = finderMemberFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse callInit() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        r4 r4Var = new r4(0, 0, "");
        ArrayList arrayList = new ArrayList();
        FinderMemberFeedLoader finderMemberFeedLoader = this.f102483d;
        List listMergeLocalData = mergeLocalData(arrayList, finderMemberFeedLoader.f101647e, 0, Integer.MAX_VALUE);
        ArrayList arrayList2 = new ArrayList();
        if (finderMemberFeedLoader.f101650h == 0) {
            Iterator it = listMergeLocalData.iterator();
            while (it.hasNext()) {
                arrayList2.add(dl2.t.f214868a.p((FinderItem) it.next()));
            }
        }
        r4Var.setIncrementList(arrayList2);
        return r4Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) throws IllegalAccessException, JSONException, IOException, IllegalArgumentException, InvocationTargetException {
        List listJ;
        Object next;
        if (!(iVar instanceof zo.o) || !(fVar instanceof fn0)) {
            return null;
        }
        boolean z16 = (i16 == 0 && i17 == 0 && ((fn0) fVar).f399219f == 0) ? false : true;
        r4 r4Var = new r4(i16, i17, str);
        fn0 fn0Var = (fn0) fVar;
        LinkedList linkedList = fn0Var.f399217d;
        boolean z17 = linkedList == null || linkedList.isEmpty();
        FinderMemberFeedLoader finderMemberFeedLoader = this.f102483d;
        if (z17) {
            listJ = ph5.p0.f327427d;
        } else {
            dl2.s sVar = dl2.t.f214868a;
            LinkedList object = fn0Var.f399217d;
            kotlin.jvm.internal.o.f(object, "object");
            listJ = sVar.j(object, 73728, finderMemberFeedLoader.getContextObj());
        }
        zo.o oVar = (zo.o) iVar;
        if (oVar.f446432p == 0) {
            listJ = mergeLocalData(listJ, oVar.f446431o, 0, Integer.MAX_VALUE);
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(listJ, 10));
        Iterator it = listJ.iterator();
        while (it.hasNext()) {
            BaseFinderFeed baseFinderFeedP = dl2.t.f214868a.p((FinderItem) it.next());
            int i18 = finderMemberFeedLoader.f101650h;
            if (i18 == 0) {
                baseFinderFeedP.getUdfKv().put("tab_seat", "\u89c6\u9891");
            } else if (i18 == 1) {
                baseFinderFeedP.getUdfKv().put("tab_seat", "\u76f4\u64ad\u56de\u653e");
            }
            arrayList.add(baseFinderFeedP);
        }
        r4Var.setIncrementList(arrayList);
        if (oVar.f446432p != 2) {
            List incrementList = r4Var.getIncrementList();
            if (!(incrementList instanceof List)) {
                incrementList = null;
            }
            if (incrementList != null) {
                dl2.t.f214868a.m(incrementList, 73728, "", true);
            }
        }
        LinkedList<Long> preload_object_list = fn0Var.f399220g;
        kotlin.jvm.internal.o.f(preload_object_list, "preload_object_list");
        for (Long l16 : preload_object_list) {
            LinkedList object2 = fn0Var.f399217d;
            kotlin.jvm.internal.o.f(object2, "object");
            Iterator it5 = object2.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next = null;
                    break;
                }
                next = it5.next();
                if (l16 != null && ((FinderObject) next).getId() == l16.longValue()) {
                    break;
                }
            }
            FinderObject finderObject = (FinderObject) next;
            if (finderObject != null) {
                ((com.tencent.mm.plugin.finder.service.m2) ((pp2.d6) bv4.n0.c(pp2.d6.class))).da(finderObject, 204, 1);
            }
        }
        pa paVar = (pa) bv4.n0.c(pa.class);
        String str2 = finderMemberFeedLoader.f101647e;
        String strF = np2.c.f(finderMemberFeedLoader.getContextObj());
        LinkedList object3 = fn0Var.f399217d;
        kotlin.jvm.internal.o.f(object3, "object");
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(object3, 10));
        Iterator it6 = object3.iterator();
        while (it6.hasNext()) {
            arrayList2.add(Long.valueOf(((FinderObject) it6.next()).getId()));
        }
        ((dz0.d2) paVar).Vc(str2, strF, arrayList2);
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("incrementList size: ");
        List incrementList2 = r4Var.getIncrementList();
        sb6.append(incrementList2 != null ? Integer.valueOf(incrementList2.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
        r4Var.setPullType(oVar.f446432p);
        r4Var.setLastBuffer(fn0Var.f399218e);
        r4Var.setHasMore(z16);
        return r4Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        FinderMemberFeedLoader finderMemberFeedLoader = this.f102483d;
        return new zo.o(finderMemberFeedLoader.getContextObj(), finderMemberFeedLoader.f101647e, finderMemberFeedLoader.f101648f, finderMemberFeedLoader.getLastBuffer(), finderMemberFeedLoader.f101650h, 2);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        FinderMemberFeedLoader finderMemberFeedLoader = this.f102483d;
        return new zo.o(finderMemberFeedLoader.getContextObj(), finderMemberFeedLoader.f101647e, finderMemberFeedLoader.f101648f, null, finderMemberFeedLoader.f101650h, 0);
    }

    public final List mergeLocalData(List list, String str, int i16, int i17) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (!(str.length() == 0)) {
            FinderMemberFeedLoader finderMemberFeedLoader = this.f102483d;
            al2 contextObj = finderMemberFeedLoader.getContextObj();
            if (kotlin.jvm.internal.o.b(str, contextObj != null ? contextObj.getString(18) : null)) {
                com.tencent.mm.plugin.finder.feed.model.internal.p0.Companion.getClass();
                if (com.tencent.mm.plugin.finder.feed.model.internal.p0.DEBUG) {
                    j42.d0.a(list, "nowList");
                }
                com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "mergeLocalData start " + i16 + " end " + i17, null);
                LinkedList linkedList = new LinkedList();
                LinkedList linkedListH = dl2.t.f214868a.h(str, i16, i17);
                ArrayList<FinderItem> arrayList = new ArrayList();
                for (Object obj : linkedListH) {
                    FinderItem finderItem = (FinderItem) obj;
                    if (finderItem.getFinderObject().getObjectType() != 2 && finderItem.isMemberFeed() && (finderMemberFeedLoader.supportMemberFeedType() & finderItem.getLocalMemberFeedType()) > 0 && !finderItem.isNewLifeConnectFeed()) {
                        arrayList.add(obj);
                    }
                }
                linkedList.addAll(list);
                ah0.v.a0(arrayList, new s4(list));
                linkedList.addAll(0, arrayList);
                com.tencent.mm.plugin.finder.feed.model.internal.p0.Companion.getClass();
                if (com.tencent.mm.plugin.finder.feed.model.internal.p0.DEBUG) {
                    j42.d0.a(linkedList, "newList");
                }
                com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "dblist size:" + arrayList.size(), null);
                for (FinderItem finderItem2 : arrayList) {
                    com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "dblist item, localId:" + finderItem2.getLocalId() + ", id:" + finderItem2.getId(), null);
                }
                return linkedList;
            }
        }
        return list;
    }
}
