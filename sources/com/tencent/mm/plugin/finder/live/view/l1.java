package com.tencent.mm.plugin.finder.live.view;

import android.view.KeyEvent;
import android.view.View;
import io.flutter.embedding.engine.renderer.RenderSurface;

/* loaded from: classes3.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveAnchorDataPanelView f110081d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(FinderLiveAnchorDataPanelView finderLiveAnchorDataPanelView) {
        super(1);
        this.f110081d = finderLiveAnchorDataPanelView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        KeyEvent.Callback it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (it instanceof RenderSurface) {
            this.f110081d.f109406h = (RenderSurface) it;
        }
        return oh5.f0.f319900a;
    }
}
