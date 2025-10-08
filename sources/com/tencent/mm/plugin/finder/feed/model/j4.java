package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.l02;
import wq4.q21;

/* loaded from: classes2.dex */
public final class j4 extends com.tencent.mm.plugin.finder.feed.model.internal.y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveWecoinHotLoader f102224d;

    public j4(FinderLiveWecoinHotLoader finderLiveWecoinHotLoader) {
        this.f102224d = finderLiveWecoinHotLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 scene) {
        com.tencent.mm.modelbase.o oVar;
        FinderLiveWecoinHotLoader finderLiveWecoinHotLoader;
        kotlin.jvm.internal.o.g(scene, "scene");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveWecoinHotLoader", "onSceneEnd: errType " + i16 + ", errCode " + i17 + " errMsg " + str, null);
        k4 k4Var = new k4(i16, i17, str, new LinkedList(), 0L);
        if (!(scene instanceof rb2.r2) || i16 != 0 || i17 != 0) {
            return k4Var;
        }
        rb2.r2 r2Var = (rb2.r2) scene;
        Iterator it = r2Var.O().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            oVar = r2Var.f344045g;
            finderLiveWecoinHotLoader = this.f102224d;
            if (!zHasNext) {
                break;
            }
            l02 l02Var = (l02) it.next();
            AbstractCollection dataList = finderLiveWecoinHotLoader.getDataList();
            int size = r2Var.O().size();
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLiveRewardGainsResponse");
            dataList.add(new sf2.t2(size, ((q21) fVar).getLong(7), l02Var));
        }
        StringBuilder sb6 = new StringBuilder("onSceneEnd: getTotalHeat:");
        com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLiveRewardGainsResponse");
        sb6.append(((q21) fVar2).getLong(9));
        sb6.append(", ifUseNewHeat:");
        sb6.append(finderLiveWecoinHotLoader.f101638h);
        sb6.append(", getNewTotalWecoinHot:");
        com.tencent.mm.protobuf.f fVar3 = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar3, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLiveRewardGainsResponse");
        sb6.append(((q21) fVar3).getLong(8));
        sb6.append(",getTotalWecoinHot:");
        com.tencent.mm.protobuf.f fVar4 = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar4, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLiveRewardGainsResponse");
        sb6.append(((q21) fVar4).getLong(7));
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveWecoinHotLoader", sb6.toString(), null);
        if (finderLiveWecoinHotLoader.f101637g == 1) {
            LinkedList linkedListO = r2Var.O();
            com.tencent.mm.protobuf.f fVar5 = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar5, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLiveRewardGainsResponse");
            return new k4(i16, i17, str, linkedListO, ((q21) fVar5).getLong(8));
        }
        LinkedList linkedListO2 = r2Var.O();
        com.tencent.mm.protobuf.f fVar6 = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar6, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLiveRewardGainsResponse");
        return new k4(i16, i17, str, linkedListO2, ((q21) fVar6).getLong(9));
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genLoadMoreNetScene() {
        FinderLiveWecoinHotLoader finderLiveWecoinHotLoader = this.f102224d;
        return new rb2.r2(finderLiveWecoinHotLoader.f101634d, finderLiveWecoinHotLoader.f101635e, finderLiveWecoinHotLoader.f101636f, finderLiveWecoinHotLoader.getLastBuffer(), finderLiveWecoinHotLoader.f101637g);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genRefreshNetScene() {
        FinderLiveWecoinHotLoader finderLiveWecoinHotLoader = this.f102224d;
        return new rb2.r2(finderLiveWecoinHotLoader.f101634d, finderLiveWecoinHotLoader.f101635e, finderLiveWecoinHotLoader.f101636f, finderLiveWecoinHotLoader.getLastBuffer(), finderLiveWecoinHotLoader.f101637g);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public List getCmdIds() {
        return ph5.b0.c(4168);
    }
}
