package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ze extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f109269d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f109270e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ vf f109271f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qb2.fd f109272g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze(vf vfVar, qb2.fd fdVar, Continuation continuation) {
        super(2, continuation);
        this.f109271f = vfVar;
        this.f109272g = fdVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        ze zeVar = new ze(this.f109271f, this.f109272g, continuation);
        zeVar.f109270e = obj;
        return zeVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ze) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0033 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0077 A[Catch: Exception -> 0x00af, TryCatch #0 {Exception -> 0x00af, blocks: (B:13:0x0039, B:15:0x0077, B:16:0x007d, B:22:0x0089, B:24:0x0091, B:30:0x00a3, B:31:0x00aa), top: B:35:0x0039 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007d A[Catch: Exception -> 0x00af, TryCatch #0 {Exception -> 0x00af, blocks: (B:13:0x0039, B:15:0x0077, B:16:0x007d, B:22:0x0089, B:24:0x0091, B:30:0x00a3, B:31:0x00aa), top: B:35:0x0039 }] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v5, types: [com.tencent.mm.plugin.finder.live.plugin.ze] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [java.lang.Object, oh5.f0] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0031 -> B:12:0x0034). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Class<zd2.t4> r0 = zd2.t4.class
            java.lang.String r1 = "Finder.LiveCommentPlugin"
            uh5.a r2 = uh5.a.f373049d
            int r3 = r13.f109269d
            r4 = 1
            if (r3 == 0) goto L1e
            if (r3 != r4) goto L16
            java.lang.Object r3 = r13.f109270e
            kotlinx.coroutines.x0 r3 = (kotlinx.coroutines.x0) r3
            kotlin.ResultKt.throwOnFailure(r14)
            r14 = r13
            goto L34
        L16:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L1e:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.Object r14 = r13.f109270e
            kotlinx.coroutines.x0 r14 = (kotlinx.coroutines.x0) r14
            r3 = r14
            r14 = r13
        L27:
            r14.f109270e = r3
            r14.f109269d = r4
            r5 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r5 = kotlinx.coroutines.j1.b(r5, r14)
            if (r5 != r2) goto L34
            return r2
        L34:
            qb2.fd r5 = r14.f109272g
            com.tencent.mm.plugin.finder.live.plugin.vf r6 = r14.f109271f
            r7 = 0
            od2.i2 r8 = r6.F     // Catch: java.lang.Exception -> Laf
            java.util.ArrayList r8 = r8.f318257m     // Catch: java.lang.Exception -> Laf
            int r8 = r8.indexOf(r5)     // Catch: java.lang.Exception -> Laf
            androidx.lifecycle.c1 r9 = r6.P0(r0)     // Catch: java.lang.Exception -> Laf
            zd2.t4 r9 = (zd2.t4) r9     // Catch: java.lang.Exception -> Laf
            int r9 = r9.f444093q     // Catch: java.lang.Exception -> Laf
            androidx.lifecycle.c1 r10 = r6.P0(r0)     // Catch: java.lang.Exception -> Laf
            zd2.t4 r10 = (zd2.t4) r10     // Catch: java.lang.Exception -> Laf
            int r10 = r10.f444092p     // Catch: java.lang.Exception -> Laf
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Laf
            r11.<init>()     // Catch: java.lang.Exception -> Laf
            java.lang.String r12 = "#onStickTopShowingTitleMsgReceived indexInCommentList="
            r11.append(r12)     // Catch: java.lang.Exception -> Laf
            r11.append(r8)     // Catch: java.lang.Exception -> Laf
            java.lang.String r12 = " firstVisible="
            r11.append(r12)     // Catch: java.lang.Exception -> Laf
            r11.append(r9)     // Catch: java.lang.Exception -> Laf
            java.lang.String r12 = " lastVisible="
            r11.append(r12)     // Catch: java.lang.Exception -> Laf
            r11.append(r10)     // Catch: java.lang.Exception -> Laf
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Exception -> Laf
            com.tencent.mm.sdk.platformtools.m2.j(r1, r11, r7)     // Catch: java.lang.Exception -> Laf
            if (r8 >= 0) goto L7d
            com.tencent.mm.plugin.finder.live.plugin.ae r5 = com.tencent.mm.plugin.finder.live.plugin.vf.f108684y0     // Catch: java.lang.Exception -> Laf
            r6.F1()     // Catch: java.lang.Exception -> Laf
            goto L27
        L7d:
            int r9 = r9 + 1
            r11 = 0
            if (r9 > r8) goto L86
            if (r8 > r10) goto L86
            r12 = r4
            goto L87
        L86:
            r12 = r11
        L87:
            if (r12 == 0) goto L9c
            android.view.View r12 = r6.f108693u     // Catch: java.lang.Exception -> Laf
            boolean r12 = r12.isShown()     // Catch: java.lang.Exception -> Laf
            if (r12 == 0) goto L9c
            kotlinx.coroutines.y0.e(r3, r7, r4, r7)     // Catch: java.lang.Exception -> Laf
            com.tencent.mm.plugin.finder.live.plugin.ae r5 = com.tencent.mm.plugin.finder.live.plugin.vf.f108684y0     // Catch: java.lang.Exception -> Laf
            r6.F1()     // Catch: java.lang.Exception -> Laf
            oh5.f0 r14 = oh5.f0.f319900a     // Catch: java.lang.Exception -> Laf
            return r14
        L9c:
            if (r9 > r8) goto La1
            if (r8 > r10) goto La1
            r11 = r4
        La1:
            if (r11 == 0) goto Laa
            com.tencent.mm.plugin.finder.live.plugin.ae r5 = com.tencent.mm.plugin.finder.live.plugin.vf.f108684y0     // Catch: java.lang.Exception -> Laf
            r6.F1()     // Catch: java.lang.Exception -> Laf
            goto L27
        Laa:
            com.tencent.mm.plugin.finder.live.plugin.vf.t1(r6, r5)     // Catch: java.lang.Exception -> Laf
            goto L27
        Laf:
            r5 = move-exception
            java.lang.String r5 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r1, r5, r7)
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.ze.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
