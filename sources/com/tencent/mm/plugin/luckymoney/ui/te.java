package com.tencent.mm.plugin.luckymoney.ui;

import android.view.animation.Animation;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;

/* loaded from: classes10.dex */
public class te implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ue f138838a;

    public te(ue ueVar) {
        this.f138838a = ueVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("PlayCoinSound", 0);
        ue ueVar = this.f138838a;
        if (iB > 0) {
            uo.a(ueVar.f138885b, R.string.f48248gj5);
        }
        RealnameGuideHelper realnameGuideHelper = ueVar.f138884a.f136888p;
        if (realnameGuideHelper != null) {
            realnameGuideHelper.a(ueVar.f138885b, null, null, null);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        this.f138838a.f138885b.f137646o.setVisibility(0);
    }
}
