package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class s1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f108197d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f108198e;

    public s1(l3 l3Var, FinderJumpInfo finderJumpInfo) {
        this.f108197d = l3Var;
        this.f108198e = finderJumpInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$doShowGuide$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
        l3 l3Var = this.f108197d;
        String username = ((zd2.v0) l3Var.P0(zd2.v0.class)).f444185n;
        long j16 = ((zd2.x0) l3Var.P0(zd2.x0.class)).f444317q.getLong(0);
        FinderJumpInfo info = this.f108198e;
        String wording = info.getWording();
        p0Var.getClass();
        kotlin.jvm.internal.o.g(username, "username");
        HashMap map = new HashMap();
        map.put("finder_username", username);
        map.put("liveId", String.valueOf(j16));
        if (wording == null) {
            wording = "";
        }
        map.put("diagnosis_txt", wording);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.q1 q1Var = yc2.q1.f434301m2;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        pp2.qa.j5(qaVar, q1Var, map, strC == null ? "" : strC, "1002", null, null, false, 112, null);
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "report23057, liveid = " + ((String) map.get("liveid")), null);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        kotlin.jvm.internal.o.g(info, "info");
        y42.t2 t2Var = y42.t2.f429717a;
        y42.l0 l0Var = new y42.l0(info);
        l0Var.f429624n = 0;
        y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
        l3Var.R = System.currentTimeMillis();
        l3Var.E1(2);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$doShowGuide$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
