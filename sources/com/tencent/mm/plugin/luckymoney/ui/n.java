package com.tencent.mm.plugin.luckymoney.ui;

import java.util.HashMap;
import wq4.ed3;

/* loaded from: classes10.dex */
public class n implements com.tencent.mm.wallet_core.model.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f138589a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyBeforeDetailUI f138590b;

    public n(LuckyMoneyBeforeDetailUI luckyMoneyBeforeDetailUI, String str) {
        this.f138590b = luckyMoneyBeforeDetailUI;
        this.f138589a = str;
    }

    @Override // com.tencent.mm.wallet_core.model.d
    public /* bridge */ /* synthetic */ void a(Object obj) {
    }

    @Override // com.tencent.mm.wallet_core.model.d
    public void b(Object obj, int i16, int i17) {
        ed3 ed3Var = (ed3) obj;
        if (ed3Var != null && ed3Var.f398111d != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBeforeDetailUI", "response.subtype_id\uff1a%s, %s", Integer.valueOf(ed3Var.f398112e), Integer.valueOf(ed3Var.f398111d.f403904u));
            ed3Var.f398111d.G = ed3Var.f398112e;
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_STORY_DISABLE_AUTO_PLAY_INT_SYNC, Integer.valueOf(ed3Var.f398111d.f403904u));
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_STORY_AUTO_PLAY_DELAY_INT_SYNC, Integer.valueOf(ed3Var.f398111d.f403905v));
            ((HashMap) i13.g.f266206b).put(this.f138589a, ed3Var.f398111d);
        }
        int i18 = LuckyMoneyBeforeDetailUI.f137287v;
        this.f138590b.N6(false);
    }
}
