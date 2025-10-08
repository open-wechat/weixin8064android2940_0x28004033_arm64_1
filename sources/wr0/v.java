package wr0;

import java.util.List;

/* loaded from: classes6.dex */
public abstract class v {

    /* renamed from: a, reason: collision with root package name */
    public final List f416778a;

    /* renamed from: b, reason: collision with root package name */
    public n f416779b;

    public v(List filePaths) {
        kotlin.jvm.internal.o.g(filePaths, "filePaths");
        this.f416778a = filePaths;
    }

    public abstract n a(List list, di5.l lVar);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(java.util.List r8, wr0.o r9, kotlin.coroutines.Continuation r10) throws vr0.e {
        /*
            r7 = this;
            boolean r0 = r10 instanceof wr0.q
            if (r0 == 0) goto L13
            r0 = r10
            wr0.q r0 = (wr0.q) r0
            int r1 = r0.f416766g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f416766g = r1
            goto L18
        L13:
            wr0.q r0 = new wr0.q
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f416764e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f416766g
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2a
            long r8 = r0.f416763d
            kotlin.ResultKt.throwOnFailure(r10)
            goto L51
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            kotlin.ResultKt.throwOnFailure(r10)
            long r5 = java.lang.System.currentTimeMillis()
            vr0.h r10 = vr0.h.f385616a
            wr0.p r2 = r7.d()
            kotlinx.coroutines.e1 r8 = r10.a(r8, r2, r9, r3)
            r0.f416763d = r5
            r0.f416766g = r4
            kotlinx.coroutines.f1 r8 = (kotlinx.coroutines.f1) r8
            java.lang.Object r10 = r8.f(r0)
            if (r10 != r1) goto L50
            return r1
        L50:
            r8 = r5
        L51:
            java.util.List r10 = (java.util.List) r10
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r8
            com.tencent.mm.autogen.mmdata.rpt.MaasAITemplateMakeReportStruct r8 = zr0.a.f447198a
            if (r8 != 0) goto L5d
            goto L5f
        L5d:
            r8.f56112j = r0
        L5f:
            boolean r8 = r10.isEmpty()
            if (r8 != 0) goto L85
            java.util.Iterator r8 = r10.iterator()
        L69:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L82
            java.lang.Object r9 = r8.next()
            r0 = r9
            java.lang.String r0 = (java.lang.String) r0
            int r0 = r0.length()
            if (r0 != 0) goto L7e
            r0 = r4
            goto L7f
        L7e:
            r0 = 0
        L7f:
            if (r0 == 0) goto L69
            r3 = r9
        L82:
            if (r3 != 0) goto L85
            return r10
        L85:
            vr0.e r8 = new vr0.e
            r9 = -5
            java.lang.String r10 = "AIMediaSnsGenerator requestGenerating error"
            r8.<init>(r9, r10)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: wr0.v.b(java.util.List, wr0.o, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|2|(2:4|(1:6)(1:7))(0)|8|(1:(1:(1:(3:13|43|44)(2:14|15))(3:16|31|(2:33|(4:35|(1:38)|39|(1:41)(3:42|43|44))(2:45|46))(4:47|(1:50)|51|52)))(1:17))(2:18|(1:20)(1:21))|22|53|23|27|(1:29)(3:30|31|(0)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00d3, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d4, code lost:
    
        r8 = kotlin.Result.INSTANCE;
        kotlin.Result.m311constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(wr0.o r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wr0.v.c(wr0.o, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public abstract p d();

    public abstract Object e(String str, List list);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(java.util.List r8, wr0.o r9, kotlin.coroutines.Continuation r10) throws vr0.e {
        /*
            r7 = this;
            boolean r0 = r10 instanceof wr0.u
            if (r0 == 0) goto L13
            r0 = r10
            wr0.u r0 = (wr0.u) r0
            int r1 = r0.f416777f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f416777f = r1
            goto L18
        L13:
            wr0.u r0 = new wr0.u
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f416775d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f416777f
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L31
            if (r2 != r5) goto L29
            kotlin.ResultKt.throwOnFailure(r10)
            goto L7a
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            kotlin.ResultKt.throwOnFailure(r10)
            java.util.Iterator r10 = r8.iterator()
        L38:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto L4d
            java.lang.Object r2 = r10.next()
            r6 = r2
            java.lang.String r6 = (java.lang.String) r6
            boolean r6 = com.tencent.mm.vfs.w6.k(r6)
            r6 = r6 ^ r5
            if (r6 == 0) goto L38
            goto L4e
        L4d:
            r2 = r4
        L4e:
            java.lang.String r2 = (java.lang.String) r2
            r10 = -1
            if (r2 != 0) goto Lb9
            v55.c1 r2 = v55.c1.f378898a
            com.tencent.mm.repairer.config.mjtemplate.RepairerConfigSnsAITemplatePostError r6 = new com.tencent.mm.repairer.config.mjtemplate.RepairerConfigSnsAITemplatePostError
            r6.<init>()
            int r2 = r2.g(r6)
            if (r2 != r5) goto L62
            r2 = r5
            goto L63
        L62:
            r2 = r3
        L63:
            if (r2 != 0) goto Lac
            vr0.h r10 = vr0.h.f385616a
            wr0.p r2 = r7.d()
            kotlinx.coroutines.e1 r8 = r10.b(r8, r2, r9)
            r0.f416777f = r5
            kotlinx.coroutines.f1 r8 = (kotlinx.coroutines.f1) r8
            java.lang.Object r10 = r8.f(r0)
            if (r10 != r1) goto L7a
            return r1
        L7a:
            java.util.List r10 = (java.util.List) r10
            boolean r8 = r10.isEmpty()
            if (r8 != 0) goto La2
            java.util.Iterator r8 = r10.iterator()
        L86:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L9f
            java.lang.Object r9 = r8.next()
            r0 = r9
            java.lang.String r0 = (java.lang.String) r0
            int r0 = r0.length()
            if (r0 != 0) goto L9b
            r0 = r5
            goto L9c
        L9b:
            r0 = r3
        L9c:
            if (r0 == 0) goto L86
            r4 = r9
        L9f:
            if (r4 != 0) goto La2
            return r10
        La2:
            vr0.e r8 = new vr0.e
            r9 = -2
            java.lang.String r10 = "upload fail"
            r8.<init>(r9, r10)
            throw r8
        Lac:
            java.lang.String r8 = "MicroMsg.AIGC.AIMediaGenerator"
            java.lang.String r9 = "RepairerLogic Make Local Error"
            com.tencent.mm.sdk.platformtools.m2.e(r8, r9, r4)
            vr0.e r8 = new vr0.e
            r8.<init>(r10, r9)
            throw r8
        Lb9:
            vr0.e r8 = new vr0.e
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "File:"
            r9.<init>(r0)
            r9.append(r2)
            java.lang.String r0 = " upload fail"
            r9.append(r0)
            java.lang.String r9 = r9.toString()
            r8.<init>(r10, r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: wr0.v.f(java.util.List, wr0.o, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
