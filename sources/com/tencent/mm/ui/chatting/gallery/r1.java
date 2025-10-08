package com.tencent.mm.ui.chatting.gallery;

import android.content.res.Resources;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public class r1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f189295d;

    public r1(s1 s1Var) {
        this.f189295d = s1Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        s1 s1Var = this.f189295d;
        s1Var.f189316e.f188603p.startAnimation(AnimationUtils.loadAnimation(s1Var.f189316e.getContext(), R.anim.f34631bd));
        s1Var.f189316e.f188603p.setVisibility(8);
    }
}
