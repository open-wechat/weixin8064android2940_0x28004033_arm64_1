package qr4;

import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes13.dex */
public final class a extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f339407d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f339408e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l53.d f339409f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l53.e f339410g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, l53.d dVar, l53.e eVar, Continuation continuation) {
        super(2, continuation);
        this.f339408e = bVar;
        this.f339409f = dVar;
        this.f339410g = eVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f339408e, this.f339409f, this.f339410g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f339407d
            l53.e r2 = r8.f339410g
            l53.d r3 = r8.f339409f
            qr4.b r4 = r8.f339408e
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L22
            if (r1 == r6) goto L1e
            if (r1 != r5) goto L16
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4c
        L16:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1e:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L2e
        L22:
            kotlin.ResultKt.throwOnFailure(r9)
            r8.f339407d = r6
            java.lang.Object r9 = r4.d(r3, r2, r8)
            if (r9 != r0) goto L2e
            return r0
        L2e:
            com.tencent.mm.plugin.mediabasic.data.MediaErrorInfo r9 = (com.tencent.mm.plugin.mediabasic.data.MediaErrorInfo) r9
            r9.getClass()
            l53.h r1 = l53.h.f296037f
            l53.h r7 = r9.f139828d
            if (r7 != r1) goto L3a
            goto L3b
        L3a:
            r6 = 0
        L3b:
            if (r6 == 0) goto L5f
            qr4.c r9 = r4.f339411a
            if (r9 == 0) goto L50
            r8.f339407d = r5
            qr4.b r9 = (qr4.b) r9
            java.lang.Object r9 = r9.c(r3, r2, r8)
            if (r9 != r0) goto L4c
            return r0
        L4c:
            com.tencent.mm.plugin.mediabasic.data.MediaErrorInfo r9 = (com.tencent.mm.plugin.mediabasic.data.MediaErrorInfo) r9
            if (r9 != 0) goto L5f
        L50:
            r2 = -1
            java.lang.String r3 = "no chain handle video remux"
            com.tencent.mm.plugin.mediabasic.data.MediaErrorInfo r9 = new com.tencent.mm.plugin.mediabasic.data.MediaErrorInfo
            l53.h r1 = l53.h.f296035d
            r4 = 0
            r5 = 8
            r6 = 0
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
        L5f:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: qr4.a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
