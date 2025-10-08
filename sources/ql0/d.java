package ql0;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f337921d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f337922e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(x xVar, Continuation continuation) {
        super(2, continuation);
        this.f337922e = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f337922e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f337921d
            r2 = 0
            r3 = 2
            r4 = 1
            oh5.f0 r5 = oh5.f0.f319900a
            if (r1 == 0) goto L20
            if (r1 == r4) goto L1c
            if (r1 != r3) goto L14
            kotlin.ResultKt.throwOnFailure(r9)
            goto L8e
        L14:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1c:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4a
        L20:
            kotlin.ResultKt.throwOnFailure(r9)
            ql0.x r9 = r8.f337922e
            android.graphics.SurfaceTexture r9 = r9.f337970h
            if (r9 == 0) goto L2c
            r9.updateTexImage()
        L2c:
            ql0.x r9 = r8.f337922e
            boolean r1 = r9.f337978s
            if (r1 != 0) goto L8e
            boolean r1 = r9.f337980u
            if (r1 == 0) goto L8e
            boolean r1 = r9.f337979t
            if (r1 == 0) goto L3d
            r9.f337979t = r2
            return r5
        L3d:
            cm0.p r1 = r9.f337973n
            lm0.c r9 = r9.f337969g
            r8.f337921d = r4
            java.lang.Object r9 = r1.k(r9, r8)
            if (r9 != r0) goto L4a
            return r0
        L4a:
            ql0.x r9 = r8.f337922e
            boolean r9 = r9.f337982w
            if (r9 == 0) goto L8e
            r9 = 0
            java.lang.String r1 = "MicroMsg.Camera.GLEnvBuilder"
            java.lang.String r4 = "isFirstFrame"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r4, r9)
            ql0.x r9 = r8.f337922e
            r9.f337982w = r2
            kotlinx.coroutines.flow.i2 r9 = r9.f337983x
            if (r9 == 0) goto L8e
            em0.g r1 = em0.g.f222068m
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            ql0.x r4 = r8.f337922e
            am0.k r6 = r4.f337972m
            am0.j r6 = r6.f4316c
            int r6 = r6.f4312a
            java.lang.String r7 = "camera_int_1"
            r2.putInt(r7, r6)
            am0.k r4 = r4.f337972m
            am0.j r4 = r4.f4316c
            int r4 = r4.f4313b
            java.lang.String r6 = "camera_int_2"
            r2.putInt(r6, r4)
            oh5.l r4 = new oh5.l
            r4.<init>(r1, r2)
            r8.f337921d = r3
            kotlinx.coroutines.flow.g3 r9 = (kotlinx.coroutines.flow.g3) r9
            r9.emit(r4, r8)
            if (r5 != r0) goto L8e
            return r0
        L8e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ql0.d.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
