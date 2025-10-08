package com.tencent.mm.pluginsdk.ui.chat;

import android.view.animation.AccelerateDecelerateInterpolator;

/* loaded from: classes3.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f179984d;

    public e0(ChatFooter chatFooter) {
        this.f179984d = chatFooter;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f179984d.O3.animate().alpha(1.0f).setDuration(150L).setInterpolator(new AccelerateDecelerateInterpolator()).start();
    }
}
