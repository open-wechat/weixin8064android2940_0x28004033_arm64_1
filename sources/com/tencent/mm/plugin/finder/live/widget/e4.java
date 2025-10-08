package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.LinkedList;
import wq4.az2;
import wq4.gk1;
import wq4.ny2;
import wq4.tx2;
import wq4.zw2;

/* loaded from: classes3.dex */
public final class e4 implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f111652d;

    public e4(r4 r4Var) {
        this.f111652d = r4Var;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        tx2 tx2Var;
        int i17;
        String string;
        tx2 tx2Var2;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        r4 r4Var = this.f111652d;
        Object obj = r4Var.f112996i.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        if (((qd2.p) obj).f335611d == 2) {
            aj0.c.e(r4Var.f112989b, aj0.b.f3815t2, null, 2, null);
            boolean zG = r4Var.g();
            com.tencent.mm.plugin.finder.live.plugin.i iVar = r4Var.f112990c;
            ViewGroup viewGroup = r4Var.f112988a;
            if (zG) {
                gk1 gk1Var = ((zd2.v0) iVar.S0().a(zd2.v0.class)).f444216s2;
                LinkedList list = (gk1Var == null || (tx2Var = (tx2) gk1Var.getCustom(0)) == null) ? null : tx2Var.getList(0);
                com.tencent.mm.plugin.finder.view.em emVar = new com.tencent.mm.plugin.finder.view.em(new q4(r4Var, gk1Var));
                if (list != null) {
                    String string2 = viewGroup.getContext().getString(R.string.cz8);
                    kotlin.jvm.internal.o.f(string2, "getString(...)");
                    emVar.a(string2, list, r4Var.f(gk1Var.getInteger(1), list));
                }
                Context context = viewGroup.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                emVar.c(context);
            } else {
                ny2 ny2Var = (ny2) ((kotlinx.coroutines.flow.g3) ((zd2.z0) iVar.P0(zd2.z0.class)).f444365i).getValue();
                zw2 zw2Var = ny2Var != null ? (zw2) ny2Var.getCustom(1) : null;
                LinkedList list2 = (zw2Var == null || (tx2Var2 = (tx2) zw2Var.getCustom(11)) == null) ? null : tx2Var2.getList(0);
                com.tencent.mm.plugin.finder.view.em emVar2 = new com.tencent.mm.plugin.finder.view.em(new n4(r4Var, zw2Var));
                if (list2 != null) {
                    String string3 = viewGroup.getContext().getString(R.string.cz8);
                    kotlin.jvm.internal.o.f(string3, "getString(...)");
                    emVar2.a(string3, list2, r4Var.f(zw2Var.getInteger(12), list2));
                }
                Context context2 = viewGroup.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                emVar2.c(context2);
            }
            if (!r4Var.g()) {
                ny2 ny2Var2 = (ny2) ((kotlinx.coroutines.flow.g3) ((zd2.z0) iVar.P0(zd2.z0.class)).f444365i).getValue();
                zw2 zw2Var2 = ny2Var2 != null ? (zw2) ny2Var2.getCustom(1) : null;
                com.tencent.mm.plugin.finder.assist.x2 x2Var = com.tencent.mm.plugin.finder.assist.x2.f97169a;
                lf0.g gVar = new lf0.g();
                gVar.o("result", 6);
                gVar.h("appid", zw2Var2 != null ? zw2Var2.getString(0) : null);
                gVar.o("game_type", 2 - (zw2Var2 != null ? zw2Var2.getInteger(13) : 0));
                gVar.h("team_type", zw2Var2 != null ? Integer.valueOf(zw2Var2.getInteger(12)) : null);
                x2Var.d(22, gVar);
                return;
            }
            gk1 gk1Var2 = ((zd2.v0) iVar.S0().a(zd2.v0.class)).f444216s2;
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.i4 i4Var = yc2.i4.f434023u1;
            lf0.g gVar2 = new lf0.g();
            gVar2.o("result", 6);
            if (gk1Var2 != null) {
                i17 = 2;
                string = gk1Var2.getString(2);
            } else {
                i17 = 2;
                string = null;
            }
            gVar2.h("appid", string);
            md2.k4 k4Var = md2.k4.f304092a;
            az2 az2Var = ((zd2.v0) iVar.P0(zd2.v0.class)).V5;
            gVar2.o("game_type", k4Var.i3(az2Var != null ? az2Var.getInteger(i17) : 0));
            gVar2.h("team_type", gk1Var2 != null ? Integer.valueOf(gk1Var2.getInteger(1)) : null);
            pp2.qa.L6(qaVar, i4Var, gVar2.toString(), null, 4, null);
        }
    }
}
