package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.api.IEmojiInfo;

/* loaded from: classes10.dex */
public class le implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IEmojiInfo f138522d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f138523e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ne f138524f;

    public le(ne neVar, IEmojiInfo iEmojiInfo, boolean z16) {
        this.f138524f = neVar;
        this.f138522d = iEmojiInfo;
        this.f138523e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        IEmojiInfo iEmojiInfo = this.f138522d;
        if (iEmojiInfo != null) {
            ne neVar = this.f138524f;
            IEmojiInfo iEmojiInfo2 = neVar.f138605a.N;
            if (iEmojiInfo2 == null || !iEmojiInfo2.getMd5().equals(iEmojiInfo.getMd5())) {
                return;
            }
            if (!this.f138523e) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUI", "somethings error.", null);
                neVar.f138605a.f137653v.setVisibility(8);
                neVar.f138605a.f137655x.setVisibility(0);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUI", "somethings success.", null);
            neVar.f138605a.N = ((com.tencent.mm.feature.emoji.r1) ((com.tencent.mm.feature.emoji.api.g6) bv4.n0.c(com.tencent.mm.feature.emoji.api.g6.class))).aa(neVar.f138605a.N.getMd5());
            neVar.f138605a.f137653v.setVisibility(8);
            neVar.f138605a.G.setVisibility(0);
            LuckyMoneyNewYearReceiveUI luckyMoneyNewYearReceiveUI = neVar.f138605a;
            luckyMoneyNewYearReceiveUI.G.setEmojiInfo(luckyMoneyNewYearReceiveUI.N);
        }
    }
}
