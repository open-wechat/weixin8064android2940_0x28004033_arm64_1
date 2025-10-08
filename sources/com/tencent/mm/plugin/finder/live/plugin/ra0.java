package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.FollowUserEvent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes3.dex */
public final class ra0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ za0 f108078d;

    public ra0(za0 za0Var) {
        this.f108078d = za0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        oh5.f0 f0Var;
        ul2.t tVar;
        ul2.u uVar;
        qb2.pc pcVar;
        String strE;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveTitlePlugin$setFollowBtnState$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ac2.l.f2427a.b(ac2.a.f2358e);
        b32.g gVar = b32.h.f11556a;
        za0 za0Var = this.f108078d;
        b32.s1 s1VarB = gVar.b(((zd2.v0) za0Var.P0(zd2.v0.class)).f444185n);
        if (s1VarB != null) {
            za0Var.getClass();
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(((zd2.d) za0Var.P0(zd2.d.class)).f443677g, true);
            boolean z16 = d3VarN != null && d3VarN.u2();
            boolean zLb = ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).lb(s1VarB.G0());
            if (za0Var.C1()) {
                if (!z16) {
                    md2.k4 k4Var = md2.k4.f304092a;
                    Context context = za0Var.f109247r;
                    kotlin.jvm.internal.o.f(context, "context");
                    k4Var.R(context, za0Var.S0(), new da0(za0Var));
                    FollowUserEvent followUserEvent = new FollowUserEvent();
                    String str = ((zd2.d) za0Var.P0(zd2.d.class)).f443677g;
                    dl.yd ydVar = followUserEvent.f51691g;
                    ydVar.f214635a = str;
                    ydVar.f214636b = 4;
                    ydVar.f214637c = true;
                    followUserEvent.e();
                    if (za0Var.B.getVisibility() == 0) {
                        kotlinx.coroutines.q2 q2Var = za0Var.G;
                        if (!(q2Var != null && q2Var.a()) && za0Var.C1()) {
                            za0Var.G = ld2.u.n(za0Var, null, null, new ea0(za0Var, null), 3, null);
                        }
                    }
                }
            } else if (!zLb) {
                boolean zF = j42.r.f(s1VarB);
                if (((zd2.v0) za0Var.P0(zd2.v0.class)).x4().getInteger(2) == 3) {
                    Context context2 = za0Var.f106919f.getContext();
                    kotlin.jvm.internal.o.f(context2, "getContext(...)");
                    strE = np2.c.e(context2);
                } else {
                    strE = "";
                }
                String str2 = strE;
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTitlePlugin", "#followAnchor nickName:" + s1VarB.G0() + ", isPrivate:" + zF, null);
                bv4.m mVarC = bv4.n0.c(dz0.pa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                dz0.pa paVar = (dz0.pa) mVarC;
                Context context3 = za0Var.f3734d.getContext();
                kotlin.jvm.internal.o.f(context3, "getContext(...)");
                d05.z zVar = d05.z.f207384a;
                if (!(context3 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                al2 al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) ((pp2.k9) zVar.a((AppCompatActivity) context3).c(pp2.k9.class))).J3();
                String strO0 = s1VarB.O0();
                long j16 = ((zd2.x0) za0Var.P0(zd2.x0.class)).f444313m;
                qb2.dd ddVarV0 = za0Var.V0();
                dz0.pa.O8(paVar, al2VarJ3, strO0, 1, j16, zF, str2, ddVarV0 != null ? ((qb2.e4) ddVarV0).H(((zd2.x0) za0Var.P0(zd2.x0.class)).f444317q.getLong(0)) : null, 1, null, null, null, 1792, null);
                FollowUserEvent followUserEvent2 = new FollowUserEvent();
                String strO02 = s1VarB.O0();
                dl.yd ydVar2 = followUserEvent2.f51691g;
                ydVar2.f214635a = strO02;
                ydVar2.f214636b = 4;
                ydVar2.f214637c = true;
                followUserEvent2.e();
            }
            boolean zA = j42.r.a(s1VarB);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTitlePlugin", "followBtn click, nickName:" + s1VarB.G0() + ", isBlock" + zA, null);
            if (zA) {
                za0Var.u1(s1VarB.O0());
            }
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Wc(yc2.x1.f434682f, za0Var.C1());
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            za0Var.f109255z.setVisibility(8);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTitlePlugin", "no anchor finder contact ", null);
        }
        qb2.rc rcVar = qb2.rc.f334874a;
        long j17 = ((zd2.x0) za0Var.P0(zd2.x0.class)).f444317q.getLong(0);
        rj.l lVar = qb2.rc.f334875b;
        if (lVar.k(Long.valueOf(j17)) && (pcVar = (qb2.pc) lVar.get(Long.valueOf(j17))) != null) {
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            yc2.q1 q1Var = yc2.q1.f434285f;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("follow_icon_expose_condition_sessionid", pcVar.f334802b);
            pp2.qa.j5((pp2.qa) mVarC2, q1Var, linkedHashMap, null, null, null, null, false, 124, null);
        }
        if (((zd2.v0) za0Var.P0(zd2.v0.class)).C4() && (tVar = (ul2.t) za0Var.W0(ul2.t.class)) != null && (uVar = tVar.f374017r) != null) {
            uVar.a();
            uVar.c(2008);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTitlePlugin$setFollowBtnState$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
