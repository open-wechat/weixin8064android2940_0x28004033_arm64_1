package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import wq4.ix0;
import wq4.p61;
import wq4.rg2;

/* loaded from: classes2.dex */
public final class o7 implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ p7 f98467a;

    /* renamed from: b */
    public final /* synthetic */ sf2.b1 f98468b;

    /* renamed from: c */
    public final /* synthetic */ c75.s0 f98469c;

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.finder.assist.o3 f98470d;

    /* renamed from: e */
    public final /* synthetic */ int f98471e;

    public o7(p7 p7Var, sf2.b1 b1Var, c75.s0 s0Var, com.tencent.mm.plugin.finder.assist.o3 o3Var, int i16) {
        this.f98467a = p7Var;
        this.f98468b = b1Var;
        this.f98469c = s0Var;
        this.f98470d = o3Var;
        this.f98471e = i16;
    }

    @Override // tq1.a
    public final Map b(String str) {
        String string;
        oh5.l lVar;
        String string2;
        this.f98467a.getClass();
        sf2.b1 b1Var = this.f98468b;
        rg2 rg2Var = b1Var.f355268d.f401946s;
        String str2 = "";
        if (rg2Var == null || (string = rg2Var.getString(3)) == null) {
            string = "";
        }
        c75.s0 s0Var = this.f98469c;
        kotlin.jvm.internal.o.f(s0Var.f20431e, "getContext(...)");
        ix0 ix0Var = b1Var.f355268d;
        if (kotlin.jvm.internal.o.b(ix0Var.f401937g, nt0.w1.s())) {
            com.tencent.mm.plugin.finder.assist.l2 l2Var = com.tencent.mm.plugin.finder.assist.l2.f96858e;
            lVar = new oh5.l(l2Var, l2Var);
        } else {
            com.tencent.mm.plugin.finder.assist.l2 l2Var2 = ix0Var.f401941n == 1 ? com.tencent.mm.plugin.finder.assist.l2.f96859f : ix0Var.f401938h == 1 ? com.tencent.mm.plugin.finder.assist.l2.f96860g : com.tencent.mm.plugin.finder.assist.l2.f96858e;
            rg2 rg2Var2 = ix0Var.f401946s;
            if (rg2Var2 != null && (string2 = rg2Var2.getString(0)) != null) {
                str2 = string2;
            }
            lVar = new oh5.l(l2Var2, str2.length() > 0 ? com.tencent.mm.plugin.finder.assist.l2.f96863m : ix0Var.f401942o > 0 ? com.tencent.mm.plugin.finder.assist.l2.f96861h : ix0Var.f401943p > 0 ? com.tencent.mm.plugin.finder.assist.l2.f96862i : com.tencent.mm.plugin.finder.assist.l2.f96858e);
        }
        com.tencent.mm.plugin.finder.assist.l2 l2Var3 = (com.tencent.mm.plugin.finder.assist.l2) lVar.f319907d;
        com.tencent.mm.plugin.finder.assist.l2 l2Var4 = (com.tencent.mm.plugin.finder.assist.l2) lVar.f319908e;
        oh5.l[] lVarArr = new oh5.l[12];
        fz fzVar = jz.f126821y1;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVarF = fzVar.f(context);
        lVarArr[0] = new oh5.l("finder_context_id", jzVarF != null ? jzVarF.f126832o : null);
        jz jzVarF2 = fzVar.f(context);
        lVarArr[1] = new oh5.l("finder_tab_context_id", jzVarF2 != null ? jzVarF2.f126836q : null);
        jz jzVarF3 = fzVar.f(context);
        lVarArr[2] = new oh5.l("comment_scene", jzVarF3 != null ? Integer.valueOf(jzVarF3.f126830m) : null);
        lVarArr[3] = new oh5.l("like_panel", 2);
        lVarArr[4] = new oh5.l("relationship", Integer.valueOf(l2Var4.f96865d));
        lVarArr[5] = new oh5.l("feedid", b1Var.f355269e);
        lVarArr[6] = new oh5.l("click_on_location", Integer.valueOf(this.f98470d.f96958d));
        lVarArr[7] = new oh5.l("like_tabulation_clk_position", Integer.valueOf(this.f98471e));
        lVarArr[8] = new oh5.l("thank_status", Integer.valueOf(ix0Var.f401944q != 1 ? 0 : 1));
        lVarArr[9] = new oh5.l("icon_type", Integer.valueOf(l2Var3.f96865d));
        Integer numA = hl2.o.a();
        lVarArr[10] = new oh5.l("thank_style", Integer.valueOf(numA != null ? numA.intValue() : ix0Var.f401945r));
        lVarArr[11] = new oh5.l("poiid", string);
        Map mapK = ph5.c1.k(lVarArr);
        LinkedList interaction_label_list = ix0Var.f401947t;
        kotlin.jvm.internal.o.f(interaction_label_list, "interaction_label_list");
        Iterator it = interaction_label_list.iterator();
        while (it.hasNext()) {
            Object objC = new com.google.gson.i().c(((p61) it.next()).getString(2), Map.class);
            kotlin.jvm.internal.o.f(objC, "fromJson(...)");
            mapK.putAll((Map) objC);
        }
        return mapK;
    }
}
