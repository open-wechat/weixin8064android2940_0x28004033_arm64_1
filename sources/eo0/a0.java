package eo0;

import android.os.Handler;
import android.os.Looper;
import zj0.s0;

/* loaded from: classes12.dex */
public final class a0 implements ko0.f {

    /* renamed from: a, reason: collision with root package name */
    public final s0 f222356a;

    /* renamed from: b, reason: collision with root package name */
    public final l f222357b;

    /* renamed from: c, reason: collision with root package name */
    public final s f222358c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f222359d;

    public a0(s0 internalService, l subtitleCallback) {
        kotlin.jvm.internal.o.g(internalService, "internalService");
        kotlin.jvm.internal.o.g(subtitleCallback, "subtitleCallback");
        this.f222356a = internalService;
        this.f222357b = subtitleCallback;
        this.f222358c = new s(this);
        this.f222359d = new Handler(Looper.getMainLooper());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // ko0.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(ko0.c r28, kotlin.coroutines.Continuation r29) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: eo0.a0.a(ko0.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ko0.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(java.lang.String r13, ko0.e r14, kotlin.coroutines.Continuation r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof eo0.u
            if (r0 == 0) goto L13
            r0 = r15
            eo0.u r0 = (eo0.u) r0
            int r1 = r0.f222440i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f222440i = r1
            goto L18
        L13:
            eo0.u r0 = new eo0.u
            r0.<init>(r12, r15)
        L18:
            java.lang.Object r15 = r0.f222438g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f222440i
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r13 = r0.f222436e
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r14 = r0.f222435d
            eo0.a0 r14 = (eo0.a0) r14
            kotlin.ResultKt.throwOnFailure(r15)
            goto L93
        L2f:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L37:
            kotlin.ResultKt.throwOnFailure(r15)
            ko0.s r14 = r14.f291763b
            ko0.b r14 = (ko0.b) r14
            com.tencent.maas.speech.MJAsyncSpeechSubmitResponseInfo r15 = r14.f291754a
            if (r15 != 0) goto L52
            java.lang.String r14 = "VideoSubtitleTaskExecutor"
            java.lang.String r15 = "queryGroupResult: responseInfo  == null"
            r0 = 0
            com.tencent.mm.sdk.platformtools.m2.e(r14, r15, r0)
            eo0.s r14 = r12.f222358c
            r14.a(r13, r0)
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            return r13
        L52:
            r0.f222435d = r12
            r0.f222436e = r13
            r0.f222437f = r14
            r0.f222440i = r3
            th5.n r15 = new th5.n
            kotlin.coroutines.Continuation r0 = uh5.f.b(r0)
            r15.<init>(r0)
            com.tencent.maas.speech.MJAsyncSpeechSubmitResponseInfo r0 = r14.f291754a
            java.lang.String r6 = r0.f29983a
            java.lang.String r2 = "getSubmitTaskID(...)"
            kotlin.jvm.internal.o.f(r6, r2)
            long r7 = r14.f291755b
            float r9 = r14.f291756c
            java.lang.String r14 = "getContextBuff(...)"
            java.nio.ByteBuffer r10 = r0.f29986d
            kotlin.jvm.internal.o.f(r10, r14)
            eo0.v r11 = new eo0.v
            r11.<init>(r15)
            android.os.Handler r14 = r12.f222359d
            eo0.x r2 = new eo0.x
            r4 = r2
            r5 = r12
            r4.<init>(r5, r6, r7, r9, r10, r11)
            int r0 = r0.f29985c
            long r4 = (long) r0
            r14.postDelayed(r2, r4)
            java.lang.Object r15 = r15.a()
            if (r15 != r1) goto L92
            return r1
        L92:
            r14 = r12
        L93:
            wq4.o34 r15 = (wq4.o34) r15
            eo0.s r14 = r14.f222358c
            r14.a(r13, r15)
            if (r15 == 0) goto L9d
            goto L9e
        L9d:
            r3 = 0
        L9e:
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r3)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: eo0.a0.b(java.lang.String, ko0.e, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ko0.f
    public void cancel() {
        this.f222359d.removeCallbacksAndMessages(null);
        this.f222358c.onCancel();
    }
}
