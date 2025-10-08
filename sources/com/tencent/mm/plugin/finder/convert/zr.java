package com.tencent.mm.plugin.finder.convert;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import java.util.Map;

/* loaded from: classes2.dex */
public final class zr implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ View f99423a;

    /* renamed from: b */
    public final /* synthetic */ as f99424b;

    /* renamed from: c */
    public final /* synthetic */ int f99425c;

    /* renamed from: d */
    public final /* synthetic */ sf2.n1 f99426d;

    public zr(View view, as asVar, int i16, sf2.n1 n1Var) {
        this.f99423a = view;
        this.f99424b = asVar;
        this.f99425c = i16;
        this.f99426d = n1Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        Intent intent;
        oh5.l[] lVarArr = new oh5.l[4];
        Activity activityA = mt4.a.a(this.f99423a.getContext());
        String stringExtra = (activityA == null || (intent = activityA.getIntent()) == null) ? null : intent.getStringExtra("finder_username");
        if (stringExtra == null) {
            stringExtra = "";
        }
        lVarArr[0] = new oh5.l("finderuin", stringExtra);
        lVarArr[1] = new oh5.l("report_session_id", this.f99424b.f97396e);
        lVarArr[2] = new oh5.l(oa.b.INDEX, String.valueOf(this.f99425c));
        gf5.m4 m4Var = this.f99426d.f355481d;
        String str2 = m4Var.hasFieldNumber(50) ? m4Var.Z : "";
        lVarArr[3] = new oh5.l("action_info", str2 != null ? str2 : "");
        return ph5.c1.j(lVarArr);
    }
}
