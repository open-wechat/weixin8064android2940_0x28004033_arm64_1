package com.tencent.mm.plugin.finder.live.plugin;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zn implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ no f109321d;

    public zn(no noVar) {
        this.f109321d = noVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        zd2.o5 o5Var = (zd2.o5) obj;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", "receive restrictEvent: " + o5Var + " quotaSendGiftData: " + this.f109321d.W, null);
        no noVar = this.f109321d;
        zd2.n5 n5Var = noVar.W;
        if (n5Var == null) {
            return;
        }
        if (o5Var instanceof zd2.m5) {
            noVar.D1();
            return;
        }
        if (o5Var instanceof zd2.p5 ? true : o5Var instanceof zd2.l5) {
            ld2.p pVar = noVar.K;
            if (pVar != null) {
                pVar.f297751m = true;
            }
            String str = n5Var.f443961c.f334374b;
            noVar.f107599t = str;
            Map map = noVar.H;
            if (str == null) {
                str = "";
            }
            ((HashMap) map).put(str, Boolean.TRUE);
            rn rnVar = no.f107592y0;
            String str2 = n5Var.f443959a;
            int i16 = n5Var.f443960b;
            String str3 = n5Var.f443961c.f334374b;
            int i17 = n5Var.f443962d;
            boolean z16 = n5Var.f443963e;
            rnVar.a(str2, i16, str3, i17, z16, noVar.w1(noVar.N, n5Var.f443959a, z16), null);
            if (qb2.w6.f335063a.e(n5Var.f443959a) != null) {
                ((zd2.q5) noVar.P0(zd2.q5.class)).B3((((int) r14.R0()) * (n5Var.f443963e ? n5Var.f443962d : 1)) / 10.0f);
            }
            if (((Number) ((o32.g) ((oh5.n) x52.nl.f420539r0).getValue()).p()).intValue() != 1) {
                no.B1(noVar, n5Var.f443959a, n5Var.f443960b, n5Var.f443961c, n5Var.f443963e, false, 16, null);
                return;
            }
            boolean z17 = n5Var.f443963e;
            if (z17) {
                no.B1(noVar, n5Var.f443959a, n5Var.f443960b, n5Var.f443961c, z17, false, 16, null);
            } else {
                no.B1(noVar, n5Var.f443959a, 1, n5Var.f443961c, z17, false, 16, null);
            }
        }
    }
}
