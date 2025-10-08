package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.ui.MMActivity;
import java.util.Iterator;
import java.util.List;
import wq4.al2;
import wq4.i52;

/* loaded from: classes2.dex */
public final class z1 extends s65.m0 {

    /* renamed from: a */
    public final /* synthetic */ a2 f115098a;

    public z1(a2 a2Var) {
        this.f115098a = a2Var;
    }

    @Override // s65.m0
    public boolean d() {
        return true;
    }

    @Override // s65.m0
    public void e(View parent, List exposedHolders) {
        qh2.w wVar;
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(exposedHolders, "exposedHolders");
        Iterator it = exposedHolders.iterator();
        while (it.hasNext()) {
            androidx.recyclerview.widget.h3 h3Var = (androidx.recyclerview.widget.h3) it.next();
            c75.s0 s0Var = h3Var instanceof c75.s0 ? (c75.s0) h3Var : null;
            if (s0Var != null) {
                Context context = parent.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                Object obj = s0Var.f20434h;
                ug2.r rVar = obj instanceof ug2.r ? (ug2.r) obj : null;
                a2 a2Var = this.f115098a;
                a2Var.getClass();
                MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
                if (mMActivity != null && (wVar = (qh2.w) d05.z.f207384a.a(mMActivity).a(qh2.w.class)) != null && rVar != null) {
                    lf0.g gVar = new lf0.g();
                    i52 i52Var = (i52) rVar.f372872d.getCustom(0);
                    gVar.s("tab_id", Integer.valueOf(i52Var != null ? i52Var.getInteger(0) : 0));
                    View view = s0Var.itemView;
                    Object tag = view != null ? view.getTag() : null;
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    gVar.s("card_index", Integer.valueOf(num != null ? num.intValue() : 0));
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveTabJumpersListConvert", "handleExposeReport: " + gVar + ' ', null);
                    al2 al2Var = a2Var.f114649e;
                    String string = al2Var != null ? al2Var.getString(1) : null;
                    String string2 = gVar.toString();
                    kotlin.jvm.internal.o.f(string2, "toString(...)");
                    wVar.C3("", string, "main_page_tab_card", wk5.i0.r(string2, ",", ";", false));
                }
            }
        }
    }
}
