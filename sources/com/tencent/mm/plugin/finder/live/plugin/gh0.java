package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class gh0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hh0 f106750d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.w2 f106751e;

    public gh0(hh0 hh0Var, com.tencent.mm.plugin.finder.view.w2 w2Var) {
        this.f106750d = hh0Var;
        this.f106751e = w2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        Object next;
        cc2.p8 p8Var;
        cc2.e8 e8Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorOnlyAudioModePlugin$showNetWorkHalf$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.q3 q3Var = yc2.q3.R1;
        lf0.g gVar = new lf0.g();
        gVar.h("type", "4");
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        yc2.p0.Ma(p0Var, q3Var, wk5.i0.r(string, ",", ";", false), 0L, null, null, null, null, null, 252, null);
        hh0 hh0Var = this.f106750d;
        List list = ((zd2.d4) hh0Var.P0(zd2.d4.class)).f443714w;
        kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
        synchronized (list) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (com.tencent.mm.sdk.platformtools.x8.D0(((xd2.p) next).f422719a, ((zd2.v0) hh0Var.P0(zd2.v0.class)).k5())) {
                        break;
                    }
                }
            }
        }
        boolean z16 = next != null;
        boolean zP4 = ((zd2.d4) hh0Var.P0(zd2.d4.class)).p4();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorOnlyAudioModePlugin", "showCustomerVideoLevel linking:" + z16 + ",linkWait:" + zP4, null);
        if (z16 || zP4) {
            tw4.u7.b(hh0Var.f3734d.getContext(), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.egv));
        } else {
            boolean z17 = ((zd2.v0) hh0Var.P0(zd2.v0.class)).L4 != 0;
            boolean zS = com.tencent.mm.sdk.platformtools.w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a);
            if (z17 || !zS) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorOnlyAudioModePlugin", "anchor pause live:" + z17 + ",networkEnable:" + zS + '!', null);
                tw4.u7.b(hh0Var.f3734d.getContext(), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.egu));
            } else {
                vh0.r rVarC = com.tencent.mm.plugin.finder.live.widget.xy.f113660f.c(z16);
                y62.xu xuVar = (y62.xu) hh0Var.T0(y62.xu.class);
                if (xuVar != null && (p8Var = xuVar.f432198q) != null && (e8Var = p8Var.f22525f) != null) {
                    if (e8Var.f22211l == null) {
                        Context context = hh0Var.f3734d.getContext();
                        kotlin.jvm.internal.o.f(context, "getContext(...)");
                        e8Var.f22211l = new com.tencent.mm.plugin.finder.live.widget.xy(context, hh0Var.S0());
                    }
                    com.tencent.mm.plugin.finder.live.widget.xy xyVar = e8Var.f22211l;
                    if (xyVar != null) {
                        xyVar.f113664d = rVarC;
                    }
                    if (xyVar != null) {
                        xyVar.b(hh0Var.v0(), 2);
                    }
                }
            }
        }
        this.f106751e.h();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorOnlyAudioModePlugin$showNetWorkHalf$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
