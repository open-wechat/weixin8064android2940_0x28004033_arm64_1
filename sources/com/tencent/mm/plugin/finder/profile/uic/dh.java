package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import java.util.LinkedList;
import wq4.eq0;

/* loaded from: classes2.dex */
public final class dh implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f116706d;

    public dh(FinderProfileTabUIC finderProfileTabUIC) {
        this.f116706d = finderProfileTabUIC;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.network.v0 reqResp;
        tq4.pg respObj;
        com.tencent.mm.network.v0 reqResp2;
        tq4.pg respObj2;
        com.tencent.mm.network.v0 reqResp3;
        tq4.og reqObj;
        FinderProfileTabUIC finderProfileTabUIC = this.f116706d;
        Activity context = finderProfileTabUIC.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        n2 n2Var = (n2) zVar.a((AppCompatActivity) context).e(n2.class);
        if (n2Var != null) {
            n2Var.D3(8460, i17, new qp2.g((n1Var == null || (reqResp3 = n1Var.getReqResp()) == null || (reqObj = reqResp3.getReqObj()) == null) ? null : Integer.valueOf((int) reqObj.getBufferSize()), (n1Var == null || (reqResp2 = n1Var.getReqResp()) == null || (respObj2 = reqResp2.getRespObj()) == null) ? null : Integer.valueOf((int) respObj2.getBufferSize()), (n1Var == null || (reqResp = n1Var.getReqResp()) == null || (respObj = reqResp.getRespObj()) == null) ? null : respObj.getProfile()));
        }
        rg0.j1.d().s(8460, this);
        if (n1Var instanceof g32.n6) {
            g32.n6 n6Var = (g32.n6) n1Var;
            if (kotlin.jvm.internal.o.b(n6Var.f235597g, finderProfileTabUIC.t4()) && i16 == 0 && i17 == 0) {
                if (n6Var.U() && ((!n6Var.O() && !n6Var.P()) || !((Boolean) ((oh5.n) finderProfileTabUIC.f116542w).getValue()).booleanValue())) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", "checkTingAudioTab onSceneEnd: remove ting audio tab items  empty", null);
                    ah0.v.V(new ph(finderProfileTabUIC, false));
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", "checkTingAudioTab onSceneEnd: add ting audio tab items not empty, isAudioEmpty=" + n6Var.U(), null);
                com.tencent.mm.plugin.finder.feed.model.e7 e7Var = new com.tencent.mm.plugin.finder.feed.model.e7(i16, i17, str);
                LinkedList linkedList = new LinkedList();
                linkedList.addAll(n6Var.Q());
                e7Var.setIncrementList(linkedList);
                e7Var.setPullType(n6Var.f235600m);
                e7Var.setHasMore(n6Var.T());
                com.tencent.mm.protobuf.f fVar = n6Var.f235599i.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderAudioUserPageResponse");
                e7Var.setLastBuffer(((eq0) fVar).f398387g);
                ah0.v.V(new jg(finderProfileTabUIC, n6Var, e7Var));
            }
        }
    }
}
