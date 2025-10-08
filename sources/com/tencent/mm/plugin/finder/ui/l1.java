package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.gx0;
import wq4.k92;
import wq4.ns0;

/* loaded from: classes.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ns0 f121770d;

    /* renamed from: e */
    public final /* synthetic */ FinderBlackListUI f121771e;

    /* renamed from: f */
    public final /* synthetic */ k92 f121772f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(ns0 ns0Var, FinderBlackListUI finderBlackListUI, k92 k92Var) {
        super(0);
        this.f121770d = ns0Var;
        this.f121771e = finderBlackListUI;
        this.f121772f = k92Var;
    }

    @Override // di5.a
    public Object invoke() {
        Object obj;
        int integer = this.f121770d.getInteger(1);
        FinderBlackListUI finderBlackListUI = this.f121771e;
        if (integer == 0) {
            Iterator it = finderBlackListUI.f120820t.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (wk5.i0.o(((gx0) next).getString(2), this.f121772f.getString(4), false, 2, null)) {
                    obj = next;
                    break;
                }
            }
            gx0 gx0Var = (gx0) obj;
            if (gx0Var != null) {
                ArrayList arrayList = finderBlackListUI.f120820t;
                arrayList.remove(gx0Var);
                e eVar = finderBlackListUI.f120819s;
                eVar.c(arrayList);
                eVar.notifyDataSetChanged();
                finderBlackListUI.V6();
            }
        } else {
            tw4.u7.makeText(finderBlackListUI.getContext(), finderBlackListUI.getContext().getResources().getString(R.string.d1v), 0).show();
        }
        return oh5.f0.f319900a;
    }
}
