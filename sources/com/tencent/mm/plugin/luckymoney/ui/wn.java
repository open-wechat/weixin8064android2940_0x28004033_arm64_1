package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes7.dex */
public final class wn implements com.tencent.mm.plugin.lite.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ yn f138998a;

    public wn(yn ynVar) {
        this.f138998a = ynVar;
    }

    @Override // com.tencent.mm.plugin.lite.r
    public final boolean onDispatch(long j16, String str, Object obj, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUIDefualtRedPacketSkinUIC", "[openSkinPlazaLiteApp] callback actionName: " + str, null);
        if (!kotlin.jvm.internal.o.b("returntomakeredenvelopspage", str)) {
            return false;
        }
        this.f138998a.B3(true);
        return false;
    }
}
