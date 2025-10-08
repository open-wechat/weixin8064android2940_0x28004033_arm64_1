package com.tencent.mm.pluginsdk.ui.tools;

import android.view.animation.Animation;
import android.widget.FrameLayout;

/* loaded from: classes10.dex */
public final class e1 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DropdownListView f181140a;

    public e1(DropdownListView dropdownListView) {
        this.f181140a = dropdownListView;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        DropdownListView dropdownListView = this.f181140a;
        FrameLayout frameLayout = dropdownListView.f180920d;
        kotlin.jvm.internal.o.d(frameLayout);
        frameLayout.setVisibility(8);
        dropdownListView.f180923g = false;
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
