package com.tencent.mm.plugin.scanner.view;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class r0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f150607d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f150608e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f150609f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ al4.c f150610g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(t0 t0Var, int i16, int i17, al4.c cVar, Continuation continuation) {
        super(2, continuation);
        this.f150607d = t0Var;
        this.f150608e = i16;
        this.f150609f = i17;
        this.f150610g = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r0(this.f150607d, this.f150608e, this.f150609f, this.f150610g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r0 r0Var = (r0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        r0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r9)
            com.tencent.mm.plugin.scanner.view.t0 r9 = r8.f150607d
            android.view.View r0 = r9.f150622s
            r1 = 0
            if (r0 == 0) goto L11
            int r0 = r0.getWidth()
            goto L12
        L11:
            r0 = r1
        L12:
            float r0 = (float) r0
            android.view.View r2 = r9.f150622s
            if (r2 == 0) goto L1b
            int r1 = r2.getHeight()
        L1b:
            float r1 = (float) r1
            al4.c r2 = r8.f150610g
            al4.b r3 = r2.f4151c
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            if (r3 == 0) goto L3b
            al4.b r6 = r2.f4150b
            if (r6 == 0) goto L33
            float r3 = r9.s(r3, r6)
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r3)
            goto L34
        L33:
            r6 = r5
        L34:
            if (r6 == 0) goto L3b
            float r3 = r6.floatValue()
            goto L3c
        L3b:
            r3 = r4
        L3c:
            al4.b r6 = r2.f4151c
            if (r6 == 0) goto L56
            al4.b r7 = r2.f4150b
            if (r7 == 0) goto L4f
            float r6 = r6.f4147a
            float r7 = r7.f4147a
            float r6 = r6 - r7
            java.lang.Float r7 = new java.lang.Float
            r7.<init>(r6)
            goto L50
        L4f:
            r7 = r5
        L50:
            if (r7 == 0) goto L56
            float r4 = r7.floatValue()
        L56:
            al4.b r6 = r2.f4151c
            if (r6 == 0) goto L6f
            al4.b r2 = r2.f4150b
            if (r2 == 0) goto L69
            float r6 = r6.f4148b
            float r2 = r2.f4148b
            float r6 = r6 - r2
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r6)
            goto L6a
        L69:
            r2 = r5
        L6a:
            if (r2 == 0) goto L6f
            r2.floatValue()
        L6f:
            float r4 = r4 / r3
            double r2 = (double) r4
            java.lang.Math.acos(r2)
            java.lang.String r9 = r9.f150617o
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "viewHeight="
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = ", viewWidth="
            r2.append(r1)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r9, r0, r5)
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.view.r0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
