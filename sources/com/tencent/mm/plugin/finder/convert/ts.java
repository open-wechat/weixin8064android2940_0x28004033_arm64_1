package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI;
import java.util.Map;
import wq4.h54;

/* loaded from: classes2.dex */
public final class ts implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ c75.s0 f98933a;

    /* renamed from: b */
    public final /* synthetic */ nj2.c f98934b;

    public ts(c75.s0 s0Var, nj2.c cVar) {
        this.f98933a = s0Var;
        this.f98934b = cVar;
    }

    @Override // tq1.a
    public final Map b(String str) {
        String username;
        String str2;
        c75.s0 s0Var = this.f98933a;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.profile.uic.n2 n2Var = (com.tencent.mm.plugin.finder.profile.uic.n2) zVar.a((AppCompatActivity) context).e(com.tencent.mm.plugin.finder.profile.uic.n2.class);
        String str3 = "";
        if (n2Var == null || (username = n2Var.getUsername()) == null) {
            username = "";
        }
        oh5.l[] lVarArr = new oh5.l[9];
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strD = fx1.b.d();
        if (strD == null) {
            strD = "";
        }
        lVarArr[0] = new oh5.l("finder_tab_context_id", strD);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        lVarArr[1] = new oh5.l("finder_context_id", strC);
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        lVarArr[2] = new oh5.l("behaviour_session_id", strYa);
        Context context2 = s0Var.itemView.getContext();
        FinderProfileUI finderProfileUI = context2 instanceof FinderProfileUI ? (FinderProfileUI) context2 : null;
        lVarArr[3] = new oh5.l("comment_scene", Integer.valueOf(finderProfileUI != null ? finderProfileUI.getA() : 32));
        lVarArr[4] = new oh5.l("finder_username", username);
        lVarArr[5] = new oh5.l("profile_tab_name", s0Var.f20431e.getResources().getString(R.string.f0d));
        nj2.c cVar = this.f98934b;
        lVarArr[6] = new oh5.l("listenid", cVar.f311859d.f403761d);
        lVarArr[7] = new oh5.l("profile_tab_type", 3);
        h54 h54Var = cVar.f311859d.B;
        if (h54Var != null && (str2 = h54Var.f400543d) != null) {
            str3 = str2;
        }
        lVarArr[8] = new oh5.l("feedid", str3);
        return ph5.c1.j(lVarArr);
    }
}
