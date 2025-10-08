package com.tencent.mm.pluginsdk.ui.tools;

import android.view.animation.Animation;

/* loaded from: classes10.dex */
public final class d1 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DropdownListView f181124a;

    public d1(DropdownListView dropdownListView) {
        this.f181124a = dropdownListView;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        DropdownListView dropdownListView = this.f181124a;
        dropdownListView.f180923g = true;
        dropdownListView.f180924h = false;
        if (dropdownListView.getMOnItemStateChanged() != null) {
            kotlin.jvm.internal.o.d(dropdownListView.getMOnItemStateChanged());
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}
