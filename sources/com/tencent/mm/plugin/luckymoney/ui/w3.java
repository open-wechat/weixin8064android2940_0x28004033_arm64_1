package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class w3 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a4 f138968a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f138969b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f138970c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f138971d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f138972e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138973f;

    public w3(a4 a4Var, String str, String str2, int i16, String str3, LuckyMoneyDetailUI luckyMoneyDetailUI) {
        this.f138968a = a4Var;
        this.f138969b = str;
        this.f138970c = str2;
        this.f138971d = i16;
        this.f138972e = str3;
        this.f138973f = luckyMoneyDetailUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public final void onClick(View view) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUIFunctionUIC", "[doShowTopLinkArea] click tail_link", null);
        a4.B3(this.f138968a, this.f138969b, this.f138970c, this.f138971d, this.f138972e, this.f138973f);
    }
}
