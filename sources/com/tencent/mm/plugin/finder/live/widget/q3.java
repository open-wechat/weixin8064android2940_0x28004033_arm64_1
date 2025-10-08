package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class q3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s3 f112887d;

    public q3(s3 s3Var) {
        this.f112887d = s3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchoMusicEntranceWidget$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.j5((pp2.qa) mVarC, yc2.q1.Q, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
        p3 p3Var = p3.f112779d;
        s3 s3Var = this.f112887d;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = s3Var.f113109f;
        boolean z16 = ((zd2.v0) iVar.P0(zd2.v0.class)).P4;
        boolean z17 = di0.b.T1 != null;
        boolean zO = ((zd2.x0) iVar.P0(zd2.x0.class)).M3() ? ((zd2.g2) iVar.P0(zd2.g2.class)).f443795q : rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_ACCOUNT_LIVE_HAS_SING_SONG_ABILITY_SETTING_BOOLEAN_SYNC, false);
        boolean z18 = ((Number) x52.nl.f420402a.j().p()).intValue() == 1;
        boolean z19 = zO || z18;
        md2.k4 k4Var = md2.k4.f304092a;
        boolean z26 = k4Var.M(iVar.S0()) && k4Var.A1();
        aj0.c cVar = s3Var.f113108e;
        if (z17) {
            if (z16) {
                if (z19 && z26) {
                    com.tencent.mm.plugin.finder.live.plugin.o8 o8Var = (com.tencent.mm.plugin.finder.live.plugin.o8) iVar.W0(com.tencent.mm.plugin.finder.live.plugin.o8.class);
                    if (o8Var != null) {
                        o8Var.u1(p3Var);
                    }
                } else if (z19) {
                    k72.f fVar = (k72.f) iVar.T0(k72.f.class);
                    if (fVar != null) {
                        fVar.T3();
                    }
                } else {
                    aj0.c.e(cVar, aj0.b.f3759g2, null, 2, null);
                }
            } else if (z19) {
                k72.f fVar2 = (k72.f) iVar.T0(k72.f.class);
                if (fVar2 != null) {
                    fVar2.T3();
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(s3Var.f113110g, "error in, checkVisible enableSingSongListFromBack: " + zO + ", enableSwitch: " + z18 + ", isGameLive: " + z16 + ", isSecond: " + z17, null);
                com.tencent.mm.plugin.finder.live.plugin.o8 o8Var2 = (com.tencent.mm.plugin.finder.live.plugin.o8) iVar.W0(com.tencent.mm.plugin.finder.live.plugin.o8.class);
                if (o8Var2 != null) {
                    o8Var2.u1(p3Var);
                }
            }
        } else if (z19 && z26) {
            com.tencent.mm.plugin.finder.live.plugin.o8 o8Var3 = (com.tencent.mm.plugin.finder.live.plugin.o8) iVar.W0(com.tencent.mm.plugin.finder.live.plugin.o8.class);
            if (o8Var3 != null) {
                o8Var3.u1(p3Var);
            }
        } else if (z19) {
            k72.f fVar3 = (k72.f) iVar.T0(k72.f.class);
            if (fVar3 != null) {
                fVar3.T3();
            }
        } else {
            aj0.c.e(cVar, aj0.b.f3759g2, null, 2, null);
        }
        s3Var.getClass();
        JSONObject jSONObject = new JSONObject();
        yc2.q2[] q2VarArr = yc2.q2.f434343d;
        jSONObject.put("type", 11);
        bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        pp2.qa.L6((pp2.qa) mVarC2, yc2.i4.C, jSONObject.toString(), null, 4, null);
        xc2.e.b(xc2.e.f422337a, s3Var.f113113m, false, false, 6, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchoMusicEntranceWidget$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
