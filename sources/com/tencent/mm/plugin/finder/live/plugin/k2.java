package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.k21;
import wq4.rv1;
import wq4.sv1;

/* loaded from: classes.dex */
public final class k2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f107121d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l3 f107122e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(m82.h hVar, Continuation continuation, l3 l3Var) {
        super(2, continuation);
        this.f107121d = hVar;
        this.f107122e = l3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k2(this.f107121d, continuation, this.f107122e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        k2 k2Var = (k2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        k2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        rv1 rv1Var;
        LinkedList list;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        k21 k21Var = (k21) ((m82.i) this.f107121d).f303345b;
        sv1 sv1Var = (sv1) k21Var.getCustom(4);
        if (sv1Var == null || (list = sv1Var.getList(0)) == null || (rv1Var = (rv1) ph5.n0.X(list)) == null) {
            rv1Var = (rv1) k21Var.getCustom(1);
        }
        l3 l3Var = this.f107122e;
        View view = l3Var.B;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$prepareNoticePanel$1$invokeSuspend$$inlined$success$default$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$prepareNoticePanel$1$invokeSuspend$$inlined$success$default$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        StringBuilder sb6 = new StringBuilder("prepareNoticePanel: noticeId=");
        sb6.append(rv1Var != null ? rv1Var.getString(4) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", sb6.toString(), null);
        if (rv1Var == null) {
            l3Var.B.setOnClickListener(null);
            l3Var.C.setVisibility(0);
            View view2 = l3Var.D;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$prepareNoticePanel$1$invokeSuspend$$inlined$success$default$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$prepareNoticePanel$1$invokeSuspend$$inlined$success$default$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            l3Var.E.setText(l3Var.f106919f.getContext().getResources().getString(R.string.f47345mi2));
            l3Var.C.setOnClickListener(new h2(l3Var));
            yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
            String username = ((zd2.v0) l3Var.P0(zd2.v0.class)).f444185n;
            long j16 = ((zd2.x0) l3Var.P0(zd2.x0.class)).f444317q.getLong(0);
            p0Var.getClass();
            kotlin.jvm.internal.o.g(username, "username");
            HashMap map = new HashMap();
            map.put("finder_username", username);
            map.put("liveId", String.valueOf(j16));
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.r1 r1Var = yc2.r1.U1;
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            String strC = fx1.b.c();
            if (strC == null) {
                strC = "";
            }
            pp2.qa.w4(qaVar, r1Var, map, strC, "1002", null, null, false, 112, null);
            com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "#reportLiveEndLiveCreateNextNoticeExposed report23057, liveid = " + ((String) map.get("liveId")), null);
        } else {
            com.tencent.mm.plugin.finder.assist.z3.f97244a.a("", "", "", "notice_show", "");
            l3Var.C.setVisibility(8);
            View view3 = l3Var.D;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$prepareNoticePanel$1$invokeSuspend$$inlined$success$default$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$prepareNoticePanel$1$invokeSuspend$$inlined$success$default$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            l3Var.E.setText(md2.j4.t(md2.j4.f304079a, rv1Var, R.string.csf, false, false, true, 12, null));
            l3Var.B.setOnClickListener(new i2(l3Var, rv1Var));
        }
        l3Var.M1(true);
        return oh5.f0.f319900a;
    }
}
