package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import java.util.LinkedList;
import wq4.gz5;
import wq4.pt5;
import wq4.za2;

/* loaded from: classes2.dex */
public final class gh implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f116824d;

    public gh(FinderProfileTabUIC finderProfileTabUIC) {
        this.f116824d = finderProfileTabUIC;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        pt5 pt5Var;
        LinkedList linkedList;
        com.tencent.mm.network.v0 reqResp;
        tq4.pg respObj;
        com.tencent.mm.network.v0 reqResp2;
        tq4.pg respObj2;
        com.tencent.mm.network.v0 reqResp3;
        tq4.og reqObj;
        FinderProfileTabUIC finderProfileTabUIC = this.f116824d;
        Activity context = finderProfileTabUIC.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        n2 n2Var = (n2) zVar.a((AppCompatActivity) context).e(n2.class);
        com.tencent.mm.protobuf.g gVar = null;
        if (n2Var != null) {
            n2Var.D3(11732, i17, new qp2.g((n1Var == null || (reqResp3 = n1Var.getReqResp()) == null || (reqObj = reqResp3.getReqObj()) == null) ? null : Integer.valueOf((int) reqObj.getBufferSize()), (n1Var == null || (reqResp2 = n1Var.getReqResp()) == null || (respObj2 = reqResp2.getRespObj()) == null) ? null : Integer.valueOf((int) respObj2.getBufferSize()), (n1Var == null || (reqResp = n1Var.getReqResp()) == null || (respObj = reqResp.getRespObj()) == null) ? null : respObj.getProfile()));
        }
        rg0.j1.d().s(11732, this);
        if (n1Var instanceof g32.o6) {
            g32.o6 o6Var = (g32.o6) n1Var;
            if (kotlin.jvm.internal.o.b(o6Var.f235621g, finderProfileTabUIC.t4()) && i16 == 0 && i17 == 0) {
                com.tencent.mm.modelbase.o oVar = o6Var.f235623i;
                com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderMusicAlbumUserPageResponse");
                gz5 gz5Var = ((za2) fVar).f415886h;
                if ((gz5Var == null || (linkedList = gz5Var.f400424e) == null) ? true : linkedList.isEmpty()) {
                    ah0.v.V(new rh(finderProfileTabUIC, false));
                    return;
                }
                com.tencent.mm.plugin.finder.feed.model.j7 j7Var = new com.tencent.mm.plugin.finder.feed.model.j7(i16, i17, str);
                LinkedList linkedList2 = new LinkedList();
                linkedList2.addAll(o6Var.O());
                j7Var.setIncrementList(linkedList2);
                j7Var.setPullType(o6Var.f235624m);
                j7Var.setHasMore(o6Var.P());
                com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderMusicAlbumUserPageResponse");
                gz5 gz5Var2 = ((za2) fVar2).f415886h;
                if (gz5Var2 != null && (pt5Var = gz5Var2.f400423d) != null) {
                    gVar = pt5Var.f407634e;
                }
                j7Var.setLastBuffer(gVar);
                finderProfileTabUIC.w4(6, new FinderProfileTingSongListFragment(o6Var, j7Var));
            }
        }
    }
}
