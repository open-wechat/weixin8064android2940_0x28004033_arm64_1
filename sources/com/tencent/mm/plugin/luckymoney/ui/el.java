package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes7.dex */
public class el implements com.tencent.mm.plugin.lite.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyPickEnvelopeUI f138236a;

    public el(LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI) {
        this.f138236a = luckyMoneyPickEnvelopeUI;
    }

    @Override // com.tencent.mm.plugin.lite.r
    public boolean onDispatch(long j16, String str, Object obj, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "[setRightTextOptionMenu] LiteAppStore onDispatch actionName: %s", str);
        if (!"returntomakeredenvelopspage".equals(str)) {
            return false;
        }
        LuckyMoneyPickEnvelopeUI.K6(this.f138236a);
        return false;
    }
}
