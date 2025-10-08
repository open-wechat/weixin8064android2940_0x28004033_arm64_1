package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.LinkedList;
import java.util.List;
import wq4.gn1;
import wq4.x05;
import wq4.yy3;

/* loaded from: classes.dex */
public final class t3 extends com.tencent.mm.plugin.finder.feed.model.internal.y {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveLotteryHistoryLoader f102482d;

    public t3(FinderLiveLotteryHistoryLoader finderLiveLotteryHistoryLoader) {
        this.f102482d = finderLiveLotteryHistoryLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "onSceneEnd: errType " + i16 + ", errCode " + i17 + " errMsg " + str, null);
        u3 u3Var = new u3(i16, i17, str);
        if ((scene instanceof rb2.s2) && i16 == 0 && i17 == 0) {
            u3Var = new u3(i16, i17, str);
            rb2.s2 s2Var = (rb2.s2) scene;
            com.tencent.mm.modelbase.o oVar = s2Var.f344050g;
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveGetPrizeHistoryResponse");
            u3Var.setLastBuffer(((gn1) fVar).getByteString(3));
            com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveGetPrizeHistoryResponse");
            u3Var.setHasMore(((gn1) fVar2).getInteger(4) == 1);
            if (this.f102482d.f101624i == 2) {
                com.tencent.mm.protobuf.f fVar3 = oVar.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar3, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveGetPrizeHistoryResponse");
                LinkedList<x05> list = ((gn1) fVar3).getList(1);
                LinkedList linkedList = new LinkedList();
                kotlin.jvm.internal.o.d(list);
                for (x05 x05Var : list) {
                    kotlin.jvm.internal.o.d(x05Var);
                    linkedList.add(new sf2.v2(x05Var));
                }
                u3Var.setIncrementList(linkedList);
            } else {
                com.tencent.mm.protobuf.f fVar4 = oVar.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar4, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveGetPrizeHistoryResponse");
                LinkedList<yy3> list2 = ((gn1) fVar4).getList(2);
                LinkedList linkedList2 = new LinkedList();
                kotlin.jvm.internal.o.d(list2);
                for (yy3 yy3Var : list2) {
                    kotlin.jvm.internal.o.d(yy3Var);
                    linkedList2.add(new sf2.w2(yy3Var));
                    LinkedList<x05> list3 = yy3Var.getList(1);
                    if (list3 != null) {
                        for (x05 x05Var2 : list3) {
                            kotlin.jvm.internal.o.d(x05Var2);
                            linkedList2.add(new sf2.v2(x05Var2));
                        }
                    }
                }
                u3Var.setIncrementList(linkedList2);
            }
            u3Var.setPullType(s2Var.f344052i);
        }
        return u3Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genLoadMoreNetScene() {
        FinderLiveLotteryHistoryLoader finderLiveLotteryHistoryLoader = this.f102482d;
        rb2.s2 s2Var = new rb2.s2(finderLiveLotteryHistoryLoader.f101619d, finderLiveLotteryHistoryLoader.f101620e, finderLiveLotteryHistoryLoader.f101621f, finderLiveLotteryHistoryLoader.f101622g, finderLiveLotteryHistoryLoader.getLastBuffer());
        s2Var.f344052i = 2;
        return s2Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genRefreshNetScene() {
        FinderLiveLotteryHistoryLoader finderLiveLotteryHistoryLoader = this.f102482d;
        rb2.s2 s2Var = new rb2.s2(finderLiveLotteryHistoryLoader.f101619d, finderLiveLotteryHistoryLoader.f101620e, finderLiveLotteryHistoryLoader.f101621f, finderLiveLotteryHistoryLoader.f101622g, finderLiveLotteryHistoryLoader.getLastBuffer());
        s2Var.f344052i = 0;
        return s2Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public List getCmdIds() {
        return ph5.b0.c(22440);
    }
}
