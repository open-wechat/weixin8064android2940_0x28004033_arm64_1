package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.animation.ObjectAnimator;
import android.view.animation.LinearInterpolator;

/* loaded from: classes10.dex */
public class d4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f168118d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e4 f168119e;

    public d4(e4 e4Var, boolean z16) {
        this.f168119e = e4Var;
        this.f168118d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletLqtPlanAddUI walletLqtPlanAddUI = this.f168119e.f168139a;
        int i16 = WalletLqtPlanAddUI.f167957l1;
        walletLqtPlanAddUI.getClass();
        float fB = is4.a.b(walletLqtPlanAddUI, 56);
        float fB2 = is4.a.b(walletLqtPlanAddUI, 86);
        boolean z16 = this.f168118d;
        if (!z16 || walletLqtPlanAddUI.W) {
            if (z16 || !walletLqtPlanAddUI.W) {
                return;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(walletLqtPlanAddUI.f167979z, "translationY", -walletLqtPlanAddUI.C, 0.0f);
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat.addUpdateListener(new t3(walletLqtPlanAddUI, fB, fB2));
            objectAnimatorOfFloat.start();
            walletLqtPlanAddUI.f167975x.post(new u3(walletLqtPlanAddUI));
            walletLqtPlanAddUI.W = z16;
            return;
        }
        if (walletLqtPlanAddUI.C == 0) {
            walletLqtPlanAddUI.C = walletLqtPlanAddUI.f167961h.getBottom() + is4.a.b(walletLqtPlanAddUI, 6);
        }
        if (walletLqtPlanAddUI.C == 0) {
            walletLqtPlanAddUI.C = is4.a.b(walletLqtPlanAddUI, 132);
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(walletLqtPlanAddUI.f167979z, "translationY", 0.0f, -walletLqtPlanAddUI.C);
        objectAnimatorOfFloat2.setDuration(300L);
        objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat2.addUpdateListener(new r3(walletLqtPlanAddUI, fB, fB2));
        if (!walletLqtPlanAddUI.X) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "do not Scroll Lv ", null);
            return;
        }
        objectAnimatorOfFloat2.start();
        walletLqtPlanAddUI.f167975x.post(new s3(walletLqtPlanAddUI));
        walletLqtPlanAddUI.W = z16;
    }
}
