package com.tencent.mm.plugin.finder.assist;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.kc;
import pp2.ha;
import wq4.lp2;
import wq4.x41;

/* loaded from: classes3.dex */
public final class t7 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ ha f97081a;

    /* renamed from: b */
    public final /* synthetic */ int f97082b;

    /* renamed from: c */
    public final /* synthetic */ ha f97083c;

    public t7(ha haVar, int i16, ha haVar2) {
        this.f97081a = haVar;
        this.f97082b = i16;
        this.f97083c = haVar2;
    }

    @Override // a65.a
    public Object call(Object obj) {
        LinkedList list;
        Object next;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = this.f97082b;
        if (i16 == 0 && fVar.f66521b == 0) {
            HashMap map = u7.f97110a;
            x41 x41Var = (x41) fVar.f66523d;
            u7.f97111b = x41Var != null ? x41Var.getInteger(2) : 300;
            x41 x41Var2 = (x41) fVar.f66523d;
            if (x41Var2 != null && (list = x41Var2.getList(1)) != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((lp2) next).getInteger(2) == i17) {
                        break;
                    }
                }
                lp2 lp2Var = (lp2) next;
                if (lp2Var != null) {
                    HashMap map2 = u7.f97110a;
                    int integer = lp2Var.getInteger(0);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSvrExptManager", "setHitCache, exptId:" + i17 + ", value:" + integer, null);
                    if (i17 == 1) {
                        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SHOW_FINDER_RECENT_LIKE_INT_SYNC, Integer.valueOf(integer));
                    }
                    ha haVar = this.f97083c;
                    if (haVar != null) {
                        haVar.a(Integer.valueOf(lp2Var.getInteger(0)));
                    }
                }
            }
        } else {
            ha haVar2 = this.f97081a;
            if (haVar2 != null) {
                haVar2.a(Integer.valueOf(fVar.f66521b));
            }
        }
        int i18 = fVar.f66520a;
        if ((i18 == 0 && fVar.f66521b == 0) || i18 == 4) {
            u7.f97110a.put(Integer.valueOf(i17), Integer.valueOf(kc.e()));
        }
        return oh5.f0.f319900a;
    }
}
