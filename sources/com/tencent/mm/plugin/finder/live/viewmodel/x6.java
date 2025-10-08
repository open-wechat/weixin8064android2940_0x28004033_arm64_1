package com.tencent.mm.plugin.finder.live.viewmodel;

import java.util.LinkedList;
import wq4.p10;
import wq4.uz5;
import wq4.wz5;

/* loaded from: classes3.dex */
public final class x6 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ w7 f111057a;

    public x6(w7 w7Var) {
        this.f111057a = w7Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        Object objValueOf;
        com.tencent.mm.modelbase.s1 s1Var;
        com.tencent.mm.network.s sVar;
        com.tencent.mm.protobuf.g gVar;
        com.tencent.mm.protobuf.g gVar2;
        LinkedList linkedList;
        uz5 uz5Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        byte[] bArrG = null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", "CgiTestClientSpeed errType:" + fVar.f66520a + " errCode:" + fVar.f66521b, null);
        p10 p10Var = (p10) fVar.f66523d;
        if (p10Var == null) {
            return null;
        }
        int i16 = fVar.f66520a;
        w7 w7Var = this.f111057a;
        if (i16 == 0 && fVar.f66521b == 0) {
            rg0.y yVarN = rg0.j1.n();
            if (yVarN == null || (s1Var = yVarN.f345592b) == null || (sVar = s1Var.f66669d) == null) {
                return null;
            }
            wz5 wz5Var = (wz5) p10Var.getCustom(1);
            String str = (wz5Var == null || (linkedList = wz5Var.f413865d) == null || (uz5Var = (uz5) ph5.n0.Y(linkedList, 0)) == null) ? null : uz5Var.f412118d;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            wz5 wz5Var2 = (wz5) p10Var.getCustom(1);
            int i17 = wz5Var2 != null ? wz5Var2.f413867f : 0;
            wz5 wz5Var3 = (wz5) p10Var.getCustom(2);
            int i18 = wz5Var3 != null ? wz5Var3.f413867f : 0;
            wz5 wz5Var4 = (wz5) p10Var.getCustom(1);
            int i19 = wz5Var4 != null ? wz5Var4.f413869h : 0;
            wz5 wz5Var5 = (wz5) p10Var.getCustom(2);
            int i26 = wz5Var5 != null ? wz5Var5.f413869h : 0;
            wz5 wz5Var6 = (wz5) p10Var.getCustom(1);
            byte[] bArrG2 = (wz5Var6 == null || (gVar2 = wz5Var6.f413868g) == null) ? null : gVar2.g();
            wz5 wz5Var7 = (wz5) p10Var.getCustom(1);
            if (wz5Var7 != null && (gVar = wz5Var7.f413868g) != null) {
                bArrG = gVar.g();
            }
            objValueOf = Integer.valueOf(sVar.doLiveSpeedTest(str2, i17, i18, i19, i26, bArrG2, bArrG, new w6(w7Var)));
        } else {
            d6 d6Var = w7Var.E;
            d6Var.f110587b = 0;
            d6Var.f110586a = w7Var.L;
            objValueOf = oh5.f0.f319900a;
        }
        return objValueOf;
    }
}
