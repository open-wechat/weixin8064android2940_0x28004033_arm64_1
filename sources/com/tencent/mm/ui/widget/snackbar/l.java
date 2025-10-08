package com.tencent.mm.ui.widget.snackbar;

import android.content.res.Resources;
import android.view.animation.Animation;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes9.dex */
public class l implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnackContainer f199068a;

    public l(SnackContainer snackContainer) {
        this.f199068a = snackContainer;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) throws Resources.NotFoundException {
        h hVar;
        SnackContainer snackContainer = this.f199068a;
        snackContainer.removeAllViews();
        Queue queue = snackContainer.f199047d;
        if (!queue.isEmpty() && (hVar = ((n) ((LinkedList) queue).poll()).f199075e) != null) {
            j.f199065a = false;
            hVar.onHide();
        }
        if (queue.isEmpty()) {
            snackContainer.setVisibility(8);
        } else {
            snackContainer.b((n) ((LinkedList) queue).peek(), false);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        SnackContainer snackContainer = this.f199068a;
        if (snackContainer.f199047d.isEmpty()) {
            return;
        }
        Queue queue = snackContainer.f199047d;
        if (((LinkedList) queue).peek() == null || ((n) ((LinkedList) queue).peek()).f199075e == null) {
            return;
        }
        j.f199065a = false;
        ((n) ((LinkedList) queue).peek()).f199075e.a();
    }
}
