package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import wq4.y45;

/* loaded from: classes10.dex */
public final class p7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public boolean f138668d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138669e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y45 f138670f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Dialog f138671g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f138672h;

    public p7(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI, y45 y45Var, Dialog dialog, String str) {
        this.f138669e = luckyMoneyNewDetailUI;
        this.f138670f = y45Var;
        this.f138671g = dialog;
        this.f138672h = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "[fetchLqtDetail] WalletGetUserInfoEvent callback() hasCallback:%s", Boolean.valueOf(this.f138668d));
        if (!this.f138668d) {
            y45 qryUsrFundDetailRes = this.f138670f;
            kotlin.jvm.internal.o.f(qryUsrFundDetailRes, "$qryUsrFundDetailRes");
            LuckyMoneyNewDetailUI.P6(this.f138669e, qryUsrFundDetailRes, this.f138671g, this.f138672h);
        }
        this.f138668d = true;
    }
}
