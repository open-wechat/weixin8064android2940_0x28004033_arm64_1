package cj2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import sf2.j5;
import to2.w1;

/* loaded from: classes2.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f24085d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f24086e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(i1 i1Var, LinkedList linkedList) {
        super(0);
        this.f24085d = i1Var;
        this.f24086e = linkedList;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        oh5.f0 f0Var;
        i1 i1Var = this.f24085d;
        i1Var.getClass();
        boolean zM1 = a20.f118939a.m1();
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (!zM1 || (i16 = i1Var.f24094a) != 4) {
            return f0Var2;
        }
        d05.u uVar = d05.u.f207372a;
        androidx.lifecycle.c1 c1VarA = uVar.e(w6.class).a(w1.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        y0 y0Var = new y0((w1) c1VarA, i1Var);
        LinkedList linkedList = this.f24086e;
        ah0.v.c0(linkedList, y0Var);
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            FinderObject finderObject = (FinderObject) next;
            oh5.f0 f0Var3 = f0Var2;
            if (!cl2.k.f24702a.i(i16, finderObject.getId()) && FinderItem.Companion.a(finderObject, 0).isSupportCache()) {
                arrayList.add(next);
            }
            f0Var2 = f0Var3;
        }
        oh5.f0 f0Var4 = f0Var2;
        boolean zIsEmpty = arrayList.isEmpty();
        String str = i1Var.f24096c;
        if (zIsEmpty) {
            m2.j(str, "refreshFirstPage: valid feed is empty, origin size=" + linkedList.size(), null);
            return f0Var4;
        }
        FinderObject finderObject2 = (FinderObject) ph5.n0.X(arrayList);
        if (finderObject2 != null) {
            BaseFinderFeed baseFinderFeedP = dl2.t.f214868a.p(FinderItem.Companion.a(finderObject2, 0));
            baseFinderFeedP.I1(true);
            List list = ((to2.l0) uVar.e(w6.class).a(to2.l0.class)).A3(4).f366220c;
            if (list.size() > 0) {
                Iterator it5 = list.iterator();
                int i17 = 0;
                while (true) {
                    if (!it5.hasNext()) {
                        i17 = -1;
                        break;
                    }
                    j5 j5Var = (j5) it5.next();
                    BaseFinderFeed baseFinderFeed = j5Var instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var : null;
                    if (baseFinderFeed != null && baseFinderFeed.getIsUnReadCacheFeed()) {
                        break;
                    }
                    i17++;
                }
                if (i17 >= 0) {
                    list.remove(i17);
                    list.add(i17, baseFinderFeedP);
                    m2.j(str, "refreshFirstPage: insert to cache, index=" + i17 + ", feedId=" + ah0.v.t(finderObject2.getId()), null);
                } else {
                    list.add(baseFinderFeedP);
                    m2.j(str, "refreshFirstPage: insert to cache tail, feedId=".concat(ah0.v.t(finderObject2.getId())), null);
                }
            }
            int iD = j42.y.d(4);
            int iA = j42.y.a(iD);
            LinkedList linkedList2 = new LinkedList();
            linkedList2.addAll(cl2.d0.i(cl2.e0.f24667a, iA, null, 2, null));
            if (linkedList2.isEmpty()) {
                linkedList2.add(baseFinderFeedP);
            } else {
                if (linkedList2.size() > 1) {
                    linkedList2.remove(1);
                }
                linkedList2.add(1, baseFinderFeedP);
            }
            LinkedList linkedList3 = new LinkedList();
            linkedList3.addAll(baseFinderFeedP.getFeedObject().getMediaList());
            oh5.l lVar = new oh5.l(baseFinderFeedP, ph5.n0.T0(linkedList3));
            LinkedList linkedList4 = new LinkedList();
            linkedList4.add(lVar);
            ((ej2.b0) ((oh5.n) i1Var.f24109p).getValue()).f(new s64.b(1, -1, j42.y.b(i16), 2, 0L, null, 0, 112, null), FeedData.Companion.b(baseFinderFeedP.getFeedObject()), ph5.n0.T0(linkedList4), 1000);
            dl2.t.f214868a.m(linkedList2, iD, "", true);
            m2.j(str, "refreshFirstPage: store unread feed, id=".concat(ah0.v.t(finderObject2.getId())), null);
            f0Var = f0Var4;
        } else {
            f0Var = null;
        }
        if (f0Var != null) {
            return f0Var4;
        }
        m2.e(str, "refreshFirstPage: error, feed is null, size=" + arrayList.size(), null);
        return f0Var4;
    }
}
