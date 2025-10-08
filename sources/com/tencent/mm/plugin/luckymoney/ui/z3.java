package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes.dex */
public final class z3 implements com.tencent.mm.plugin.lite.r {

    /* renamed from: a, reason: collision with root package name */
    public static final z3 f139081a = new z3();

    @Override // com.tencent.mm.plugin.lite.r
    public final boolean onDispatch(long j16, String str, Object obj, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUIFunctionUIC", "[doShowUpRightCornerLiteApp] callback actionName: " + str, null);
        return false;
    }
}
