package com.tencent.mm.plugin.finder.feed.model;

import android.content.Context;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.as1;
import wq4.mm1;
import wq4.qr1;
import wq4.tr1;

/* loaded from: classes.dex */
public final class w3 extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveLotteryListLoader f102548d;

    public w3(FinderLiveLotteryListLoader finderLiveLotteryListLoader) {
        this.f102548d = finderLiveLotteryListLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "onSceneEnd: errType " + i16 + ", errCode " + i17 + " errMsg " + str, null);
        x3 x3Var = new x3(i16, i17, str, null, false, null, null, 0, 248, null);
        if (!(fVar instanceof mm1) || i16 != 0 || i17 != 0) {
            return x3Var;
        }
        mm1 mm1Var = (mm1) fVar;
        x3 x3Var2 = new x3(i16, i17, str, (tr1) mm1Var.getCustom(1), mm1Var.getInteger(6) == 0, null, null, 0, 224, null);
        x3Var2.setLastBuffer(mm1Var.getByteString(2));
        x3Var2.setHasMore(mm1Var.getInteger(3) == 1);
        as1 as1Var = (as1) mm1Var.getCustom(4);
        LinkedList<qr1> list = as1Var != null ? as1Var.getList(0) : null;
        if (list == null) {
            list = new LinkedList();
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (qr1 qr1Var : list) {
            kotlin.jvm.internal.o.d(qr1Var);
            arrayList.add(new sf2.y2(qr1Var));
        }
        x3Var2.setIncrementList(arrayList);
        rb2.s0 s0Var = iVar instanceof rb2.s0 ? (rb2.s0) iVar : null;
        x3Var2.setPullType(s0Var != null ? s0Var.f344049w : 0);
        x3Var2.f102583c = mm1Var.getString(7);
        x3Var2.f102584d = mm1Var.getString(9);
        x3Var2.f102585e = mm1Var.getInteger(8);
        return x3Var2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        FinderLiveLotteryListLoader finderLiveLotteryListLoader = this.f102548d;
        int i16 = finderLiveLotteryListLoader.f101629h;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        rb2.s0 s0Var = new rb2.s0(i16, np2.c.e(context), finderLiveLotteryListLoader.f101626e, finderLiveLotteryListLoader.f101627f, null, finderLiveLotteryListLoader.f101628g, finderLiveLotteryListLoader.f101625d, finderLiveLotteryListLoader.getLastBuffer(), null);
        s0Var.f344049w = 2;
        return s0Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        FinderLiveLotteryListLoader finderLiveLotteryListLoader = this.f102548d;
        int i16 = finderLiveLotteryListLoader.f101629h;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        rb2.s0 s0Var = new rb2.s0(i16, np2.c.e(context), finderLiveLotteryListLoader.f101626e, finderLiveLotteryListLoader.f101627f, null, finderLiveLotteryListLoader.f101628g, finderLiveLotteryListLoader.f101625d, finderLiveLotteryListLoader.getLastBuffer(), null);
        s0Var.f344049w = 0;
        return s0Var;
    }
}
