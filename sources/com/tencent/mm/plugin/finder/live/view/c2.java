package com.tencent.mm.plugin.finder.live.view;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.finder.live.widget.cn;
import com.tencent.mm.plugin.finder.live.widget.gn;
import com.tencent.mm.plugin.finder.live.widget.ln;
import com.tencent.mm.plugin.finder.live.widget.mn;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d2 f109816d;

    /* renamed from: e */
    public final /* synthetic */ tb2.e f109817e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(d2 d2Var, tb2.e eVar) {
        super(0);
        this.f109816d = d2Var;
        this.f109817e = eVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        View view;
        d2 d2Var = this.f109816d;
        if (!d2Var.f109855s) {
            d2Var.o(((zd2.v0) d2Var.getLiveData().a(zd2.v0.class)).I4);
        }
        int i16 = d2.f109846w;
        StringBuilder sb6 = new StringBuilder("onTimerUpdateData linkMicVisitorUserList:");
        tb2.e eVar = this.f109817e;
        sb6.append(eVar != null ? ((zd2.d4) eVar.a(zd2.d4.class)).f443698o : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveApplyLinkAnchorView", sb6.toString(), null);
        if (eVar != null) {
            boolean z16 = d2Var.f109856t;
            if (z16) {
                ja2.h0 h0Var = d2Var.f109848i;
                if (h0Var != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicAnchorWidget", "onUnBind() called", null);
                    h0Var.l();
                    int size = h0Var.f278843h.size();
                    ha2.c cVar = h0Var.F;
                    if (size > 0) {
                        cVar.c(false);
                    } else {
                        cVar.c(true);
                    }
                }
            } else {
                if (d2Var.f109855s && !z16 && (view = d2Var.f109851o) != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveApplyLinkAnchorView", "hideBattlePanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/FinderLiveApplyLinkAnchorView", "hideBattlePanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                gn gnVar = d2Var.f109852p;
                if (gnVar != null) {
                    gnVar.j();
                }
                cn cnVar = d2Var.f109853q;
                if (cnVar != null) {
                    cnVar.a();
                }
                mn mnVar = d2Var.f109854r;
                if (mnVar != null) {
                    mnVar.a();
                    qb2.dd ddVarK = qb2.nc.f334681a.k(mnVar.f112513d);
                    if (ddVarK != null) {
                        ((qb2.e4) ddVarK).B(null, mnVar.f112523q, new ln(mnVar));
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
