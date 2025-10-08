package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.LinkedList;
import wq4.q04;

/* loaded from: classes2.dex */
public final class ck implements s65.k3 {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f97533d;

    /* renamed from: e */
    public final /* synthetic */ FinderMediaLayout f97534e;

    public ck(c75.s0 s0Var, FinderMediaLayout finderMediaLayout) {
        this.f97533d = s0Var;
        this.f97534e = finderMediaLayout;
    }

    @Override // s65.k3
    public void a(int i16, boolean z16, boolean z17) {
        c75.s0 s0Var = this.f97533d;
        sf2.c1 c1Var = (sf2.c1) s0Var.f20435i;
        if (i16 < c1Var.getFeedObject().getMediaList().size()) {
            q04 q04Var = c1Var.getFeedObject().getMediaList().get(i16);
            kotlin.jvm.internal.o.f(q04Var, "get(...)");
            q04 q04Var2 = q04Var;
            boolean z18 = c1Var.getCurrentFocusPos() != i16;
            c1Var.R0(i16);
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            if (jzVar != null) {
                h42.c cVarO0 = pp2.k9.O0(jzVar, 0, 1, null);
                long id6 = c1Var.getFeedObject().getId();
                String objectNonceId = c1Var.getFeedObject().getObjectNonceId();
                LinkedList linkedList = new LinkedList(c1Var.getFeedObject().getMediaList());
                kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
                fk2.m5 m5Var = new fk2.m5(id6, q04Var2, objectNonceId, i16, linkedList, c1Var, z17, null);
                if (cVarO0 != null) {
                    cVarO0.b(m5Var);
                }
            }
            if (z18) {
                Context context2 = s0Var.f20431e;
                kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                if (((MMActivity) context2).getLifecycle().b().a(androidx.lifecycle.n.RESUMED)) {
                    Context context3 = s0Var.f20431e;
                    kotlin.jvm.internal.o.f(context3, "getContext(...)");
                    jz jzVar2 = context3 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context3).a(jz.class) : null;
                    if (jzVar2 == null) {
                        return;
                    }
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("view_auto_slide", this.f97534e.getImageBanner(), ph5.c1.j(new oh5.l("comment_scene", Integer.valueOf(jzVar2.f126830m)), new oh5.l("finder_context_id", jzVar2.f126832o), new oh5.l("behaviour_session_id", jzVar2.f126833p), new oh5.l("finder_tab_context_id", jzVar2.f126836q), new oh5.l("view_id", "detail_page_play_area")), 25496);
                }
            }
        }
    }
}
