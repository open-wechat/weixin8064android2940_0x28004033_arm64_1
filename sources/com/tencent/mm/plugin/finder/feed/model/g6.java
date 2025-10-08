package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.e30;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.a31;

/* loaded from: classes2.dex */
public final class g6 extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileDraftLoader f102018d;

    public g6(FinderProfileDraftLoader finderProfileDraftLoader) {
        this.f102018d = finderProfileDraftLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse callInit() {
        ArrayList arrayList = new ArrayList();
        FinderProfileDraftLoader finderProfileDraftLoader = this.f102018d;
        String str = finderProfileDraftLoader.f101704d;
        if (str == null) {
            str = "";
        }
        ArrayList arrayListC = FinderProfileDraftLoader.c(finderProfileDraftLoader, arrayList, str);
        com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "callInit size:" + arrayListC.size(), null);
        f6 f6Var = new f6(0, 0, "", false, 8, null);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayListC.iterator();
        while (it.hasNext()) {
            arrayList2.add(new sf2.k0((e30) it.next()));
        }
        f6Var.setIncrementList(arrayList2);
        f6Var.setLastBuffer(null);
        f6Var.setHasMore(true);
        return f6Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        ArrayList arrayListD;
        if (!(iVar instanceof zo.w) || !(fVar instanceof a31)) {
            return null;
        }
        boolean z16 = false;
        boolean z17 = (i16 == 0 && i17 == 0 && ((a31) fVar).f394411f == 0) ? false : true;
        f6 f6Var = new f6(i16, i17, str, false, 8, null);
        a31 a31Var = (a31) fVar;
        f6Var.setHasMore(a31Var.f394411f == 1);
        f6Var.setLastBuffer(a31Var.f394410e);
        zo.w wVar = (zo.w) iVar;
        f6Var.setPullType(wVar.f446448o);
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f119193r).getValue()).p()).intValue() == 0) {
            f6Var.setHasMore(false);
            arrayListD = new ArrayList();
        } else {
            dl2.n nVar = dl2.n.f214857a;
            LinkedList object = a31Var.f394409d;
            kotlin.jvm.internal.o.f(object, "object");
            arrayListD = nVar.d(object);
            z16 = z17;
        }
        int i18 = wVar.f446448o;
        FinderProfileDraftLoader finderProfileDraftLoader = this.f102018d;
        if (i18 == 1) {
            String str2 = finderProfileDraftLoader.f101704d;
            if (str2 == null) {
                str2 = "";
            }
            arrayListD = FinderProfileDraftLoader.c(finderProfileDraftLoader, arrayListD, str2);
        }
        FinderProfileDraftLoader.d(finderProfileDraftLoader, z16, arrayListD);
        ArrayList arrayList = new ArrayList(ph5.d0.q(arrayListD, 10));
        Iterator it = arrayListD.iterator();
        while (it.hasNext()) {
            arrayList.add(new sf2.k0((e30) it.next()));
        }
        f6Var.setIncrementList(arrayList);
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("response.incrementList size:");
        List incrementList = f6Var.getIncrementList();
        sb6.append(incrementList != null ? Integer.valueOf(incrementList.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        FinderProfileDraftLoader finderProfileDraftLoader = this.f102018d;
        if (kotlin.jvm.internal.o.b(np2.c.f(finderProfileDraftLoader.getContextObj()), finderProfileDraftLoader.f101704d)) {
            return new zo.w(finderProfileDraftLoader.f101704d, finderProfileDraftLoader.getLastBuffer(), 2, finderProfileDraftLoader.getContextObj());
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        FinderProfileDraftLoader finderProfileDraftLoader = this.f102018d;
        if (kotlin.jvm.internal.o.b(np2.c.f(finderProfileDraftLoader.getContextObj()), finderProfileDraftLoader.f101704d)) {
            return new zo.w(finderProfileDraftLoader.f101704d, null, 1, finderProfileDraftLoader.getContextObj());
        }
        return null;
    }
}
