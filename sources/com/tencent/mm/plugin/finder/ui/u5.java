package com.tencent.mm.plugin.finder.ui;

import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.gx0;

/* loaded from: classes.dex */
public final class u5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFansListUI f122143d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f122144e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5(FinderFansListUI finderFansListUI, String str) {
        super(0);
        this.f122143d = finderFansListUI;
        this.f122144e = str;
    }

    @Override // di5.a
    public Object invoke() {
        Object next;
        FinderFansListUI finderFansListUI = this.f122143d;
        Iterator it = finderFansListUI.f120885t.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (wk5.i0.o(((gx0) next).getString(2), this.f122144e, false, 2, null)) {
                break;
            }
        }
        gx0 gx0Var = (gx0) next;
        if (gx0Var != null) {
            ArrayList arrayList = finderFansListUI.f120885t;
            arrayList.remove(gx0Var);
            e eVar = finderFansListUI.f120884s;
            eVar.c(arrayList);
            eVar.notifyDataSetChanged();
            k12.b bVar = k12.b.f285577e;
            AppCompatActivity context = finderFansListUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            q12.b bVarT = k12.a.T(bVar, np2.c.e(context), false, 2, null);
            int integer = bVarT != null ? bVarT.D0().getInteger(20) : 0;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFansListUI", "oldFansCnt %d", Integer.valueOf(integer));
            if (integer > 0) {
                AppCompatActivity context2 = finderFansListUI.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                q12.c cVar = new q12.c(np2.c.e(context2));
                cVar.D0().set(20, Integer.valueOf(r3.getInteger(20) - 1));
                bVar.P2(cVar, q12.j.f332228g);
            }
            finderFansListUI.V6();
        }
        return oh5.f0.f319900a;
    }
}
