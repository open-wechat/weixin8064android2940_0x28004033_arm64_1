package com.tencent.mm.pluginsdk.ui.tools;

import android.view.animation.Animation;

/* loaded from: classes10.dex */
public class f1 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FileSelectorFolderView f181165a;

    public f1(FileSelectorFolderView fileSelectorFolderView) {
        this.f181165a = fileSelectorFolderView;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        FileSelectorFolderView fileSelectorFolderView = this.f181165a;
        fileSelectorFolderView.f180925d.setVisibility(8);
        fileSelectorFolderView.f180928g = false;
        fileSelectorFolderView.f180929h = false;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
