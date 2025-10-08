package com.tencent.mm.plugin.luckymoney.story;

import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnvelopeAppBarLayout f137234d;

    public w(EnvelopeAppBarLayout envelopeAppBarLayout) {
        this.f137234d = envelopeAppBarLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        EnvelopeAppBarLayout envelopeAppBarLayout = this.f137234d;
        EnvelopeStoryBehavior envelopeStoryBehavior = (EnvelopeStoryBehavior) ((androidx.coordinatorlayout.widget.c) envelopeAppBarLayout.getLayoutParams()).f6681a;
        envelopeAppBarLayout.f137095u1 = envelopeStoryBehavior;
        envelopeStoryBehavior.G = envelopeAppBarLayout.F1;
        int i16 = envelopeAppBarLayout.D1;
        envelopeStoryBehavior.I = i16 == 1;
        envelopeStoryBehavior.F = i16 == 1 || i16 == 2;
        envelopeStoryBehavior.H = envelopeAppBarLayout.M1;
        TouchCoordinatorLayout touchCoordinatorLayout = (TouchCoordinatorLayout) envelopeAppBarLayout.getParent();
        envelopeAppBarLayout.f137100x = touchCoordinatorLayout;
        envelopeAppBarLayout.K = touchCoordinatorLayout.findViewById(R.id.iza);
        ((ArrayList) envelopeAppBarLayout.f137100x.D).add(new m(this));
        envelopeAppBarLayout.K.setOnTouchListener(new n(this));
        envelopeAppBarLayout.m();
    }
}
