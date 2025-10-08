package xq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e1 {

    /* renamed from: a, reason: collision with root package name */
    public final zj0.p0 f426316a;

    /* renamed from: b, reason: collision with root package name */
    public volatile d0 f426317b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f426318c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f426319d;

    /* renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f426320e;

    /* renamed from: f, reason: collision with root package name */
    public c0 f426321f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f426322g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f426323h;

    public e1(zj0.p0 camMaasManager) {
        kotlin.jvm.internal.o.g(camMaasManager, "camMaasManager");
        this.f426316a = camMaasManager;
        this.f426317b = d0.f426278d;
        this.f426320e = kotlinx.coroutines.y0.a(kotlinx.coroutines.u3.a(1, "MaterialImportHelper-Thread").y(1).plus(kotlinx.coroutines.r3.a(null, 1, null)));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(xq0.e1 r8, com.tencent.maas.instamovie.base.asset.MJAssetInfo r9, java.lang.String r10, com.tencent.maas.instamovie.MJRecordingSettings r11, com.tencent.maas.camerafun.MJAuditCaptureSettings r12, kotlin.coroutines.Continuation r13) {
        /*
            r8.getClass()
            boolean r0 = r13 instanceof xq0.e0
            if (r0 == 0) goto L16
            r0 = r13
            xq0.e0 r0 = (xq0.e0) r0
            int r1 = r0.f426315n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f426315n = r1
            goto L1b
        L16:
            xq0.e0 r0 = new xq0.e0
            r0.<init>(r8, r13)
        L1b:
            java.lang.Object r13 = r0.f426313i
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f426315n
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r13)
            goto L5f
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            kotlin.ResultKt.throwOnFailure(r13)
            r0.f426308d = r8
            r0.f426309e = r9
            r0.f426310f = r10
            r0.f426311g = r11
            r0.f426312h = r12
            r0.f426315n = r3
            th5.n r13 = new th5.n
            kotlin.coroutines.Continuation r0 = uh5.f.b(r0)
            r13.<init>(r0)
            zj0.p0 r2 = r8.f426316a
            xq0.f0 r7 = new xq0.f0
            r7.<init>(r13)
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r2.y(r3, r4, r5, r6, r7)
            java.lang.Object r13 = r13.a()
            if (r13 != r1) goto L5f
            goto L69
        L5f:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r8 = r13.booleanValue()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r8)
        L69:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: xq0.e1.a(xq0.e1, com.tencent.maas.instamovie.base.asset.MJAssetInfo, java.lang.String, com.tencent.maas.instamovie.MJRecordingSettings, com.tencent.maas.camerafun.MJAuditCaptureSettings, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(xq0.e1 r6, kotlin.coroutines.Continuation r7) {
        /*
            r6.getClass()
            boolean r0 = r7 instanceof xq0.i0
            if (r0 == 0) goto L16
            r0 = r7
            xq0.i0 r0 = (xq0.i0) r0
            int r1 = r0.f426414g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f426414g = r1
            goto L1b
        L16:
            xq0.i0 r0 = new xq0.i0
            r0.<init>(r6, r7)
        L1b:
            java.lang.Object r7 = r0.f426412e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f426414g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r6 = r0.f426411d
            xq0.e1 r6 = (xq0.e1) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L8b
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            xq0.d0 r7 = r6.f426317b
            xq0.d0 r2 = xq0.d0.f426282h
            if (r7 == r2) goto L43
        L41:
            r1 = r3
            goto L9c
        L43:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r2 = "cancelExportingVideoForMaterialImport: importPreviewState "
            r7.<init>(r2)
            xq0.d0 r2 = r6.f426317b
            r7.append(r2)
            java.lang.String r7 = r7.toString()
            java.lang.String r2 = "MicroMsg.MaterialImportHelper"
            r5 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r7, r5)
            xq0.d0 r7 = xq0.d0.f426283i
            r6.f(r7)
            xq0.c0 r7 = r6.f426321f
            if (r7 == 0) goto L6b
            jr0.u5 r7 = (jr0.u5) r7
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            di5.p r7 = r7.f282934a
            r7.invoke(r5, r2)
        L6b:
            r6.f426321f = r5
            r0.f426411d = r6
            r0.f426414g = r4
            th5.n r7 = new th5.n
            kotlin.coroutines.Continuation r0 = uh5.f.b(r0)
            r7.<init>(r0)
            xq0.h0 r0 = new xq0.h0
            r0.<init>(r7)
            zj0.p0 r2 = r6.f426316a
            r2.X(r0)
            java.lang.Object r7 = r7.a()
            if (r7 != r1) goto L8b
            goto L9c
        L8b:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L96
            xq0.d0 r7 = xq0.d0.f426280f
            goto L98
        L96:
            xq0.d0 r7 = xq0.d0.f426282h
        L98:
            r6.f(r7)
            goto L41
        L9c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: xq0.e1.b(xq0.e1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object c(e1 e1Var, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaterialImportHelper", "pauseImportPreview: importPreviewState " + e1Var.f426317b + ' ', null);
        int iOrdinal = e1Var.f426317b.ordinal();
        return (iOrdinal == 6 || iOrdinal == 7 || iOrdinal == 8) ? Boolean.FALSE : zj0.p0.K(e1Var.f426316a, false, continuation, 1, null);
    }

    public final boolean d() {
        return ph5.z.y0(new d0[]{d0.f426280f, d0.f426288q}).contains(this.f426317b);
    }

    public final boolean e() {
        return ph5.z.y0(new d0[]{d0.f426279e, d0.f426280f, d0.f426281g, d0.f426282h, d0.f426283i, d0.f426284m, d0.f426285n, d0.f426286o}).contains(this.f426317b);
    }

    public final void f(d0 d0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaterialImportHelper", "update importPreviewState : state " + this.f426317b + " -> " + d0Var, null);
        this.f426317b = d0Var;
    }
}
