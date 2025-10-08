package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.mmdata.rpt.RedEnvSendWithEmoticonClickStruct;

/* loaded from: classes10.dex */
public class gi implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hi f138324d;

    public gi(hi hiVar) {
        this.f138324d = hiVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        hi hiVar = this.f138324d;
        if (hiVar.f138358d != null) {
            qi qiVar = hiVar.f138360f;
            IEmojiInfo iEmojiInfo = qiVar.f138726a.Y;
            if (iEmojiInfo == null || !iEmojiInfo.getMd5().equals(hiVar.f138358d.getMd5())) {
                return;
            }
            if (!hiVar.f138359e) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNotHookReceiveUI", "somethings error.", null);
                qiVar.f138726a.S.setVisibility(8);
                qiVar.f138726a.R.setVisibility(0);
                qiVar.f138726a.getClass();
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNotHookReceiveUI", "somethings success.", null);
            qiVar.f138726a.Y = ((com.tencent.mm.feature.emoji.r1) ((com.tencent.mm.feature.emoji.api.g6) bv4.n0.c(com.tencent.mm.feature.emoji.api.g6.class))).aa(qiVar.f138726a.Y.getMd5());
            qiVar.f138726a.S.setVisibility(8);
            qiVar.f138726a.Q.setVisibility(0);
            qiVar.f138726a.getClass();
            LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI = qiVar.f138726a;
            IEmojiInfo iEmojiInfo2 = luckyMoneyNotHookReceiveUI.Y;
            luckyMoneyNotHookReceiveUI.D1 = 4;
            luckyMoneyNotHookReceiveUI.Q.setEmojiInfo(iEmojiInfo2);
            RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct = new RedEnvSendWithEmoticonClickStruct();
            redEnvSendWithEmoticonClickStruct.f57017d = 8L;
            redEnvSendWithEmoticonClickStruct.k();
        }
    }
}
