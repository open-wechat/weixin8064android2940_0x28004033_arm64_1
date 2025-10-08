package uh3;

import com.tencent.mm.plugin.recordvideo.activity.TestActivity;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes10.dex */
public final class f0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f373009d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TestActivity f373010e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(TestActivity testActivity, Continuation continuation) {
        super(2, continuation);
        this.f373010e = testActivity;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f0(this.f373010e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007f A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f373009d
            oh5.f0 r2 = oh5.f0.f319900a
            com.tencent.mm.plugin.recordvideo.activity.TestActivity r3 = r9.f373010e
            r4 = 0
            r5 = 4
            r6 = 3
            r7 = 2
            r8 = 1
            if (r1 == 0) goto L2f
            if (r1 == r8) goto L2b
            if (r1 == r7) goto L27
            if (r1 == r6) goto L23
            if (r1 != r5) goto L1b
            kotlin.ResultKt.throwOnFailure(r10)
            goto L7f
        L1b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L23:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L70
        L27:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L60
        L2b:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L42
        L2f:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlinx.coroutines.o0 r10 = kotlinx.coroutines.p1.f293216c
            uh3.d0 r1 = new uh3.d0
            r1.<init>(r4)
            r9.f373009d = r8
            java.lang.Object r10 = kotlinx.coroutines.l.g(r10, r1, r9)
            if (r10 != r0) goto L42
            return r0
        L42:
            int r10 = com.tencent.mm.plugin.recordvideo.activity.TestActivity.f146425f
            com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitRecordViewLayout r10 = r3.L6()
            r9.f373009d = r7
            java.lang.String r1 = "MicroMsg.CameraKitRecordViewLayout"
            java.lang.String r7 = "startRecord"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r7, r4)
            wi3.l r10 = r10.f146587e
            r1 = 0
            java.lang.Object r10 = r10.j(r1, r1, r9)
            if (r10 != r0) goto L5c
            goto L5d
        L5c:
            r10 = r2
        L5d:
            if (r10 != r0) goto L60
            return r0
        L60:
            kotlinx.coroutines.o0 r10 = kotlinx.coroutines.p1.f293216c
            uh3.e0 r1 = new uh3.e0
            r1.<init>(r4)
            r9.f373009d = r6
            java.lang.Object r10 = kotlinx.coroutines.l.g(r10, r1, r9)
            if (r10 != r0) goto L70
            return r0
        L70:
            int r10 = com.tencent.mm.plugin.recordvideo.activity.TestActivity.f146425f
            com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitRecordViewLayout r10 = r3.L6()
            r9.f373009d = r5
            java.lang.Object r10 = r10.j(r9)
            if (r10 != r0) goto L7f
            return r0
        L7f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: uh3.f0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
