package com.tencent.mm.plugin.finder.viewmodel.component;

import android.widget.LinearLayout;
import com.tencent.mm.plugin.finder.megavideo.ui.MegaVideoInputLayout;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;

/* loaded from: classes2.dex */
public final class g7 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f126430d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderBulletUIC f126431e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7(c75.s0 s0Var, FinderBulletUIC finderBulletUIC) {
        super(2);
        this.f126430d = s0Var;
        this.f126431e = finderBulletUIC;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        c75.s0 s0Var = this.f126430d;
        int iC = com.tencent.mm.ui.nk.c(s0Var.f20431e);
        boolean z16 = s0Var.f20431e.getResources().getConfiguration().orientation == 1;
        com.tencent.mm.sdk.platformtools.m2.j("FinderBulletUIC", "onKeyboardChange: isShow=" + zBooleanValue + ", height=" + iIntValue + ", navigationBarHeight=" + iC + ", isPortrait=" + z16, null);
        FinderBulletUIC finderBulletUIC = this.f126431e;
        if (zBooleanValue) {
            ChatFooterPanel chatFooterPanelK3 = finderBulletUIC.K3();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, iIntValue);
            if (z16) {
                layoutParams.bottomMargin = iC;
            } else {
                layoutParams.setMarginEnd(iC);
            }
            chatFooterPanelK3.setLayoutParams(layoutParams);
            finderBulletUIC.Q3(false);
        } else if (finderBulletUIC.f125463f == 1) {
            ChatFooterPanel chatFooterPanelK32 = finderBulletUIC.K3();
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
            if (z16) {
                layoutParams2.bottomMargin = iC;
            } else {
                layoutParams2.setMarginEnd(iC);
            }
            chatFooterPanelK32.setLayoutParams(layoutParams2);
            MegaVideoInputLayout megaVideoInputLayoutG3 = finderBulletUIC.G3();
            if (megaVideoInputLayoutG3 != null) {
                megaVideoInputLayoutG3.a();
            }
        }
        return oh5.f0.f319900a;
    }
}
