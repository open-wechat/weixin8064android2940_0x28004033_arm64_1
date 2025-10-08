package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class p9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426627d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426628e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p9(ShootComposingPluginLayout shootComposingPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f426628e = shootComposingPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p9(this.f426628e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0069 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f426627d
            r2 = 2
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 0
            com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout r5 = r13.f426628e
            r6 = 1
            if (r1 == 0) goto L21
            if (r1 == r6) goto L1d
            if (r1 != r2) goto L15
            kotlin.ResultKt.throwOnFailure(r14)
            goto L72
        L15:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L1d:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L3c
        L21:
            kotlin.ResultKt.throwOnFailure(r14)
            em0.j r7 = r5.f65462q
            if (r7 == 0) goto L3f
            ki3.x3 r14 = com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout.X(r5)
            int r10 = r14.f290316f
            r11 = 0
            r13.f426627d = r6
            r8 = 0
            r9 = 1920(0x780, float:2.69E-42)
            r12 = r13
            java.lang.Object r14 = r7.x(r8, r9, r10, r11, r12)
            if (r14 != r0) goto L3c
            return r0
        L3c:
            oh5.l r14 = (oh5.l) r14
            goto L40
        L3f:
            r14 = r4
        L40:
            if (r14 != 0) goto L43
            return r3
        L43:
            java.lang.Object r1 = r14.f319907d
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            if (r1 != 0) goto L72
            com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r1 = r5.f65455J
            kotlin.jvm.internal.o.d(r1)
            java.lang.String r1 = r1.D
            java.lang.Object r14 = r14.f319908e     // Catch: java.io.IOException -> L6a
            android.graphics.Bitmap r14 = (android.graphics.Bitmap) r14     // Catch: java.io.IOException -> L6a
            android.graphics.Bitmap$CompressFormat r7 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.io.IOException -> L6a
            r8 = 100
            com.tencent.mm.sdk.platformtools.x.z0(r14, r8, r7, r1, r6)     // Catch: java.io.IOException -> L6a
            ph5.p0 r14 = ph5.p0.f327427d
            r13.f426627d = r2
            java.lang.Object r14 = com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout.i0(r5, r1, r4, r14, r13)
            if (r14 != r0) goto L72
            return r0
        L6a:
            java.lang.String r14 = "MicroMsg.ShootComposingPluginLayout"
            java.lang.String r0 = "save picture error"
            com.tencent.mm.sdk.platformtools.m2.e(r14, r0, r4)
        L72:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: xq0.p9.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
