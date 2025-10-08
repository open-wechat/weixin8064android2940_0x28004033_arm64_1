package com.tencent.mm.ui.tools;

import android.view.animation.Animation;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class db implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ eb f197091a;

    public db(eb ebVar) {
        this.f197091a = ebVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        eb ebVar = this.f197091a;
        if (ebVar.f197110d.f196988y != null) {
            v40.v vVar = (v40.v) bv4.n0.c(v40.v.class);
            ShowVideoUI showVideoUI = ebVar.f197110d;
            ((u40.s) vVar).Pa(showVideoUI, showVideoUI.f196988y, 2, 4, 4, new HashMap());
        }
        ebVar.f197110d.finish();
        ebVar.f197110d.overridePendingTransition(0, 0);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
