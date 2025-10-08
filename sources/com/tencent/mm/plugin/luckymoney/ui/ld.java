package com.tencent.mm.plugin.luckymoney.ui;

import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.mmdata.rpt.RedEnvSendWithEmoticonClickStruct;
import com.tencent.mm.emoji.view.BaseEmojiView;

/* loaded from: classes10.dex */
public final class ld implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyNewReceiveUI f138519d;

    /* renamed from: e */
    public final /* synthetic */ IEmojiInfo f138520e;

    /* renamed from: f */
    public final /* synthetic */ boolean f138521f;

    public ld(LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI, IEmojiInfo iEmojiInfo, boolean z16) {
        this.f138519d = luckyMoneyNewReceiveUI;
        this.f138520e = iEmojiInfo;
        this.f138521f = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IEmojiInfo iEmojiInfo;
        LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI = this.f138519d;
        IEmojiInfo iEmojiInfo2 = luckyMoneyNewReceiveUI.Y;
        if (iEmojiInfo2 == null || (iEmojiInfo = this.f138520e) == null || !kotlin.jvm.internal.o.b(iEmojiInfo2.getMd5(), iEmojiInfo.getMd5())) {
            return;
        }
        if (!this.f138521f) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewReceiveUI", "EmojiDownloadCallback error.", null);
            LinearLayout linearLayout = luckyMoneyNewReceiveUI.S;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            TextView textView = luckyMoneyNewReceiveUI.R;
            if (textView == null) {
                return;
            }
            textView.setVisibility(0);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewReceiveUI", "EmojiDownloadCallback success.", null);
        luckyMoneyNewReceiveUI.Y = ((com.tencent.mm.feature.emoji.r1) ((com.tencent.mm.feature.emoji.api.g6) bv4.n0.c(com.tencent.mm.feature.emoji.api.g6.class))).aa(iEmojiInfo2.getMd5());
        LinearLayout linearLayout2 = luckyMoneyNewReceiveUI.S;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        BaseEmojiView baseEmojiView = luckyMoneyNewReceiveUI.Q;
        if (baseEmojiView != null) {
            baseEmojiView.setVisibility(0);
        }
        IEmojiInfo iEmojiInfo3 = luckyMoneyNewReceiveUI.Y;
        luckyMoneyNewReceiveUI.D1 = 4;
        BaseEmojiView baseEmojiView2 = luckyMoneyNewReceiveUI.Q;
        if (baseEmojiView2 != null) {
            baseEmojiView2.setEmojiInfo(iEmojiInfo3);
        }
        RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct = new RedEnvSendWithEmoticonClickStruct();
        luckyMoneyNewReceiveUI.getClass();
        redEnvSendWithEmoticonClickStruct.f57017d = 8L;
        redEnvSendWithEmoticonClickStruct.k();
    }
}
