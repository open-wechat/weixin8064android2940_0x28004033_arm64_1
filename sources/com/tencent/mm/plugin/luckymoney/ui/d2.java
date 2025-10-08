package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.mmdata.rpt.RedEnvSendWithEmoticonClickStruct;

/* loaded from: classes10.dex */
public class d2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IEmojiInfo f138165d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f138166e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q2 f138167f;

    public d2(q2 q2Var, IEmojiInfo iEmojiInfo, boolean z16) {
        this.f138167f = q2Var;
        this.f138165d = iEmojiInfo;
        this.f138166e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        IEmojiInfo iEmojiInfo = this.f138165d;
        if (iEmojiInfo != null) {
            q2 q2Var = this.f138167f;
            IEmojiInfo iEmojiInfo2 = q2Var.f138701a.T1;
            if (iEmojiInfo2 == null || !iEmojiInfo2.getMd5().equals(iEmojiInfo.getMd5())) {
                return;
            }
            LuckyMoneyDetailUI luckyMoneyDetailUI = q2Var.f138701a;
            if (!this.f138166e) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "somethings error.", null);
                luckyMoneyDetailUI.U.setVisibility(8);
                luckyMoneyDetailUI.T.setVisibility(0);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "somethings success.", null);
            luckyMoneyDetailUI.T1 = ((com.tencent.mm.feature.emoji.r1) ((com.tencent.mm.feature.emoji.api.g6) bv4.n0.c(com.tencent.mm.feature.emoji.api.g6.class))).aa(luckyMoneyDetailUI.T1.getMd5());
            luckyMoneyDetailUI.U.setVisibility(8);
            luckyMoneyDetailUI.S.setVisibility(0);
            IEmojiInfo iEmojiInfo3 = luckyMoneyDetailUI.T1;
            luckyMoneyDetailUI.f137377i3 = 3;
            luckyMoneyDetailUI.S.setEmojiInfo(iEmojiInfo3);
            RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct = new RedEnvSendWithEmoticonClickStruct();
            redEnvSendWithEmoticonClickStruct.f57017d = 11L;
            redEnvSendWithEmoticonClickStruct.k();
        }
    }
}
