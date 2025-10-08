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
public final class t3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ sf2.y0 f98876d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f98877e;

    /* renamed from: f */
    public final /* synthetic */ FinderJumpInfo f98878f;

    /* renamed from: g */
    public final /* synthetic */ f4 f98879g;

    public t3(sf2.y0 y0Var, c75.s0 s0Var, FinderJumpInfo finderJumpInfo, f4 f4Var) {
        this.f98876d = y0Var;
        this.f98877e = s0Var;
        this.f98878f = finderJumpInfo;
        this.f98879g = f4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        String string2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert$onBindViewHolder$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        sf2.y0 y0Var = this.f98876d;
        boolean zR1 = y0Var.f355659d.r1();
        c75.s0 s0Var = this.f98877e;
        f4 f4Var = this.f98879g;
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
            FinderJumpInfo finderJumpInfo = this.f98878f;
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
                y42.t2.g(t2Var, context4, l0Var, 0, this.f98877e, 4, null);
                ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert$onBindViewHolder$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
        }
        f4Var.T(y0Var, s0Var, false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert$onBindViewHolder$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
