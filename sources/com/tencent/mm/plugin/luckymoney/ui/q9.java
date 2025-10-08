package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class q9 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v9 f138712a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f138713b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f138714c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f138715d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f138716e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138717f;

    public q9(v9 v9Var, String str, String str2, int i16, String str3, LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        this.f138712a = v9Var;
        this.f138713b = str;
        this.f138714c = str2;
        this.f138715d = i16;
        this.f138716e = str3;
        this.f138717f = luckyMoneyNewDetailUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public final void onClick(View view) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUIFunctionUIC", "[doShowTopLinkArea] click link", null);
        v9.B3(this.f138712a, this.f138713b, this.f138714c, this.f138715d, this.f138716e, this.f138717f);
    }
}
