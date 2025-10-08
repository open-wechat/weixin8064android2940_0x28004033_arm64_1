package com.tencent.mm.ui;

import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.websearch.WebSearchTipPreference;

/* loaded from: classes9.dex */
public class s4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebSearchTipPreference f196576d;

    public s4(FindMoreFriendsUI findMoreFriendsUI, WebSearchTipPreference webSearchTipPreference) {
        this.f196576d = webSearchTipPreference;
    }

    @Override // java.lang.Runnable
    public void run() {
        WebSearchTipPreference webSearchTipPreference = this.f196576d;
        View viewH = webSearchTipPreference.h();
        Context context = webSearchTipPreference.Q1;
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(viewH, "backgroundColor", context.getColor(R.color.f35332c), context.getColor(R.color.f36327a45), context.getColor(R.color.f35332c));
        objectAnimatorOfInt.setDuration(1000L);
        objectAnimatorOfInt.setEvaluator(new ArgbEvaluator());
        objectAnimatorOfInt.addListener(new x45.a(webSearchTipPreference));
        objectAnimatorOfInt.start();
    }
}
