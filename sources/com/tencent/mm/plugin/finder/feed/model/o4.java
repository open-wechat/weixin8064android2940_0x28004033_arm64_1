package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.pn0;

/* loaded from: classes2.dex */
public final class o4 extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMemberAllFeedLoader f102374d;

    public o4(FinderMemberAllFeedLoader finderMemberAllFeedLoader) {
        this.f102374d = finderMemberAllFeedLoader;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List b(java.util.List r11, int r12, int r13) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.o4.b(java.util.List, int, int):java.util.List");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse callInit() {
        m4 m4Var = new m4(0, 0, "");
        List listB = b(new ArrayList(), 0, Integer.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(dl2.t.f214868a.p((FinderItem) it.next()));
        }
        if (this.f102374d.f101643g) {
            arrayList.add(0, new kf2.d());
        }
        m4Var.setIncrementList(arrayList);
        return m4Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        List listJ;
        if (!(iVar instanceof zo.q) || !(fVar instanceof pn0)) {
            return null;
        }
        boolean z16 = (i16 == 0 && i17 == 0 && ((pn0) fVar).f407527f != 1) ? false : true;
        m4 m4Var = new m4(i16, i17, str);
        pn0 pn0Var = (pn0) fVar;
        LinkedList linkedList = pn0Var.f407525d;
        boolean z17 = linkedList == null || linkedList.isEmpty();
        FinderMemberAllFeedLoader finderMemberAllFeedLoader = this.f102374d;
        if (z17) {
            listJ = ph5.p0.f327427d;
        } else {
            dl2.s sVar = dl2.t.f214868a;
            LinkedList object = pn0Var.f407525d;
            kotlin.jvm.internal.o.f(object, "object");
            listJ = sVar.j(object, 73728, finderMemberAllFeedLoader.getContextObj());
        }
        zo.q qVar = (zo.q) iVar;
        int i18 = qVar.f446443o;
        if ((i18 == 0 || i18 == 2) && listJ.isEmpty()) {
            z16 = false;
        }
        if (qVar.f446443o == 0) {
            if (!(listJ.isEmpty())) {
                listJ = b(listJ, 0, Integer.MAX_VALUE);
            }
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(listJ, 10));
        Iterator it = listJ.iterator();
        while (it.hasNext()) {
            arrayList.add(dl2.t.f214868a.p((FinderItem) it.next()));
        }
        List listT0 = ph5.n0.T0(arrayList);
        if (finderMemberAllFeedLoader.f101643g && qVar.f446443o == 0) {
            ((ArrayList) listT0).add(0, new kf2.d());
        }
        m4Var.setIncrementList(listT0);
        if (qVar.f446443o != 2) {
            List incrementList = m4Var.getIncrementList();
            if (!(incrementList instanceof List)) {
                incrementList = null;
            }
            if (incrementList != null) {
                dl2.t.f214868a.m(incrementList, 73728, "", true);
            }
        }
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("incrementList size: ");
        List incrementList2 = m4Var.getIncrementList();
        sb6.append(incrementList2 != null ? Integer.valueOf(incrementList2.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
        m4Var.setPullType(qVar.f446443o);
        com.tencent.mm.protobuf.g gVar = pn0Var.f407526e;
        if (gVar != null) {
            byte[] bArrG = gVar.g();
            m4Var.setLastBuffer(new com.tencent.mm.protobuf.g(bArrG, 0, bArrG.length));
        }
        m4Var.setHasMore(z16);
        return m4Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        FinderMemberAllFeedLoader finderMemberAllFeedLoader = this.f102374d;
        return new zo.q(finderMemberAllFeedLoader.getContextObj(), finderMemberAllFeedLoader.f101640d, finderMemberAllFeedLoader.getLastBuffer(), finderMemberAllFeedLoader.f101642f, 2);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        FinderMemberAllFeedLoader finderMemberAllFeedLoader = this.f102374d;
        return new zo.q(finderMemberAllFeedLoader.getContextObj(), finderMemberAllFeedLoader.f101640d, null, finderMemberAllFeedLoader.f101642f, 0);
    }
}
