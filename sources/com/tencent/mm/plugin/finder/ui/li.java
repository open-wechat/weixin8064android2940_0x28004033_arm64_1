package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.Map;
import wq4.cd2;

/* loaded from: classes2.dex */
public final class li implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f121791a;

    public li(FinderShareFeedRelUI finderShareFeedRelUI) {
        this.f121791a = finderShareFeedRelUI;
    }

    @Override // tq1.a
    public final Map b(String str) {
        String string;
        FinderShareFeedRelUI finderShareFeedRelUI = this.f121791a;
        Intent intent = finderShareFeedRelUI.getIntent();
        String strValueOf = String.valueOf(intent != null ? intent.getStringExtra("key_extra_info") : null);
        if (ym5.l.e(strValueOf)) {
            strValueOf = rz.m.f350841a;
        }
        long longExtra = finderShareFeedRelUI.getIntent().getLongExtra("feed_object_id", 0L);
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3 f3Var = (fk2.f3) mVarC;
        AppCompatActivity context = finderShareFeedRelUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        fk2.s5 s5VarRd = f3Var.Rd(longExtra, jzVar != null ? jzVar.f126830m : 0, null);
        cd2 cd2Var = s5VarRd != null ? s5VarRd.f230623a : null;
        oh5.l[] lVarArr = new oh5.l[9];
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        String strR = "";
        if (strYa == null) {
            strYa = "";
        }
        lVarArr[0] = new oh5.l("behaviour_session_id", strYa);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        lVarArr[1] = new oh5.l("finder_context_id", strC);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strD = fx1.b.d();
        if (strD == null) {
            strD = "";
        }
        lVarArr[2] = new oh5.l("finder_tab_context_id", strD);
        lVarArr[3] = new oh5.l("extra_info", strValueOf);
        AppCompatActivity context2 = finderShareFeedRelUI.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        lVarArr[4] = new oh5.l("comment_scene", Integer.valueOf(((jz) d05.z.f207384a.a(context2).a(jz.class)).f126830m));
        Intent intent2 = finderShareFeedRelUI.getIntent();
        lVarArr[5] = new oh5.l("enter_source_info", String.valueOf(intent2 != null ? intent2.getStringExtra("key_enter_source_info") : null));
        lVarArr[6] = new oh5.l("pagein_feedid", ah0.v.t(longExtra));
        String stringExtra = finderShareFeedRelUI.getIntent().getStringExtra("key_firstFeedSessionBuffer");
        if (stringExtra == null) {
            stringExtra = "";
        }
        lVarArr[7] = new oh5.l("session_buffer", stringExtra);
        if (cd2Var != null && (string = cd2Var.getString(5)) != null) {
            strR = wk5.i0.r(string, ",", ";", false);
        }
        lVarArr[8] = new oh5.l("client_udf_kv", strR);
        return ph5.c1.j(lVarArr);
    }
}
