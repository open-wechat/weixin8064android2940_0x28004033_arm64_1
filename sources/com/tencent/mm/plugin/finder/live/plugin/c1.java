package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;
import wq4.jp1;
import wq4.nf1;

/* loaded from: classes.dex */
public final class c1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f106179d;

    public c1(l3 l3Var) {
        this.f106179d = l3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l3 l3Var = this.f106179d;
        xd2.b bVar = l3Var.S;
        if (bVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.LiveAnchorAfterPlugin", "onClickReplayBtn:info is null, returning", null);
        } else if (bVar.f422625p == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", "onClickReplayBtn:replayPrivilege is false", null);
        } else {
            jp1 jp1Var = bVar.f422629t;
            if (jp1Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.LiveAnchorAfterPlugin", "onClickReplayBtn.liveInfo is null", null);
            } else {
                Integer numValueOf = Integer.valueOf(jp1Var.getInteger(31));
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", "onClickReplayBtn:Current replay status: " + numValueOf, null);
                if (numValueOf != null && numValueOf.intValue() == 1) {
                    ld2.u.n(l3Var, null, null, new t1(l3Var, bVar, null), 3, null);
                } else if (numValueOf != null && numValueOf.intValue() == 0) {
                    l3Var.H1(bVar);
                } else if (numValueOf != null && numValueOf.intValue() == 3) {
                    nf1 nf1Var = bVar.f422630u;
                    if ((nf1Var != null ? nf1Var.getInteger(0) : 0) != 0) {
                        ld2.u.n(l3Var, null, null, new r2(l3Var, new u1(bVar, l3Var), null), 3, null);
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
