package com.tencent.mm.plugin.luckymoney.ui;

import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.mmdata.rpt.RedEnvSendWithEmoticonClickStruct;
import com.tencent.mm.emoji.view.BaseEmojiView;

/* loaded from: classes10.dex */
public final class j8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IEmojiInfo f138428d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138429e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f138430f;

    public j8(IEmojiInfo iEmojiInfo, LuckyMoneyNewDetailUI luckyMoneyNewDetailUI, boolean z16) {
        this.f138428d = iEmojiInfo;
        this.f138429e = luckyMoneyNewDetailUI;
        this.f138430f = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI;
        IEmojiInfo iEmojiInfo;
        IEmojiInfo iEmojiInfo2 = this.f138428d;
        if (iEmojiInfo2 == null || (iEmojiInfo = (luckyMoneyNewDetailUI = this.f138429e).T1) == null || !kotlin.jvm.internal.o.b(iEmojiInfo.getMd5(), iEmojiInfo2.getMd5())) {
            return;
        }
        if (!this.f138430f) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "[EmojiDownloadCallback] error.", null);
            LinearLayout linearLayout = luckyMoneyNewDetailUI.U;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            TextView textView = luckyMoneyNewDetailUI.T;
            if (textView == null) {
                return;
            }
            textView.setVisibility(0);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "[EmojiDownloadCallback] success.", null);
        com.tencent.mm.feature.emoji.api.g6 g6Var = (com.tencent.mm.feature.emoji.api.g6) bv4.n0.c(com.tencent.mm.feature.emoji.api.g6.class);
        IEmojiInfo iEmojiInfo3 = luckyMoneyNewDetailUI.T1;
        luckyMoneyNewDetailUI.T1 = ((com.tencent.mm.feature.emoji.r1) g6Var).aa(iEmojiInfo3 != null ? iEmojiInfo3.getMd5() : null);
        LinearLayout linearLayout2 = luckyMoneyNewDetailUI.U;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        BaseEmojiView baseEmojiView = luckyMoneyNewDetailUI.S;
        if (baseEmojiView != null) {
            baseEmojiView.setVisibility(0);
        }
        IEmojiInfo iEmojiInfo4 = luckyMoneyNewDetailUI.T1;
        luckyMoneyNewDetailUI.f137499i3 = 3;
        BaseEmojiView baseEmojiView2 = luckyMoneyNewDetailUI.S;
        if (baseEmojiView2 != null) {
            baseEmojiView2.setEmojiInfo(iEmojiInfo4);
        }
        RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct = new RedEnvSendWithEmoticonClickStruct();
        redEnvSendWithEmoticonClickStruct.f57017d = 11L;
        redEnvSendWithEmoticonClickStruct.k();
    }
}
