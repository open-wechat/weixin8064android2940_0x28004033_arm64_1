package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.ui.MMActivity;
import wq4.al2;
import wq4.i52;

/* loaded from: classes2.dex */
public final class y1 implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ ug2.t f115082d;

    /* renamed from: e */
    public final /* synthetic */ a2 f115083e;

    public y1(ug2.t tVar, a2 a2Var) {
        this.f115082d = tVar;
        this.f115083e = a2Var;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        ug2.t tVar = this.f115082d;
        if (i16 > tVar.f372875e.size()) {
            return;
        }
        Object obj = tVar.f372875e.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        sf2.j5 j5Var = (sf2.j5) obj;
        Context context = holder.f20431e;
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity != null) {
            boolean z16 = j5Var instanceof ug2.r;
            ug2.r rVar = z16 ? (ug2.r) j5Var : null;
            if (rVar != null) {
                ((rg2.v) d05.z.f207384a.a(mMActivity).a(rg2.v.class)).D3((i52) rVar.f372872d.getCustom(0));
            }
            a2 a2Var = this.f115083e;
            a2Var.getClass();
            qh2.w wVar = (qh2.w) d05.z.f207384a.a(mMActivity).a(qh2.w.class);
            if (wVar != null) {
                ug2.r rVar2 = z16 ? (ug2.r) j5Var : null;
                if (rVar2 != null) {
                    lf0.g gVar = new lf0.g();
                    i52 i52Var = (i52) rVar2.f372872d.getCustom(0);
                    gVar.s("tab_id", Integer.valueOf(i52Var != null ? i52Var.getInteger(0) : 0));
                    gVar.s("card_index", Integer.valueOf(i16));
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveTabJumpersListConvert", "handleClickReport: " + gVar + ' ', null);
                    al2 al2Var = a2Var.f114649e;
                    String string = al2Var != null ? al2Var.getString(1) : null;
                    String string2 = gVar.toString();
                    kotlin.jvm.internal.o.f(string2, "toString(...)");
                    wVar.D3(string, "main_page_tab_card", wk5.i0.r(string2, ",", ";", false));
                }
            }
        }
    }
}
