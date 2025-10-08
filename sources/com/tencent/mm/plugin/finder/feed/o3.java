package com.tencent.mm.plugin.finder.feed;

import android.app.Dialog;
import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class o3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f102755d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f102756e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f102757f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(b7 b7Var, boolean z16, sf2.y0 y0Var) {
        super(0);
        this.f102755d = b7Var;
        this.f102756e = z16;
        this.f102757f = y0Var;
    }

    @Override // di5.a
    public Object invoke() {
        b7 b7Var = this.f102755d;
        Dialog dialog = b7Var.f100505y1;
        if (dialog != null) {
            dialog.dismiss();
        }
        boolean z16 = this.f102756e;
        sf2.y0 y0Var = this.f102757f;
        if (z16) {
            b7.k(b7Var, y0Var, true);
        }
        b7Var.V(y0Var, false);
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        Context context = b7Var.f100473d;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.b(R.raw.icons_filled_check_mark);
        b4Var.f198353c = context.getString(R.string.cst);
        b4Var.c();
        if (z16) {
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            oh5.l[] lVarArr = new oh5.l[10];
            lVarArr[0] = new oh5.l("comment_id", ah0.v.t(y0Var.getItemId()));
            lVarArr[1] = new oh5.l("feed_id", ah0.v.t(y0Var.f355659d.field_feedId));
            lVarArr[2] = new oh5.l("session_buffer", "");
            com.tencent.mm.plugin.finder.viewmodel.component.fz fzVar = com.tencent.mm.plugin.finder.viewmodel.component.jz.f126821y1;
            com.tencent.mm.plugin.finder.viewmodel.component.jz jzVarF = fzVar.f(context);
            lVarArr[3] = new oh5.l("behaviour_session_id", jzVarF != null ? jzVarF.f126833p : null);
            com.tencent.mm.plugin.finder.viewmodel.component.jz jzVarF2 = fzVar.f(context);
            lVarArr[4] = new oh5.l("finder_context_id", jzVarF2 != null ? jzVarF2.f126832o : null);
            com.tencent.mm.plugin.finder.viewmodel.component.jz jzVarF3 = fzVar.f(context);
            lVarArr[5] = new oh5.l("finder_tab_context_id", jzVarF3 != null ? jzVarF3.f126836q : null);
            com.tencent.mm.plugin.finder.viewmodel.component.jz jzVarF4 = fzVar.f(context);
            lVarArr[6] = new oh5.l("extra_info", jzVarF4 != null ? jzVarF4.f126848w : null);
            com.tencent.mm.plugin.finder.viewmodel.component.jz jzVarF5 = fzVar.f(context);
            lVarArr[7] = new oh5.l("enter_source_info", jzVarF5 != null ? jzVarF5.f126853y : null);
            com.tencent.mm.plugin.finder.viewmodel.component.jz jzVarF6 = fzVar.f(context);
            lVarArr[8] = new oh5.l("comment_scene", jzVarF6 != null ? Integer.valueOf(jzVarF6.f126830m) : null);
            lVarArr[9] = new oh5.l("comment_username", y0Var.f355659d.e1());
            ((kq1.a) vVar).hc("feed_comment_del_click", null, ph5.c1.j(lVarArr), 24617);
        }
        return oh5.f0.f319900a;
    }
}
