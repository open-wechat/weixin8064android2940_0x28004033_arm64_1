package com.tencent.mm.plugin.profile.ui.tab;

import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;
import pp2.za;
import wq4.dj;
import wq4.hk;
import wq4.kl;
import wq4.rv1;
import wq4.sv1;

/* loaded from: classes13.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u f145297d;

    /* renamed from: e */
    public final /* synthetic */ String f145298e;

    public o(u uVar, String str) {
        this.f145297d = uVar;
        this.f145298e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        kl klVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/ContactBizHeaderLiveNoticeLogic$initMore$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u uVar = this.f145297d;
        hk v2resp = uVar.f145345b;
        kotlin.jvm.internal.o.g(v2resp, "v2resp");
        sv1 sv1Var = new sv1();
        if (v2resp.f400848y != null) {
            LinkedList<dj> linkedList = v2resp.f400844u;
            if (linkedList.size() != 0 && (klVar = v2resp.f400842s) != null) {
                String strB = yy0.j1.b(klVar.f403217d);
                for (dj djVar : linkedList) {
                    rv1 rv1Var = new rv1();
                    rv1Var.set(0, Integer.valueOf(djVar.f397379d));
                    rv1Var.set(3, djVar.f397381f);
                    rv1Var.set(4, djVar.f397382g);
                    com.tencent.mm.plugin.finder.feed.model.j1 j1Var = com.tencent.mm.plugin.finder.feed.model.j1.f102216a;
                    kotlin.jvm.internal.o.d(strB);
                    String string = rv1Var.getString(4);
                    if (string == null) {
                        string = "";
                    }
                    rv1 rv1VarE = j1Var.e(strB, string);
                    rv1Var.set(1, Integer.valueOf(rv1VarE != null ? rv1VarE.getInteger(1) : 1));
                    sv1Var.getList(0).add(rv1Var);
                }
                sv1Var.set(1, Integer.valueOf(v2resp.f400848y.f407666f));
                sv1Var.set(2, Integer.valueOf(v2resp.f400848y.f407664d));
                sv1Var.set(3, Integer.valueOf(v2resp.f400848y.f407665e));
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("ContactBizHeaderLiveNoticeLogic", "click show more, finderusername = " + this.f145298e + ", initCount = " + sv1Var.getList(0).size() + ", totalNotice = " + sv1Var.getInteger(2) + ", totalReserve = " + sv1Var.getInteger(3), null);
        fg3.g.d(uVar.f145345b.f400830d.f400787d, 1704, uVar.f145347d, uVar.f145344a.getIntent());
        za zaVar = uVar.f145359p;
        kotlin.jvm.internal.o.d(zaVar);
        za.a(zaVar, sv1Var, null, false, null, 0, 0, null, 126, null);
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/ContactBizHeaderLiveNoticeLogic$initMore$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
