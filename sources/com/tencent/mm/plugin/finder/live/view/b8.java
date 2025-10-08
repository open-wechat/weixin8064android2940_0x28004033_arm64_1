package com.tencent.mm.plugin.finder.live.view;

import com.tencent.mm.R;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class b8 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveMiniView f109805d;

    public b8(FinderLiveMiniView finderLiveMiniView) {
        this.f109805d = finderLiveMiniView;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        qb2.dd ddVarK;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        FinderLiveMiniView finderLiveMiniView = this.f109805d;
        com.tencent.mm.sdk.platformtools.m2.j(finderLiveMiniView.getTAG(), "switch audio only mode to " + zBooleanValue + " from mini window", null);
        finderLiveMiniView.f109670n.setImageResource(zBooleanValue ? R.raw.icons_eyes_on_filled : R.raw.icons_filled_mini_win_ear);
        tb2.e eVar = tb2.e.f363001m;
        if (eVar != null && (ddVarK = qb2.nc.f334681a.k(eVar)) != null) {
            if (((qb2.e4) ddVarK).s(zBooleanValue, true)) {
                finderLiveMiniView.b(zBooleanValue, false);
            } else {
                com.tencent.mm.sdk.platformtools.m2.s(finderLiveMiniView.getTAG(), "cdn switch audio only to " + zBooleanValue + " failed. Could because cdn failure or that the user is already in the target mode", null);
            }
        }
        return oh5.f0.f319900a;
    }
}
