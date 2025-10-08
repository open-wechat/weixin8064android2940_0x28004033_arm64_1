package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class v3 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a4 f138904a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f138905b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f138906c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f138907d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f138908e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138909f;

    public v3(a4 a4Var, String str, String str2, int i16, String str3, LuckyMoneyDetailUI luckyMoneyDetailUI) {
        this.f138904a = a4Var;
        this.f138905b = str;
        this.f138906c = str2;
        this.f138907d = i16;
        this.f138908e = str3;
        this.f138909f = luckyMoneyDetailUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public final void onClick(View view) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUIFunctionUIC", "[doShowTopLinkArea] click link", null);
        a4.B3(this.f138904a, this.f138905b, this.f138906c, this.f138907d, this.f138908e, this.f138909f);
    }
}
