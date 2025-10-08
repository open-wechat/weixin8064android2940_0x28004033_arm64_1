package com.tencent.mm.ui.tools;

import android.content.res.Resources;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class eb implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ShowVideoUI f197110d;

    public eb(ShowVideoUI showVideoUI) {
        this.f197110d = showVideoUI;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        ShowVideoUI showVideoUI = this.f197110d;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(showVideoUI.getContext(), R.anim.e1);
        animationLoadAnimation.setAnimationListener(new db(this));
        showVideoUI.f196989z.startAnimation(animationLoadAnimation);
        return Boolean.TRUE;
    }
}
