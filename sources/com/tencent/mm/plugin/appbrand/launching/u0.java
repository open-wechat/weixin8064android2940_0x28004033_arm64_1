package com.tencent.mm.plugin.appbrand.launching;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class u0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f80348d;

    /* renamed from: e */
    public int f80349e;

    /* renamed from: f */
    public final /* synthetic */ w0 f80350f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(w0 w0Var, Continuation continuation) {
        super(2, continuation);
        this.f80350f = w0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u0(this.f80350f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0042 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0050 A[Catch: s0 -> 0x005b, TryCatch #0 {s0 -> 0x005b, blocks: (B:59:0x0048, B:61:0x0050, B:65:0x0057), top: B:78:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0093  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0043 -> B:78:0x0048). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x005e -> B:71:0x0063). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.u0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
