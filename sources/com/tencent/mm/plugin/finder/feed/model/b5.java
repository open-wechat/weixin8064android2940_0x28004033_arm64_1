package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.h82;
import wq4.i82;

/* loaded from: classes2.dex */
public final class b5 extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMemberQAFeedLoader f101857d;

    public b5(FinderMemberQAFeedLoader finderMemberQAFeedLoader) {
        this.f101857d = finderMemberQAFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse callInit() {
        c5 c5Var = new c5(0, 0, "");
        ArrayList arrayList = new ArrayList();
        FinderMemberQAFeedLoader finderMemberQAFeedLoader = this.f101857d;
        List listMergeLocalData = mergeLocalData(arrayList, finderMemberQAFeedLoader.f101652d, 0, Integer.MAX_VALUE);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listMergeLocalData.iterator();
        while (it.hasNext()) {
            arrayList2.add(dl2.t.f214868a.p((FinderItem) it.next()));
        }
        if (finderMemberQAFeedLoader.f101656h) {
            arrayList2.add(0, new kf2.d());
        }
        c5Var.setIncrementList(arrayList2);
        return c5Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        boolean z16;
        String str2;
        if (!(iVar instanceof zo.g0) || !(fVar instanceof h82)) {
            return null;
        }
        if (i16 == 0 && i17 == 0) {
            i82 i82Var = ((h82) fVar).f400607d;
            z16 = i82Var != null ? i82Var.f401403e : false;
        } else {
            z16 = true;
        }
        c5 c5Var = new c5(i16, i17, str);
        h82 h82Var = (h82) fVar;
        LinkedList<FinderObject> objects = h82Var.f400608e;
        kotlin.jvm.internal.o.f(objects, "objects");
        List arrayList = new ArrayList(ph5.d0.q(objects, 10));
        for (FinderObject finderObject : objects) {
            o30 o30Var = FinderItem.Companion;
            kotlin.jvm.internal.o.d(finderObject);
            arrayList.add(o30Var.a(finderObject, 73728));
        }
        zo.g0 g0Var = (zo.g0) iVar;
        int i18 = g0Var.f446422o;
        FinderMemberQAFeedLoader finderMemberQAFeedLoader = this.f101857d;
        if (i18 == 0) {
            arrayList = mergeLocalData(arrayList, finderMemberQAFeedLoader.f101653e, 0, Integer.MAX_VALUE);
        }
        int i19 = g0Var.f446422o;
        if ((i19 == 0 || i19 == 2) && arrayList.isEmpty()) {
            z16 = false;
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(dl2.t.f214868a.p((FinderItem) it.next()));
        }
        List listT0 = ph5.n0.T0(arrayList2);
        if (finderMemberQAFeedLoader.f101656h && g0Var.f446422o == 0) {
            ((ArrayList) listT0).add(0, new kf2.d());
        }
        c5Var.setIncrementList(listT0);
        dl2.s sVar = dl2.t.f214868a;
        LinkedList objects2 = h82Var.f400608e;
        kotlin.jvm.internal.o.f(objects2, "objects");
        sVar.j(objects2, 73728, finderMemberQAFeedLoader.getContextObj());
        if (g0Var.f446422o != 2) {
            List incrementList = c5Var.getIncrementList();
            kotlin.jvm.internal.o.e(incrementList, "null cannot be cast to non-null type kotlin.collections.List<com.tencent.mm.plugin.finder.model.BaseFinderFeed>");
            sVar.m(incrementList, 73728, "", true);
        }
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("incrementList size: ");
        List incrementList2 = c5Var.getIncrementList();
        sb6.append(incrementList2 != null ? Integer.valueOf(incrementList2.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
        c5Var.setPullType(g0Var.f446422o);
        i82 i82Var2 = h82Var.f400607d;
        if (i82Var2 != null && (str2 = i82Var2.f401402d) != null) {
            byte[] bytes = str2.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            c5Var.setLastBuffer(new com.tencent.mm.protobuf.g(bytes, 0, bytes.length));
        }
        c5Var.setHasMore(z16);
        return c5Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        byte[] bArr;
        FinderMemberQAFeedLoader finderMemberQAFeedLoader = this.f101857d;
        com.tencent.mm.protobuf.g lastBuffer = finderMemberQAFeedLoader.getLastBuffer();
        return new zo.g0(finderMemberQAFeedLoader.getContextObj(), finderMemberQAFeedLoader.f101652d, finderMemberQAFeedLoader.f101653e, (lastBuffer == null || (bArr = lastBuffer.f181696a) == null) ? null : new String(bArr, wk5.c.f393260a), finderMemberQAFeedLoader.f101654f, 0L, 2);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        FinderMemberQAFeedLoader finderMemberQAFeedLoader = this.f101857d;
        return new zo.g0(finderMemberQAFeedLoader.getContextObj(), finderMemberQAFeedLoader.f101652d, finderMemberQAFeedLoader.f101653e, null, finderMemberQAFeedLoader.f101654f, finderMemberQAFeedLoader.f101655g, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List mergeLocalData(java.util.List r10, java.lang.String r11, int r12, int r13) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.b5.mergeLocalData(java.util.List, java.lang.String, int, int):java.util.List");
    }
}
