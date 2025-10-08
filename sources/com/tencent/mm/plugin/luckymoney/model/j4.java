package com.tencent.mm.plugin.luckymoney.model;

import android.view.animation.AlphaAnimation;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes10.dex */
public class j4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f136723d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f136724e;

    public j4(MMPAGView mMPAGView, String str) {
        this.f136723d = mMPAGView;
        this.f136724e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(500L);
        MMPAGView mMPAGView = this.f136723d;
        mMPAGView.startAnimation(alphaAnimation);
        alphaAnimation.setAnimationListener(new i4(this));
        mMPAGView.setPath(this.f136724e);
        mMPAGView.n();
        mMPAGView.d();
        mMPAGView.g();
        mMPAGView.setVisibility(0);
    }
}
