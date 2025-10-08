package com.tencent.mm.plugin.finder.live.plugin;

import android.widget.FrameLayout;
import com.tencent.mm.particles.ConfettiSurfaceRenderView;

/* loaded from: classes3.dex */
public final class vu implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ av f108773d;

    public vu(av avVar) {
        this.f108773d = avVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        av avVar = this.f108773d;
        com.tencent.mm.sdk.platformtools.m2.j(avVar.f106017p, "[liveBubbleShowStatusLiveData] " + bool, null);
        kotlin.jvm.internal.o.d(bool);
        int i16 = bool.booleanValue() ? 8 : 0;
        ((FrameLayout) ((oh5.n) avVar.f106020s).getValue()).setVisibility(i16);
        avVar.v1().setVisibility(i16);
        ConfettiSurfaceRenderView confettiSurfaceRenderView = avVar.f106022u;
        if (confettiSurfaceRenderView == null) {
            return;
        }
        confettiSurfaceRenderView.setVisibility(i16);
    }
}
