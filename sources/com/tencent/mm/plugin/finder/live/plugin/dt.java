package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class dt implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bu f106439d;

    public dt(bu buVar) {
        this.f106439d = buVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveKTVMemberListPlugin$initListener$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        bu buVar = this.f106439d;
        if (buVar.f106151q.getLiveRole() == 1) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.i4 i4Var = yc2.i4.A;
            yc2.i3 i3Var = yc2.i3.f433986e;
            pp2.qa.L6(qaVar, i4Var, String.valueOf(2), null, 4, null);
        } else if (buVar.f106151q.getLiveRole() == 0) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Ad(yc2.m4.f434144s, "", 0);
        }
        intent.putExtra("rawUrl", "https://support.weixin.qq.com/cgi-bin/mmsupport-bin/newreadtemplate?t=support/we-coin/protocol/index");
        qb2.dd ddVarV0 = buVar.V0();
        if (ddVarV0 != null) {
            Context context = buVar.R0().getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            qb2.dd.e(ddVarV0, context, intent, null, 4, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveKTVMemberListPlugin$initListener$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
