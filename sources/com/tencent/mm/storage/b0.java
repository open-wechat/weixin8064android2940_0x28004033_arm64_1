package com.tencent.mm.storage;

/* loaded from: classes4.dex */
public final class b0 implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d, reason: collision with root package name */
    public static final b0 f183243d = new b0();

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o rr5, com.tencent.mm.modelbase.n1 n1Var) {
        kotlin.jvm.internal.o.g(rr5, "rr");
        kotlin.jvm.internal.o.g(n1Var, "<anonymous parameter 4>");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizMainCellExposeHelper", "realtimeReport errType=" + i16 + ", errCode=" + i17, null);
        return 0;
    }
}
