package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import wq4.jo1;
import wq4.uo1;
import wq4.wc1;

/* loaded from: classes3.dex */
public final class xm extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kn f109037d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f109038e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ld2.g1 f109039f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xm(kn knVar, ViewGroup viewGroup, ld2.g1 g1Var) {
        super(0);
        this.f109037d = knVar;
        this.f109038e = viewGroup;
        this.f109039f = g1Var;
    }

    @Override // di5.a
    public Object invoke() {
        ValueAnimator valueAnimator;
        jo1 jo1Var;
        LinkedList list;
        LinkedList list2;
        Object obj = null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "relaunchBulletInAnimation, BulletShowingInfo=" + this.f109037d.A.get(this.f109038e) + ", giftShowInfo=" + this.f109039f, null);
        dm dmVar = (dm) this.f109037d.A.get(this.f109038e);
        if (dmVar != null) {
            kn knVar = this.f109037d;
            ld2.g1 g1Var = this.f109039f;
            ViewGroup viewGroup = this.f109038e;
            y62.cw cwVar = (y62.cw) knVar.T0(y62.cw.class);
            if (cwVar != null) {
                cwVar.U3(g1Var);
            }
            l72.k kVar = (l72.k) knVar.T0(l72.k.class);
            if (kVar != null) {
                kVar.O3(g1Var);
            }
            String str = "bulletInfoMap " + viewGroup + " giftShowInfo:" + g1Var.f297634i + " reward:" + g1Var.f297635m + " comboSumCount:" + dmVar.f106407i;
            if (g1Var.f297634i > dmVar.f106407i) {
                dmVar.f106407i = g1Var.f297634i;
            } else {
                dmVar.f106407i += g1Var.f297635m;
            }
            dmVar.e(dmVar.f106407i, g1Var.f297639q, g1Var);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "loginfo " + str + " result " + dmVar.f106407i, null);
            if (dmVar.f106404f.get()) {
                if (dmVar.f106415q == 0 && dmVar.f106416r == 0) {
                    knVar.I.removeCallbacksAndMessages(viewGroup);
                    knVar.f107197J = false;
                    knVar.O1(g1Var, true);
                    dmVar.f106416r = nt0.kc.c();
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "relaunchBulletInAnimation: restart precious gift, startShowingTime = " + dmVar.f106416r, null);
                } else {
                    wc1 wc1Var = g1Var.f297632g;
                    String string = wc1Var != null ? wc1Var.getString(0) : null;
                    uo1 uo1Var = g1Var.f297643u;
                    StringBuilder sb6 = new StringBuilder("appendFullScreenPreciousGift giftId:");
                    sb6.append(string);
                    sb6.append(" targetUsername:");
                    sb6.append(g1Var.f297641s);
                    sb6.append(" curPkUser:");
                    xd2.p pVarV3 = ((zd2.d4) knVar.P0(zd2.d4.class)).V3();
                    sb6.append(pVarV3 != null ? pVarV3.f422721c : null);
                    sb6.append(" randomItem:");
                    sb6.append((uo1Var == null || (list2 = uo1Var.getList(1)) == null) ? null : Integer.valueOf(list2.size()));
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", sb6.toString(), null);
                    Bundle bundle = new Bundle();
                    if ((uo1Var == null || (list = uo1Var.getList(1)) == null || !(list.isEmpty() ^ true)) ? false : true) {
                        bundle.putString("PARAM_LIVE_GIFT_INFO_Id", string);
                        bundle.putByteArray("PARAM_LIVE_GIFT_RANDOM_ITEM", uo1Var.toByteArray());
                        wc1 wc1Var2 = g1Var.f297632g;
                        if (wc1Var2 != null && (jo1Var = (jo1) wc1Var2.getCustom(3)) != null) {
                            bundle.putByteArray("PARAM_LIVE_GIFT_INFO", jo1Var.toByteArray());
                        }
                        knVar.f107198p.statusChange(aj0.b.Q1, bundle);
                    }
                }
                String str2 = g1Var.f297640r;
                if (str2 == null) {
                    str2 = "";
                }
                knVar.T1(str2, dmVar, g1Var.f297635m, g1Var);
            }
            if (!dmVar.C) {
                ValueAnimator valueAnimator2 = (ValueAnimator) ((ConcurrentHashMap) knVar.C).get(viewGroup);
                if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                    valueAnimator2.cancel();
                }
                if (dmVar.f106403e && (valueAnimator = (ValueAnimator) ((ConcurrentHashMap) knVar.B).get(viewGroup)) != null) {
                    valueAnimator.start();
                }
                viewGroup.setAlpha(1.0f);
                viewGroup.setVisibility(0);
                if (!dmVar.f106404f.get()) {
                    ValueAnimator valueAnimator3 = (ValueAnimator) ((ConcurrentHashMap) knVar.B).get(viewGroup);
                    if (valueAnimator3 != null) {
                        valueAnimator3.setCurrentPlayTime(550L);
                    }
                } else if (knVar.H.e()) {
                    Iterator it = ((ph5.k0) ph5.n0.H(knVar.A.entrySet())).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (kotlin.jvm.internal.o.b(((Map.Entry) next).getKey(), viewGroup)) {
                            obj = next;
                            break;
                        }
                    }
                    knVar.v1((Map.Entry) obj);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
