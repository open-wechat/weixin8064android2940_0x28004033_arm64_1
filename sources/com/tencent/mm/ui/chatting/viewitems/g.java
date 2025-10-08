package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes9.dex */
public final class g extends ym.a {

    /* renamed from: d */
    public final /* synthetic */ j f191063d;

    public g(j jVar) {
        this.f191063d = jVar;
    }

    @Override // ym.l
    public void G() {
        ym.j jVar;
        j jVar2 = this.f191063d;
        View view = jVar2.f191538y;
        View viewFindViewWithTag = view != null ? view.findViewWithTag("fluent_view_tag") : null;
        if (viewFindViewWithTag != null) {
            com.tencent.mm.sdk.platformtools.m2.j("ChatingItemAppMsgFinderLiveFeed", "onChattingExitAnimEnd detach fluent view " + viewFindViewWithTag + " feedId: " + jVar2.f191539z, null);
            if (jVar2.f191539z == 0) {
                View view2 = jVar2.f191538y;
                ViewGroup viewGroup = view2 instanceof ViewGroup ? (ViewGroup) view2 : null;
                if (viewGroup != null) {
                    viewGroup.removeView(viewFindViewWithTag);
                }
            } else {
                pp2.d7 d7Var = (pp2.d7) bv4.n0.c(pp2.d7.class);
                long j16 = jVar2.f191539z;
                ((dz0.m7) d7Var).getClass();
                y72.m mVar = y72.m.f432745a;
                y72.r rVarH = mVar.h(j16, true);
                if (rVarH != null) {
                    rVarH.g();
                }
                ((dz0.m7) ((pp2.d7) bv4.n0.c(pp2.d7.class))).getClass();
                mVar.d();
            }
        }
        nx4.c cVar = jVar2.f191537x;
        if (cVar == null || (jVar = (ym.j) cVar.f315255c.a(ym.j.class)) == null) {
            return;
        }
        ((com.tencent.mm.ui.chatting.component.v3) jVar).c(this);
    }
}
