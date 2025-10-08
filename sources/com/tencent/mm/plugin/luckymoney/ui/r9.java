package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class r9 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v9 f138746a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f138747b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f138748c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f138749d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f138750e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138751f;

    public r9(v9 v9Var, String str, String str2, int i16, String str3, LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        this.f138746a = v9Var;
        this.f138747b = str;
        this.f138748c = str2;
        this.f138749d = i16;
        this.f138750e = str3;
        this.f138751f = luckyMoneyNewDetailUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public final void onClick(View view) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUIFunctionUIC", "[doShowTopLinkArea] click tail_link", null);
        v9.B3(this.f138746a, this.f138747b, this.f138748c, this.f138749d, this.f138750e, this.f138751f);
    }
}
