package com.tencent.mm.plugin.finder.convert;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.profile.uic.FinderProfileAllLayoutUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.Map;

/* loaded from: classes2.dex */
public final class lq implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98293a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kj2.a f98294b;

    public lq(c75.s0 s0Var, kj2.a aVar) {
        this.f98293a = s0Var;
        this.f98294b = aVar;
    }

    @Override // tq1.a
    public final Map b(String str) {
        String str2;
        String str3;
        String str4;
        Intent intent;
        String stringExtra;
        c75.s0 s0Var = this.f98293a;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        oh5.l[] lVarArr = new oh5.l[7];
        String str5 = "";
        if (jzVar == null || (str2 = jzVar.f126836q) == null) {
            str2 = "";
        }
        lVarArr[0] = new oh5.l("finder_tab_context_id", str2);
        if (jzVar == null || (str3 = jzVar.f126832o) == null) {
            str3 = "";
        }
        lVarArr[1] = new oh5.l("finder_context_id", str3);
        if (jzVar == null || (str4 = jzVar.f126833p) == null) {
            str4 = "";
        }
        lVarArr[2] = new oh5.l("behaviour_session_id", str4);
        lVarArr[3] = new oh5.l("comment_scene", Integer.valueOf(jzVar != null ? jzVar.f126830m : 0));
        Context context2 = s0Var.f20431e;
        Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
        if (activity != null && (intent = activity.getIntent()) != null && (stringExtra = intent.getStringExtra("finder_username")) != null) {
            str5 = stringExtra;
        }
        lVarArr[4] = new oh5.l("finder_username", str5);
        com.tencent.mm.plugin.finder.profile.uic.k0 k0Var = FinderProfileAllLayoutUIC.f116492v;
        Context context3 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        lVarArr[5] = new oh5.l("profile_more_tab", k0Var.a(context3, this.f98294b.f290566d));
        lVarArr[6] = new oh5.l("profile_tab_name", s0Var.f20431e.getResources().getString(R.string.ey7));
        return ph5.c1.j(lVarArr);
    }
}
