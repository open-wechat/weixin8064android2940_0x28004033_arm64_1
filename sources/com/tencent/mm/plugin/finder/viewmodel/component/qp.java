package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;

/* loaded from: classes2.dex */
public final class qp implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.convert.hk f127522d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderImmersiveVideoUIC f127523e;

    public qp(com.tencent.mm.plugin.finder.convert.hk hkVar, FinderImmersiveVideoUIC finderImmersiveVideoUIC) {
        this.f127522d = hkVar;
        this.f127523e = finderImmersiveVideoUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderImmersiveVideoUIC finderImmersiveVideoUIC = this.f127523e;
        c75.s0 s0Var = finderImmersiveVideoUIC.f125587q;
        if (s0Var == null) {
            kotlin.jvm.internal.o.o("holder");
            throw null;
        }
        this.f127522d.j0(s0Var);
        c75.s0 s0Var2 = finderImmersiveVideoUIC.f125587q;
        if (s0Var2 == null) {
            kotlin.jvm.internal.o.o("holder");
            throw null;
        }
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) s0Var2.n(R.id.e_k);
        finderVideoLayout.setSelectedToPlay(true);
        finderVideoLayout.setReuseSamePlayer(true);
        finderVideoLayout.setThumbShowCallback(new op(finderImmersiveVideoUIC));
        finderVideoLayout.s(new pp(finderImmersiveVideoUIC));
        xm2.h9.d(finderVideoLayout, 0, null, null, 7, null);
        xm2.o9 videoView = finderVideoLayout.getVideoView();
        FinderThumbPlayerProxy finderThumbPlayerProxy = videoView instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView : null;
        Object renderView = finderThumbPlayerProxy != null ? finderThumbPlayerProxy.getRenderView() : null;
        finderImmersiveVideoUIC.f125579f = renderView instanceof View ? (View) renderView : null;
    }
}
