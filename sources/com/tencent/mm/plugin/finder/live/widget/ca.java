package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.plugin.finder.live.view.FinderLiveCameraOptMakeupSubDetailsView;
import com.tencent.mm.plugin.finder.live.view.FinderLiveCameraOptMakeupView;

/* loaded from: classes3.dex */
public final class ca extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ fa f111422d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca(fa faVar) {
        super(0);
        this.f111422d = faVar;
    }

    @Override // di5.a
    public Object invoke() {
        fa faVar = this.f111422d;
        FinderLiveCameraOptMakeupView finderLiveCameraOptMakeupView = faVar.f111788d;
        if (finderLiveCameraOptMakeupView != null) {
            finderLiveCameraOptMakeupView.setVisibility(0);
        }
        FinderLiveCameraOptMakeupSubDetailsView finderLiveCameraOptMakeupSubDetailsView = faVar.f111791g;
        if (finderLiveCameraOptMakeupSubDetailsView != null) {
            finderLiveCameraOptMakeupSubDetailsView.setVisibility(8);
        }
        return oh5.f0.f319900a;
    }
}
