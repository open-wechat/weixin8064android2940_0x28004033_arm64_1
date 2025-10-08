package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.view.View;

/* loaded from: classes3.dex */
public final class cu implements View.OnLayoutChangeListener {

    /* renamed from: d */
    public final /* synthetic */ eu f106276d;

    public cu(eu euVar) {
        this.f106276d = euVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) throws Resources.NotFoundException {
        if (i16 == i26 && i17 == i27 && i18 == i28 && i19 == i29) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLeftBubbleAreaPlugin", "addOnLayoutChangeListener change", null);
        eu euVar = this.f106276d;
        euVar.getClass();
        ah0.v.V(new du(euVar));
        euVar.f106566p.d();
    }
}
