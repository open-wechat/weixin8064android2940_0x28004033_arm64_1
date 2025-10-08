package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.Map;

/* loaded from: classes2.dex */
public final class kf implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderNewStyleTimelineUI f104482a;

    public kf(FinderNewStyleTimelineUI finderNewStyleTimelineUI) {
        this.f104482a = finderNewStyleTimelineUI;
    }

    @Override // tq1.a
    public final Map b(String str) {
        FinderNewStyleTimelineUI finderNewStyleTimelineUI = this.f104482a;
        Intent intent = finderNewStyleTimelineUI.getIntent();
        String strValueOf = String.valueOf(intent != null ? intent.getStringExtra("key_extra_info") : null);
        if (ym5.l.e(strValueOf)) {
            strValueOf = rz.m.f350841a;
        }
        oh5.l[] lVarArr = new oh5.l[9];
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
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
        Intent intent2 = finderNewStyleTimelineUI.getIntent();
        lVarArr[4] = new oh5.l("enter_source_info", String.valueOf(intent2 != null ? intent2.getStringExtra("key_enter_source_info") : null));
        AppCompatActivity context = finderNewStyleTimelineUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        lVarArr[5] = new oh5.l("comment_scene", Integer.valueOf(((jz) d05.z.f207384a.a(context).a(jz.class)).f126830m));
        lVarArr[6] = new oh5.l("finder_username", k12.b.f285577e.m0());
        lVarArr[7] = new oh5.l("pagein_feedid", ah0.v.t(finderNewStyleTimelineUI.getIntent().getLongExtra("feed_object_id", 0L)));
        String stringExtra = finderNewStyleTimelineUI.getIntent().getStringExtra("key_firstFeedSessionBuffer");
        lVarArr[8] = new oh5.l("session_buffer", stringExtra != null ? stringExtra : "");
        return ph5.c1.j(lVarArr);
    }
}
