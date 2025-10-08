package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.plugin.finder.live.view.FinderMaxSizeLayout;

/* loaded from: classes3.dex */
public final class se implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf f108256d;

    public se(vf vfVar) {
        this.f108256d = vfVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        vf vfVar = this.f108256d;
        boolean zV0 = vfVar.v0();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "onCardVisibleLiveData, visible = " + bool + ", isLandscape = " + zV0, null);
        if (zV0) {
            return;
        }
        kotlin.jvm.internal.o.d(bool);
        boolean zBooleanValue = bool.booleanValue();
        FinderMaxSizeLayout finderMaxSizeLayout = vfVar.f108695w;
        if (zBooleanValue) {
            finderMaxSizeLayout.setMaxWidth(com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).x - vf.f108678s1);
            finderMaxSizeLayout.requestLayout();
        } else {
            finderMaxSizeLayout.setMaxWidth(0);
            finderMaxSizeLayout.requestLayout();
        }
        ah0.v.V(new re(vfVar));
    }
}
