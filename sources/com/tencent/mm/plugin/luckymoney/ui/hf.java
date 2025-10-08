package com.tencent.mm.plugin.luckymoney.ui;

import android.widget.ImageView;
import com.tencent.mm.api.IEmojiInfo;

/* loaded from: classes10.dex */
public class hf implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IEmojiInfo f138353d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f138354e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pf f138355f;

    public hf(pf pfVar, IEmojiInfo iEmojiInfo, boolean z16) {
        this.f138355f = pfVar;
        this.f138353d = iEmojiInfo;
        this.f138354e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        IEmojiInfo iEmojiInfo = this.f138353d;
        if (iEmojiInfo != null) {
            pf pfVar = this.f138355f;
            IEmojiInfo iEmojiInfo2 = pfVar.f138683a.Q;
            if (iEmojiInfo2 == null || !iEmojiInfo2.getMd5().equals(iEmojiInfo.getMd5())) {
                return;
            }
            if (!this.f138354e) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "somethings error.", null);
                pfVar.f138683a.f137680w.setVisibility(8);
                pfVar.f138683a.f137685y.setVisibility(0);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "somethings success.", null);
            pfVar.f138683a.Q = ((com.tencent.mm.feature.emoji.r1) ((com.tencent.mm.feature.emoji.api.g6) bv4.n0.c(com.tencent.mm.feature.emoji.api.g6.class))).aa(pfVar.f138683a.Q.getMd5());
            pfVar.f138683a.f137680w.setVisibility(8);
            pfVar.f138683a.H.setVisibility(0);
            pfVar.f138683a.H.setScaleType(ImageView.ScaleType.CENTER_CROP);
            LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2 = pfVar.f138683a;
            luckyMoneyNewYearReceiveUIV2.H.setEmojiInfo(luckyMoneyNewYearReceiveUIV2.Q);
        }
    }
}
