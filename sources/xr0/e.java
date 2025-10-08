package xr0;

import di5.l;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import wr0.n;
import wr0.p;

/* loaded from: classes6.dex */
public final class e extends n {

    /* renamed from: m, reason: collision with root package name */
    public final byte[] f427207m;

    /* renamed from: n, reason: collision with root package name */
    public final int f427208n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(List cndUrls, byte[] bArr, int i16, xk5.a aVar, l rawCompletionCallback, i iVar) {
        super(p.f416760d, cndUrls, aVar, rawCompletionCallback, null);
        o.g(cndUrls, "cndUrls");
        o.g(rawCompletionCallback, "rawCompletionCallback");
        this.f427207m = bArr;
        this.f427208n = i16;
    }

    @Override // wr0.n
    public void c() {
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // wr0.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object e(java.lang.String r7, wr0.d r8, kotlin.coroutines.Continuation r9) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xr0.e.e(java.lang.String, wr0.d, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // wr0.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object g(java.util.List r7, kotlin.coroutines.Continuation r8) throws vr0.e {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xr0.e.g(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(java.lang.String r10, byte[] r11, int r12, kotlin.coroutines.Continuation r13) {
        /*
            r9 = this;
            boolean r0 = r13 instanceof xr0.b
            if (r0 == 0) goto L13
            r0 = r13
            xr0.b r0 = (xr0.b) r0
            int r1 = r0.f427200f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f427200f = r1
            goto L18
        L13:
            xr0.b r0 = new xr0.b
            r0.<init>(r9, r13)
        L18:
            r5 = r0
            java.lang.Object r13 = r5.f427198d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f427200f
            r2 = 1
            r8 = 0
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Throwable -> L8d
            goto L86
        L29:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L31:
            kotlin.ResultKt.throwOnFailure(r13)
            kotlin.Result$Companion r13 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L8d
            com.tencent.mm.modelbase.i r1 = new com.tencent.mm.modelbase.i     // Catch: java.lang.Throwable -> L8d
            r1.<init>()     // Catch: java.lang.Throwable -> L8d
            com.tencent.mm.modelbase.l r13 = new com.tencent.mm.modelbase.l     // Catch: java.lang.Throwable -> L8d
            r13.<init>()     // Catch: java.lang.Throwable -> L8d
            wq4.go0 r3 = new wq4.go0     // Catch: java.lang.Throwable -> L8d
            r3.<init>()     // Catch: java.lang.Throwable -> L8d
            r4 = 2
            r3.set(r4, r10)     // Catch: java.lang.Throwable -> L8d
            com.tencent.mm.protobuf.g r10 = new com.tencent.mm.protobuf.g     // Catch: java.lang.Throwable -> L8d
            int r4 = r11.length     // Catch: java.lang.Throwable -> L8d
            r10.<init>(r11, r8, r4)     // Catch: java.lang.Throwable -> L8d
            r11 = 4
            r3.set(r11, r10)     // Catch: java.lang.Throwable -> L8d
            java.lang.Integer r10 = java.lang.Integer.valueOf(r12)     // Catch: java.lang.Throwable -> L8d
            r11 = 5
            r3.set(r11, r10)     // Catch: java.lang.Throwable -> L8d
            r13.f66574a = r3     // Catch: java.lang.Throwable -> L8d
            wq4.ho0 r10 = new wq4.ho0     // Catch: java.lang.Throwable -> L8d
            r10.<init>()     // Catch: java.lang.Throwable -> L8d
            r13.f66575b = r10     // Catch: java.lang.Throwable -> L8d
            r10 = 15438(0x3c4e, float:2.1633E-41)
            r13.f66577d = r10     // Catch: java.lang.Throwable -> L8d
            java.lang.String r10 = "/cgi-bin/micromsg-bin/finderaimediagenerate"
            r13.f66576c = r10     // Catch: java.lang.Throwable -> L8d
            r13.f66578e = r8     // Catch: java.lang.Throwable -> L8d
            r13.f66579f = r8     // Catch: java.lang.Throwable -> L8d
            com.tencent.mm.modelbase.o r10 = r13.a()     // Catch: java.lang.Throwable -> L8d
            r1.k(r10)     // Catch: java.lang.Throwable -> L8d
            r10 = 0
            r4 = 0
            r6 = 3
            r7 = 0
            r5.f427200f = r2     // Catch: java.lang.Throwable -> L8d
            r2 = r10
            java.lang.Object r13 = ch0.h.a(r1, r2, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L8d
            if (r13 != r0) goto L86
            return r0
        L86:
            wq4.ho0 r13 = (wq4.ho0) r13     // Catch: java.lang.Throwable -> L8d
            java.lang.Object r10 = kotlin.Result.m311constructorimpl(r13)     // Catch: java.lang.Throwable -> L8d
            goto L98
        L8d:
            r10 = move-exception
            kotlin.Result$Companion r11 = kotlin.Result.INSTANCE
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m311constructorimpl(r10)
        L98:
            java.lang.Throwable r11 = kotlin.Result.m314exceptionOrNullimpl(r10)
            if (r11 != 0) goto L9f
            goto Laa
        L9f:
            java.lang.String r10 = "requestAIMediaGenerate cgi error"
            java.lang.Object[] r12 = new java.lang.Object[r8]
            java.lang.String r13 = "MicroMsg.AIGC.AIMGFinderSinglePollingTask"
            com.tencent.mm.sdk.platformtools.m2.n(r13, r11, r10, r12)
            r10 = 0
        Laa:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: xr0.e.h(java.lang.String, byte[], int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i(java.lang.String r10, kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof xr0.d
            if (r0 == 0) goto L13
            r0 = r11
            xr0.d r0 = (xr0.d) r0
            int r1 = r0.f427206f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f427206f = r1
            goto L18
        L13:
            xr0.d r0 = new xr0.d
            r0.<init>(r9, r11)
        L18:
            r5 = r0
            java.lang.Object r11 = r5.f427204d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f427206f
            r2 = 1
            r8 = 0
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L7b
            goto L74
        L29:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L31:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlin.Result$Companion r11 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L7b
            com.tencent.mm.modelbase.i r1 = new com.tencent.mm.modelbase.i     // Catch: java.lang.Throwable -> L7b
            r1.<init>()     // Catch: java.lang.Throwable -> L7b
            com.tencent.mm.modelbase.l r11 = new com.tencent.mm.modelbase.l     // Catch: java.lang.Throwable -> L7b
            r11.<init>()     // Catch: java.lang.Throwable -> L7b
            wq4.bz0 r3 = new wq4.bz0     // Catch: java.lang.Throwable -> L7b
            r3.<init>()     // Catch: java.lang.Throwable -> L7b
            r4 = 2
            r3.set(r4, r10)     // Catch: java.lang.Throwable -> L7b
            r11.f66574a = r3     // Catch: java.lang.Throwable -> L7b
            wq4.cz0 r10 = new wq4.cz0     // Catch: java.lang.Throwable -> L7b
            r10.<init>()     // Catch: java.lang.Throwable -> L7b
            r11.f66575b = r10     // Catch: java.lang.Throwable -> L7b
            r10 = 20628(0x5094, float:2.8906E-41)
            r11.f66577d = r10     // Catch: java.lang.Throwable -> L7b
            java.lang.String r10 = "/cgi-bin/micromsg-bin/findergetaimediaresult"
            r11.f66576c = r10     // Catch: java.lang.Throwable -> L7b
            r11.f66578e = r8     // Catch: java.lang.Throwable -> L7b
            r11.f66579f = r8     // Catch: java.lang.Throwable -> L7b
            com.tencent.mm.modelbase.o r10 = r11.a()     // Catch: java.lang.Throwable -> L7b
            r1.k(r10)     // Catch: java.lang.Throwable -> L7b
            r10 = 0
            r4 = 0
            r6 = 3
            r7 = 0
            r5.f427206f = r2     // Catch: java.lang.Throwable -> L7b
            r2 = r10
            java.lang.Object r11 = ch0.h.a(r1, r2, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L7b
            if (r11 != r0) goto L74
            return r0
        L74:
            wq4.cz0 r11 = (wq4.cz0) r11     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r10 = kotlin.Result.m311constructorimpl(r11)     // Catch: java.lang.Throwable -> L7b
            goto L86
        L7b:
            r10 = move-exception
            kotlin.Result$Companion r11 = kotlin.Result.INSTANCE
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m311constructorimpl(r10)
        L86:
            java.lang.Throwable r11 = kotlin.Result.m314exceptionOrNullimpl(r10)
            if (r11 != 0) goto L8d
            goto L97
        L8d:
            java.lang.String r10 = "FinderGetAIMediaResult cgi error"
            java.lang.Object[] r0 = new java.lang.Object[r8]
            java.lang.String r1 = "MicroMsg.AIGC.AIMGFinderSinglePollingTask"
            com.tencent.mm.sdk.platformtools.m2.n(r1, r11, r10, r0)
            r10 = 0
        L97:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: xr0.e.i(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
