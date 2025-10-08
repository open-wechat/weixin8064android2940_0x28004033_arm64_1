package com.tencent.mm.smiley;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f182919d;

    /* renamed from: e */
    public Object f182920e;

    /* renamed from: f */
    public Object f182921f;

    /* renamed from: g */
    public Object f182922g;

    /* renamed from: h */
    public Object f182923h;

    /* renamed from: i */
    public int f182924i;

    /* renamed from: m */
    public final /* synthetic */ boolean f182925m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f182925m = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x(this.f182925m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0197 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x01a9 A[Catch: all -> 0x01b8, TRY_LEAVE, TryCatch #0 {all -> 0x01b8, blocks: (B:172:0x019e, B:174:0x01a9), top: B:181:0x019e }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x01bf  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:171:0x0198 -> B:181:0x019e). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 497
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.smiley.x.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
