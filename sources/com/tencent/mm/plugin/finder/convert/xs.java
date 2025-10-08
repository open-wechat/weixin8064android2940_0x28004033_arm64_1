package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI;
import java.util.Map;

/* loaded from: classes.dex */
public final class xs implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99272a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ nj2.e f99273b;

    public xs(c75.s0 s0Var, nj2.e eVar) {
        this.f99272a = s0Var;
        this.f99273b = eVar;
    }

    @Override // tq1.a
    public final Map b(String str) {
        String username;
        c75.s0 s0Var = this.f99272a;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.profile.uic.n2 n2Var = (com.tencent.mm.plugin.finder.profile.uic.n2) zVar.a((AppCompatActivity) context).e(com.tencent.mm.plugin.finder.profile.uic.n2.class);
        if (n2Var == null || (username = n2Var.getUsername()) == null) {
            username = "";
        }
        oh5.l[] lVarArr = new oh5.l[7];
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
        lVarArr[2] = new oh5.l("behaviour_session_id", strYa != null ? strYa : "");
        Context context2 = s0Var.itemView.getContext();
        FinderProfileUI finderProfileUI = context2 instanceof FinderProfileUI ? (FinderProfileUI) context2 : null;
        lVarArr[3] = new oh5.l("comment_scene", Integer.valueOf(finderProfileUI != null ? finderProfileUI.getA() : 32));
        lVarArr[4] = new oh5.l("finder_username", username);
        lVarArr[5] = new oh5.l("categoryid", this.f99273b.f311863d.f397934d);
        lVarArr[6] = new oh5.l("profile_tab_name", String.valueOf(s0Var.f20431e.getResources().getString(R.string.f0h)));
        return ph5.c1.j(lVarArr);
    }
}
