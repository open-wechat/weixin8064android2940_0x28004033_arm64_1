package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.ViewParent;

/* loaded from: classes2.dex */
public final class a90 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f125728d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a90(di5.l lVar) {
        super(1);
        this.f125728d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xm2.o9 it = (xm2.o9) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (((Boolean) this.f125728d.invoke(it)).booleanValue()) {
            boolean z16 = it.getParentView() instanceof xm2.h9;
            boolean zIsPlaying = it.isPlaying();
            it.setVideoViewFocused(false);
            if (z16) {
                ViewParent parentView = it.getParentView();
                kotlin.jvm.internal.o.e(parentView, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.video.IFinderMediaViewLayout");
                xm2.h9.c((xm2.h9) parentView, false, 1, null);
            }
            if (zIsPlaying) {
                it.pause();
            }
        }
        return Boolean.FALSE;
    }
}
