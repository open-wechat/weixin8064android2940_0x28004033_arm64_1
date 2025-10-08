package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import tq4.og;
import tq4.pg;
import wq4.cu2;
import wq4.gz0;
import wq4.hu;

/* loaded from: classes2.dex */
public final class a7 extends com.tencent.mm.plugin.finder.feed.model.internal.y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileShopLoader f101830d;

    public a7(FinderProfileShopLoader finderProfileShopLoader) {
        this.f101830d = finderProfileShopLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse callInit() {
        b7 b7Var = new b7(0, 0, "");
        this.f101830d.getClass();
        b7Var.setIncrementList(null);
        b7Var.setLastBuffer(null);
        return b7Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 scene) {
        pg respObj;
        pg respObj2;
        og reqObj;
        kotlin.jvm.internal.o.g(scene, "scene");
        hu profile = null;
        if (!(scene instanceof g32.t5)) {
            return null;
        }
        b7 b7Var = new b7(i16, i17, str);
        g32.t5 t5Var = (g32.t5) scene;
        com.tencent.mm.modelbase.o oVar = t5Var.f235730h;
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetAllWindowProductsResponse");
        b7Var.setHasMore(((gz0) fVar).getInteger(3) == 1);
        com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetAllWindowProductsResponse");
        LinkedList list = ((gz0) fVar2).getList(1);
        kotlin.jvm.internal.o.f(list, "getProducts(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new sf2.b5((cu2) it.next()));
        }
        b7Var.setIncrementList(arrayList);
        com.tencent.mm.protobuf.f fVar3 = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar3, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetAllWindowProductsResponse");
        b7Var.setLastBuffer(((gz0) fVar3).getByteString(2));
        b7Var.setPullType(t5Var.f235729g);
        com.tencent.mm.protobuf.f fVar4 = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar4, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetAllWindowProductsResponse");
        b7Var.f101859a = ((gz0) fVar4).getInteger(4);
        com.tencent.mm.network.v0 reqResp = t5Var.getReqResp();
        Integer numValueOf = (reqResp == null || (reqObj = reqResp.getReqObj()) == null) ? null : Integer.valueOf((int) reqObj.getBufferSize());
        com.tencent.mm.network.v0 reqResp2 = t5Var.getReqResp();
        Integer numValueOf2 = (reqResp2 == null || (respObj2 = reqResp2.getRespObj()) == null) ? null : Integer.valueOf((int) respObj2.getBufferSize());
        com.tencent.mm.network.v0 reqResp3 = t5Var.getReqResp();
        if (reqResp3 != null && (respObj = reqResp3.getRespObj()) != null) {
            profile = respObj.getProfile();
        }
        b7Var.setCgiProfile(new qp2.g(numValueOf, numValueOf2, profile));
        return b7Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genLoadMoreNetScene() {
        FinderProfileShopLoader finderProfileShopLoader = this.f101830d;
        g32.t5 t5Var = new g32.t5(finderProfileShopLoader.f101737d, finderProfileShopLoader.f101738e, finderProfileShopLoader.f101739f, finderProfileShopLoader.f101740g, finderProfileShopLoader.getLastBuffer(), finderProfileShopLoader.getContextObj());
        t5Var.f235729g = 2;
        return t5Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genRefreshNetScene() {
        FinderProfileShopLoader finderProfileShopLoader = this.f101830d;
        g32.t5 t5Var = new g32.t5(finderProfileShopLoader.f101737d, finderProfileShopLoader.f101738e, finderProfileShopLoader.f101739f, finderProfileShopLoader.f101740g, null, finderProfileShopLoader.getContextObj());
        t5Var.f235729g = 0;
        return t5Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public List getCmdIds() {
        return ph5.b0.c(5244);
    }
}
