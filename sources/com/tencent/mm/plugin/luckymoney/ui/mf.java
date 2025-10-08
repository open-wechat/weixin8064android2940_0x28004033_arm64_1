package com.tencent.mm.plugin.luckymoney.ui;

import android.view.animation.Animation;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;

/* loaded from: classes10.dex */
public class mf implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nf f138575a;

    public mf(nf nfVar) {
        this.f138575a = nfVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("PlayCoinSound", 0);
        nf nfVar = this.f138575a;
        if (iB > 0) {
            uo.a(nfVar.f138607b.getContext(), R.string.f48248gj5);
        }
        RealnameGuideHelper realnameGuideHelper = nfVar.f138606a.f136888p;
        if (realnameGuideHelper != null) {
            realnameGuideHelper.a(nfVar.f138607b, null, null, null);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
