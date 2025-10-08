package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.lr;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.ap2;
import wq4.p41;

/* loaded from: classes2.dex */
public class m1 extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedRelTimelineLoader f102299d;

    public m1(FinderFeedRelTimelineLoader finderFeedRelTimelineLoader) {
        this.f102299d = finderFeedRelTimelineLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse callInit() {
        n1 n1Var = new n1("", 0, 0, "");
        FinderFeedRelTimelineLoader finderFeedRelTimelineLoader = this.f102299d;
        s9 cache = finderFeedRelTimelineLoader.getCache();
        n1Var.setIncrementList(cache != null ? cache.f102466a : null);
        s9 cache2 = finderFeedRelTimelineLoader.getCache();
        n1Var.setLastBuffer(cache2 != null ? cache2.f102467b : null);
        n1Var.setHasMore(finderFeedRelTimelineLoader.f101554i);
        return n1Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        FinderFeedRelTimelineLoader finderFeedRelTimelineLoader = this.f102299d;
        finderFeedRelTimelineLoader.getClass();
        if (!(fVar instanceof p41) || !(iVar instanceof g32.n0)) {
            return null;
        }
        boolean z16 = (i16 == 0 && i17 == 0 && ((p41) fVar).getInteger(3) == 0) ? false : true;
        p41 p41Var = (p41) fVar;
        String string = p41Var.getString(6);
        if (string == null) {
            string = "";
        }
        n1 n1Var = new n1(string, i16, i17, str);
        LinkedList<FinderObject> list = p41Var.getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (FinderObject finderObject : list) {
            o30 o30Var = FinderItem.Companion;
            kotlin.jvm.internal.o.d(finderObject);
            arrayList.add(dl2.t.f214868a.p(o30Var.a(finderObject, 256)));
        }
        LinkedList linkedList = new LinkedList(arrayList);
        LinkedList list2 = p41Var.getList(8);
        kotlin.jvm.internal.o.f(list2, "getTxt_card(...)");
        ap2 ap2Var = (ap2) ph5.n0.X(list2);
        if (ap2Var != null) {
            String streamCardTitle = n1Var.f102330a;
            kotlin.jvm.internal.o.g(streamCardTitle, "streamCardTitle");
            linkedList.add(new lr(ap2Var));
        }
        n1Var.setIncrementList(linkedList);
        n1Var.f102332c.addAll(p41Var.getList(7));
        n1Var.f102331b = new LinkedList(p41Var.getList(1));
        n1Var.setPullType(((g32.n0) iVar).f235580y);
        n1Var.setLastBuffer(p41Var.getByteString(2));
        n1Var.setHasMore(z16);
        dl2.s sVar = dl2.t.f214868a;
        LinkedList list3 = p41Var.getList(1);
        kotlin.jvm.internal.o.f(list3, "getObject(...)");
        sVar.j(list3, 1, finderFeedRelTimelineLoader.getContextObj());
        return n1Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetch(Object obj, com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f102299d.getClass();
        super.fetch(obj, callback, z16);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        FinderFeedRelTimelineLoader finderFeedRelTimelineLoader = this.f102299d;
        g32.n0 n0Var = new g32.n0(finderFeedRelTimelineLoader.f101549d, finderFeedRelTimelineLoader.f101550e, finderFeedRelTimelineLoader.f101551f, finderFeedRelTimelineLoader.getLastBuffer(), finderFeedRelTimelineLoader.f101552g, finderFeedRelTimelineLoader.f101553h, null, null, null, null, finderFeedRelTimelineLoader.getContextObj(), finderFeedRelTimelineLoader.f101560r, finderFeedRelTimelineLoader.f101561s, 0, 0, null, null, null, null, 0, null, null, null, null, null, null, null, 134210496, null);
        n0Var.f235580y = 2;
        return n0Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        FinderFeedRelTimelineLoader finderFeedRelTimelineLoader = this.f102299d;
        g32.n0 n0Var = new g32.n0(finderFeedRelTimelineLoader.f101549d, finderFeedRelTimelineLoader.f101550e, finderFeedRelTimelineLoader.f101551f, finderFeedRelTimelineLoader.getLastBuffer(), finderFeedRelTimelineLoader.f101552g, finderFeedRelTimelineLoader.f101553h, null, null, null, null, finderFeedRelTimelineLoader.getContextObj(), finderFeedRelTimelineLoader.f101560r, finderFeedRelTimelineLoader.f101561s, 0, 0, null, null, null, null, 0, null, null, null, null, null, null, null, 134210496, null);
        n0Var.f235580y = 0;
        return n0Var;
    }
}
