package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes.dex */
public final class u9 implements com.tencent.mm.plugin.lite.r {

    /* renamed from: a, reason: collision with root package name */
    public static final u9 f138876a = new u9();

    @Override // com.tencent.mm.plugin.lite.r
    public final boolean onDispatch(long j16, String str, Object obj, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUIFunctionUIC", "[doShowUpRightCornerLiteApp] callback actionName: " + str, null);
        return false;
    }
}
