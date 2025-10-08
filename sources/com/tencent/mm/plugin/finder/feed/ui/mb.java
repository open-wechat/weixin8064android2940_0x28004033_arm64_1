package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.am5;
import wq4.s62;

/* loaded from: classes7.dex */
public final class mb implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePostSelectContactUI f104534d;

    public mb(FinderLivePostSelectContactUI finderLivePostSelectContactUI) {
        this.f104534d = finderLivePostSelectContactUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = FinderLivePostSelectContactUI.P;
        StringBuilder sb6 = new StringBuilder("select_contact_step100,selectRoom:");
        FinderLivePostSelectContactUI finderLivePostSelectContactUI = this.f104534d;
        ArrayList arrayList2 = finderLivePostSelectContactUI.F;
        sb6.append(arrayList2);
        sb6.append(", selectUser:");
        ArrayList arrayList3 = finderLivePostSelectContactUI.H;
        sb6.append(arrayList3);
        sb6.append(", selectAllContact:");
        ArrayList arrayList4 = finderLivePostSelectContactUI.D;
        sb6.append(arrayList4);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostSelectContactUI", sb6.toString(), null);
        boolean booleanExtra = finderLivePostSelectContactUI.getIntent().getBooleanExtra("KEY_PARAMS_IS_FROM_QR_CODE", false);
        String stringExtra = finderLivePostSelectContactUI.getIntent().getStringExtra("KEY_PARAMS_QR_CODE_URL");
        if (booleanExtra) {
            finderLivePostSelectContactUI.enableOptionMenu(1, false);
            Iterator it5 = arrayList3.iterator();
            while (true) {
                boolean zHasNext = it5.hasNext();
                arrayList = finderLivePostSelectContactUI.I;
                if (!zHasNext) {
                    break;
                }
                String str = (String) it5.next();
                am5 am5Var = new am5();
                am5Var.set(0, str);
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
                if (d3VarN != null) {
                    String strH1 = d3VarN.h1();
                    if (!(strH1 == null || strH1.length() == 0)) {
                        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                        String strH12 = d3VarN.h1();
                        ((o53.a) u0Var).getClass();
                        am5Var.set(1, nt0.x1.a(d3VarN, strH12));
                    }
                }
                arrayList.add(am5Var);
            }
            ma5.g gVarJ = new rb2.e2(stringExtra, finderLivePostSelectContactUI.G, arrayList).j();
            gVarJ.K(new lb(finderLivePostSelectContactUI));
            gVarJ.m(finderLivePostSelectContactUI);
        } else {
            Intent intent = new Intent();
            s62 s62Var = new s62();
            s62Var.getList(2).addAll(arrayList4);
            s62Var.getList(0).addAll(arrayList2);
            s62Var.getList(1).addAll(arrayList3);
            intent.putExtra("KEY_PARAMS_WHITE_LIST", s62Var.toByteArray());
            finderLivePostSelectContactUI.setResult(-1, intent);
            finderLivePostSelectContactUI.finish();
            finderLivePostSelectContactUI.overridePendingTransition(R.anim.p, R.anim.e1);
            finderLivePostSelectContactUI.o7();
            finderLivePostSelectContactUI.S6().notifyDataSetChanged();
        }
        return true;
    }
}
