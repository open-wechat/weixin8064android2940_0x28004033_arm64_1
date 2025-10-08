package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.api.IEmojiInfo;

/* loaded from: classes10.dex */
public final class md implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewReceiveUI f138571d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ IEmojiInfo f138572e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f138573f;

    public md(LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI, IEmojiInfo iEmojiInfo, boolean z16) {
        this.f138571d = luckyMoneyNewReceiveUI;
        this.f138572e = iEmojiInfo;
        this.f138573f = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.x3.h(new ld(this.f138571d, this.f138572e, this.f138573f));
    }
}
