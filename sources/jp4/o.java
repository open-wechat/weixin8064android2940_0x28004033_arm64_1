package jp4;

import ct4.f0;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Ljp4/o;", "Lct4/f0;", "Ljp4/p;", "Lft4/b;", "Lct4/r;", "pipeline", "<init>", "(Lct4/r;)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class o extends f0<p, ft4.b> {

    /* renamed from: e, reason: collision with root package name */
    public int f281880e;

    /* renamed from: f, reason: collision with root package name */
    public int f281881f;

    /* renamed from: g, reason: collision with root package name */
    public final long f281882g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(ct4.r pipeline) {
        super(pipeline);
        kotlin.jvm.internal.o.g(pipeline, "pipeline");
        this.f281880e = -1;
        this.f281881f = -1;
        this.f281882g = 60000L;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ct4.f0
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object i(ct4.z r10, jp4.p r11, kotlin.coroutines.Continuation r12) {
        /*
            r9 = this;
            boolean r10 = r12 instanceof jp4.k
            if (r10 == 0) goto L13
            r10 = r12
            jp4.k r10 = (jp4.k) r10
            int r0 = r10.f281866h
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r10.f281866h = r0
            goto L18
        L13:
            jp4.k r10 = new jp4.k
            r10.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r10.f281864f
            uh5.a r0 = uh5.a.f373049d
            int r1 = r10.f281866h
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            java.lang.Object r11 = r10.f281863e
            com.tencent.mm.storage.i8 r11 = (com.tencent.mm.storage.i8) r11
            java.lang.Object r10 = r10.f281862d
            jp4.o r10 = (jp4.o) r10
            kotlin.ResultKt.throwOnFailure(r12)
            goto L5d
        L2f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L37:
            kotlin.ResultKt.throwOnFailure(r12)
            com.tencent.mm.storage.i8 r12 = r11.f281883b
            dm.g r5 = r11.f281885d
            kotlin.jvm.internal.o.d(r5)
            com.tencent.mm.pluginsdk.model.app.d r6 = r11.f281884c
            jp4.n r11 = new jp4.n
            r8 = 0
            r3 = r11
            r4 = r12
            r7 = r9
            r3.<init>(r4, r5, r6, r7, r8)
            r10.f281862d = r9
            r10.f281863e = r12
            r10.f281866h = r2
            long r1 = r9.f281882g
            java.lang.Object r10 = kotlinx.coroutines.y3.b(r1, r11, r10)
            if (r10 != r0) goto L5b
            return r0
        L5b:
            r10 = r9
            r11 = r12
        L5d:
            r12 = 0
            java.lang.String r0 = "MicroMsg.SendFilePPC.SendFileAppMsgForCdnPPC"
            java.lang.String r1 = "return SendFileAppMsgForCdnDoneAction"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r12)
            jp4.j r12 = new jp4.j
            int r0 = r10.f281881f
            int r10 = r10.f281880e
            r12.<init>(r0, r10, r11)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: jp4.o.i(ct4.z, jp4.p, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
