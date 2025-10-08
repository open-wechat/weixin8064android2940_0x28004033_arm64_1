package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import wq4.hu;

/* loaded from: classes2.dex */
public final class eh implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f116735d;

    public eh(FinderProfileTabUIC finderProfileTabUIC) {
        this.f116735d = finderProfileTabUIC;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.network.v0 reqResp;
        tq4.pg respObj;
        com.tencent.mm.network.v0 reqResp2;
        tq4.pg respObj2;
        com.tencent.mm.network.v0 reqResp3;
        tq4.og reqObj;
        FinderProfileTabUIC finderProfileTabUIC = this.f116735d;
        Activity context = finderProfileTabUIC.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        n2 n2Var = (n2) zVar.a((AppCompatActivity) context).e(n2.class);
        if (n2Var != null) {
            hu profile = null;
            Integer numValueOf = (n1Var == null || (reqResp3 = n1Var.getReqResp()) == null || (reqObj = reqResp3.getReqObj()) == null) ? null : Integer.valueOf((int) reqObj.getBufferSize());
            Integer numValueOf2 = (n1Var == null || (reqResp2 = n1Var.getReqResp()) == null || (respObj2 = reqResp2.getRespObj()) == null) ? null : Integer.valueOf((int) respObj2.getBufferSize());
            if (n1Var != null && (reqResp = n1Var.getReqResp()) != null && (respObj = reqResp.getRespObj()) != null) {
                profile = respObj.getProfile();
            }
            n2Var.D3(11732, i17, new qp2.g(numValueOf, numValueOf2, profile));
        }
        rg0.j1.d().s(11732, this);
        if (n1Var instanceof g32.o6) {
            g32.o6 o6Var = (g32.o6) n1Var;
            if (kotlin.jvm.internal.o.b(o6Var.f235621g, finderProfileTabUIC.t4())) {
                if (i16 == 0 && i17 == 0) {
                    finderProfileTabUIC.w4(5, new FinderProfileTingMusicFragment(o6Var));
                } else {
                    finderProfileTabUIC.getClass();
                    ah0.v.V(new qh(finderProfileTabUIC, false));
                }
            }
        }
    }
}
