package com.tencent.mm.plugin.finder.search;

import com.tencent.mm.autogen.events.FinderAddUserToBlackListEvent;
import dl.oa;
import java.util.Iterator;
import wq4.gx0;
import wq4.k92;
import wq4.ns0;

/* loaded from: classes.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ns0 f118366d;

    /* renamed from: e */
    public final /* synthetic */ FinderFansSearchUI f118367e;

    /* renamed from: f */
    public final /* synthetic */ k92 f118368f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(ns0 ns0Var, FinderFansSearchUI finderFansSearchUI, k92 k92Var) {
        super(0);
        this.f118366d = ns0Var;
        this.f118367e = finderFansSearchUI;
        this.f118368f = k92Var;
    }

    @Override // di5.a
    public Object invoke() {
        k92 k92Var;
        Object next;
        ns0 ns0Var = this.f118366d;
        if (ns0Var.getInteger(1) == 0) {
            FinderFansSearchUI finderFansSearchUI = this.f118367e;
            Iterator it = finderFansSearchUI.f118089u.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                k92Var = this.f118368f;
                if (!zHasNext) {
                    next = null;
                    break;
                }
                next = it.next();
                if (wk5.i0.o(((gx0) next).getString(2), k92Var.getString(4), false, 2, null)) {
                    break;
                }
            }
            gx0 gx0Var = (gx0) next;
            if (gx0Var != null) {
                finderFansSearchUI.f118089u.remove(gx0Var);
                i0 i0Var = finderFansSearchUI.f118090v;
                if (i0Var == null) {
                    kotlin.jvm.internal.o.o("adapter");
                    throw null;
                }
                i0Var.notifyDataSetChanged();
                FinderAddUserToBlackListEvent finderAddUserToBlackListEvent = new FinderAddUserToBlackListEvent();
                String string = k92Var.getString(4);
                oa oaVar = finderAddUserToBlackListEvent.f51604g;
                oaVar.f213753a = string;
                oaVar.f213754b = ns0Var.getInteger(1);
                finderAddUserToBlackListEvent.e();
            }
        }
        return oh5.f0.f319900a;
    }
}
