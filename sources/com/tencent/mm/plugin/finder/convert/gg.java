package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import wq4.a81;
import wq4.p61;
import wq4.rg2;

/* loaded from: classes2.dex */
public final class gg implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ hg f97868a;

    /* renamed from: b */
    public final /* synthetic */ sf2.e1 f97869b;

    /* renamed from: c */
    public final /* synthetic */ c75.s0 f97870c;

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.finder.assist.o3 f97871d;

    /* renamed from: e */
    public final /* synthetic */ int f97872e;

    public gg(hg hgVar, sf2.e1 e1Var, c75.s0 s0Var, com.tencent.mm.plugin.finder.assist.o3 o3Var, int i16) {
        this.f97868a = hgVar;
        this.f97869b = e1Var;
        this.f97870c = s0Var;
        this.f97871d = o3Var;
        this.f97872e = i16;
    }

    @Override // tq1.a
    public final Map b(String str) {
        String string;
        oh5.l lVar;
        String string2;
        this.f97868a.getClass();
        sf2.e1 e1Var = this.f97869b;
        rg2 rg2Var = (rg2) e1Var.f355321d.getCustom(17);
        String str2 = "";
        if (rg2Var == null || (string = rg2Var.getString(3)) == null) {
            string = "";
        }
        a81 a81Var = e1Var.f355321d;
        if (kotlin.jvm.internal.o.b(a81Var.getString(5), nt0.w1.s())) {
            com.tencent.mm.plugin.finder.assist.l2 l2Var = com.tencent.mm.plugin.finder.assist.l2.f96858e;
            lVar = new oh5.l(l2Var, l2Var);
        } else {
            com.tencent.mm.plugin.finder.assist.l2 l2Var2 = a81Var.getInteger(12) == 1 ? com.tencent.mm.plugin.finder.assist.l2.f96859f : a81Var.getInteger(9) == 1 ? com.tencent.mm.plugin.finder.assist.l2.f96860g : com.tencent.mm.plugin.finder.assist.l2.f96858e;
            rg2 rg2Var2 = (rg2) a81Var.getCustom(17);
            if (rg2Var2 != null && (string2 = rg2Var2.getString(0)) != null) {
                str2 = string2;
            }
            lVar = new oh5.l(l2Var2, str2.length() > 0 ? com.tencent.mm.plugin.finder.assist.l2.f96863m : a81Var.getInteger(13) > 0 ? com.tencent.mm.plugin.finder.assist.l2.f96861h : a81Var.getInteger(14) > 0 ? com.tencent.mm.plugin.finder.assist.l2.f96862i : com.tencent.mm.plugin.finder.assist.l2.f96858e);
        }
        com.tencent.mm.plugin.finder.assist.l2 l2Var3 = (com.tencent.mm.plugin.finder.assist.l2) lVar.f319907d;
        com.tencent.mm.plugin.finder.assist.l2 l2Var4 = (com.tencent.mm.plugin.finder.assist.l2) lVar.f319908e;
        oh5.l[] lVarArr = new oh5.l[12];
        fz fzVar = jz.f126821y1;
        c75.s0 s0Var = this.f97870c;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVarF = fzVar.f(context);
        lVarArr[0] = new oh5.l("finder_context_id", jzVarF != null ? jzVarF.f126832o : null);
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        jz jzVarF2 = fzVar.f(context2);
        lVarArr[1] = new oh5.l("finder_tab_context_id", jzVarF2 != null ? jzVarF2.f126836q : null);
        jz jzVarF3 = fzVar.f(context2);
        lVarArr[2] = new oh5.l("comment_scene", jzVarF3 != null ? Integer.valueOf(jzVarF3.f126830m) : null);
        lVarArr[3] = new oh5.l("like_panel", 1);
        lVarArr[4] = new oh5.l("relationship", Integer.valueOf(l2Var4.f96865d));
        lVarArr[5] = new oh5.l("feedid", e1Var.f355322e);
        lVarArr[6] = new oh5.l("click_on_location", Integer.valueOf(this.f97871d.f96958d));
        lVarArr[7] = new oh5.l("like_tabulation_clk_position", Integer.valueOf(this.f97872e));
        lVarArr[8] = new oh5.l("thank_status", Integer.valueOf(a81Var.getInteger(15) != 1 ? 0 : 1));
        lVarArr[9] = new oh5.l("icon_type", Integer.valueOf(l2Var3.f96865d));
        Integer numA = hl2.o.a();
        lVarArr[10] = new oh5.l("thank_style", Integer.valueOf(numA != null ? numA.intValue() : a81Var.getInteger(16)));
        lVarArr[11] = new oh5.l("poiid", string);
        Map mapK = ph5.c1.k(lVarArr);
        LinkedList list = a81Var.getList(18);
        kotlin.jvm.internal.o.f(list, "getInteraction_label_list(...)");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Object objC = new com.google.gson.i().c(((p61) it.next()).getString(2), Map.class);
            kotlin.jvm.internal.o.f(objC, "fromJson(...)");
            mapK.putAll((Map) objC);
        }
        return mapK;
    }
}
