package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.Map;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class u0 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ug2.n f115015a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f115016b;

    public u0(ug2.n nVar, c75.s0 s0Var) {
        this.f115015a = nVar;
        this.f115016b = s0Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        long j16;
        oh5.l[] lVarArr = new oh5.l[5];
        jp1 liveInfo = this.f115015a.getFeedObject().getLiveInfo();
        if (liveInfo != null && liveInfo.getInteger(2) == 1) {
            yc2.s1 s1Var = yc2.s1.f434493e;
            j16 = 1;
        } else {
            yc2.s1 s1Var2 = yc2.s1.f434493e;
            j16 = 2;
        }
        lVarArr[0] = new oh5.l("live_enter_status", Long.valueOf(j16));
        Context context = this.f115016b.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        lVarArr[1] = new oh5.l("behaviour_session_id", jzVar != null ? jzVar.f126833p : null);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        lVarArr[2] = new oh5.l("finder_context_id", fx1.b.c());
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        lVarArr[3] = new oh5.l("finder_tab_context_id", fx1.b.d());
        lVarArr[4] = new oh5.l("share_username", "");
        return ph5.c1.j(lVarArr);
    }
}
