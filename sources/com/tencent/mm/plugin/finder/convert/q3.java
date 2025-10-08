package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import wq4.al2;
import wq4.et0;
import wq4.jt0;

/* loaded from: classes2.dex */
public final class q3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ sf2.y0 f98614d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f98615e;

    /* renamed from: f */
    public final /* synthetic */ FinderJumpInfo f98616f;

    /* renamed from: g */
    public final /* synthetic */ String f98617g;

    /* renamed from: h */
    public final /* synthetic */ f4 f98618h;

    public q3(sf2.y0 y0Var, c75.s0 s0Var, FinderJumpInfo finderJumpInfo, String str, f4 f4Var) {
        this.f98614d = y0Var;
        this.f98615e = s0Var;
        this.f98616f = finderJumpInfo;
        this.f98617g = str;
        this.f98618h = f4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        String string2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        sf2.y0 y0Var = this.f98614d;
        boolean zR1 = y0Var.f355659d.r1();
        f4 f4Var = this.f98618h;
        c75.s0 s0Var = this.f98615e;
        if (zR1) {
            if (y0Var.f355659d.f1()) {
                Context context = s0Var.f20431e;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
                al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
                Context context2 = s0Var.f20431e;
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                d05.z zVar = d05.z.f207384a;
                if (!(context2 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context2).a(fk2.r.class);
                kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                ((fk2.r) c1VarA).B3(s0Var, al2VarJ3, y0Var, 2);
            } else if (y0Var.f355659d.p1()) {
                Context context3 = s0Var.f20431e;
                kotlin.jvm.internal.o.f(context3, "getContext(...)");
                d05.z zVar2 = d05.z.f207384a;
                if (!(context3 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                androidx.lifecycle.c1 c1VarA2 = zVar2.a((AppCompatActivity) context3).a(fk2.u.class);
                kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
                ((fk2.u) c1VarA2).C3(ah0.v.t(y0Var.f355659d.field_feedId), 2);
            }
            FinderJumpInfo finderJumpInfo = this.f98616f;
            if (finderJumpInfo != null) {
                y42.t2 t2Var = y42.t2.f429717a;
                Context context4 = s0Var.f20431e;
                kotlin.jvm.internal.o.f(context4, "getContext(...)");
                y42.l0 l0Var = new y42.l0(finderJumpInfo);
                et0 advertisement_info = y0Var.f355659d.D0().getAdvertisement_info();
                if (advertisement_info == null || (string2 = advertisement_info.getString(4)) == null) {
                    jt0 promotion_info = y0Var.f355659d.D0().getPromotion_info();
                    string = promotion_info != null ? promotion_info.getString(4) : null;
                } else {
                    string = string2;
                }
                if (string == null) {
                    string = "";
                }
                l0Var.f429626p = string;
                l0Var.f429616f = f4Var.f97746g;
                y42.t2.g(t2Var, context4, l0Var, 0, null, 12, null);
                ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
        }
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        Context context5 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context5, "getContext(...)");
        j0Var.Eh(context5, this.f98617g, this.f98614d, f4Var.f97744e.N(), f4Var.f97744e.W());
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context6 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context6, "getContext(...)");
        ((fk2.f3) mVarC).gf(context6, y0Var.f355659d.field_feedId, (8 & 4) != 0 ? false : true, (8 & 8) != 0 ? false : false, 2, (8 & 32) != 0 ? false : false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
