package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.Animator;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public final class nt extends z22.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bu f127224d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f127225e;

    public nt(bu buVar, FrameLayout frameLayout) {
        this.f127224d = buVar;
        this.f127225e = frameLayout;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        es esVar = this.f127224d.f125895i;
        if (esVar != null) {
            esVar.b(false);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "realPopupFlutterSurvey Animation ended, flutter visible = " + this.f127225e.getVisibility() + ' ', null);
    }
}
