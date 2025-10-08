package com.tencent.mm.zoomimage.subsampling.internal;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class u1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f201729d;

    /* renamed from: e */
    public int f201730e;

    /* renamed from: f */
    public /* synthetic */ Object f201731f;

    /* renamed from: g */
    public final /* synthetic */ v1 f201732g;

    /* renamed from: h */
    public final /* synthetic */ String f201733h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(v1 v1Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f201732g = v1Var;
        this.f201733h = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        u1 u1Var = new u1(this.f201732g, this.f201733h, continuation);
        u1Var.f201731f = obj;
        return u1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:384:0x040b, code lost:
    
        r14.f201764s.getClass();
        r0 = r23;
        r5 = r25;
        r5.f201731f = r0;
        r5.f201729d = r4;
        r1 = true;
        r5.f201730e = 1;
        r3 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x0423, code lost:
    
        if (kotlinx.coroutines.j1.b(8, r5) != r3) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x0425, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x0426, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x038f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:387:0x0426 -> B:388:0x0427). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r49) {
        /*
            Method dump skipped, instructions count: 1102
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.zoomimage.subsampling.internal.u1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
