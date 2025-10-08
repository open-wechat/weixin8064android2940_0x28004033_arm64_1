package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.view.View;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class iq implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f107023d;

    public iq(nr nrVar) {
        this.f107023d = nrVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPlugin$initRoleAvatarView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((yc2.p0) mVarC).Jd(2, 9, null);
        bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        ((yc2.p0) mVarC2).Rb(29, null);
        y62.ec ecVar = (y62.ec) this.f107023d.T0(y62.ec.class);
        if (ecVar != null) {
            ecVar.N3(true, new oh5.l(30, null), 6);
        }
        bv4.m mVarC3 = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC3;
        yc2.q3 q3Var = yc2.q3.f434381s2;
        lf0.g gVar = new lf0.g();
        gVar.h("type", "2");
        gVar.h(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "2");
        yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPlugin$initRoleAvatarView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
