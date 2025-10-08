package vi3;

import com.tencent.mm.plugin.recordvideo.plugin.professional.ProfessionalCameraKitPluginLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class i1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f382564d;

    /* renamed from: e */
    public int f382565e;

    /* renamed from: f */
    public final /* synthetic */ ProfessionalCameraKitPluginLayout f382566f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f382566f = professionalCameraKitPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i1(this.f382566f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00c5 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f382565e
            oh5.f0 r2 = oh5.f0.f319900a
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            com.tencent.mm.plugin.recordvideo.plugin.professional.ProfessionalCameraKitPluginLayout r7 = r13.f382566f
            if (r1 == 0) goto L2e
            if (r1 == r5) goto L2a
            if (r1 == r4) goto L21
            if (r1 != r3) goto L19
            kotlin.ResultKt.throwOnFailure(r14)
            goto Lc6
        L19:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L21:
            java.lang.Object r1 = r13.f382564d
            si3.v0 r1 = (si3.v0) r1
            kotlin.ResultKt.throwOnFailure(r14)
            goto L9f
        L2a:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L4a
        L2e:
            kotlin.ResultKt.throwOnFailure(r14)
            si3.n0 r14 = r7.N
            com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r1 = r7.getConfigProvider()
            kotlin.jvm.internal.o.d(r1)
            java.lang.String r1 = r1.D
            java.lang.String r8 = "inputPhotoPath"
            kotlin.jvm.internal.o.f(r1, r8)
            r13.f382565e = r5
            java.lang.Object r14 = r14.k(r1, r13)
            if (r14 != r0) goto L4a
            return r0
        L4a:
            r1 = r14
            si3.v0 r1 = (si3.v0) r1
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r8 = "take picture "
            r14.<init>(r8)
            int r8 = r1.f356642a
            r14.append(r8)
            java.lang.String r14 = r14.toString()
            java.lang.String r8 = "MicroMsg.ProfessionalCameraKitPluginLayout"
            com.tencent.mm.sdk.platformtools.m2.j(r8, r14, r6)
            int r14 = r1.f356642a
            if (r14 != 0) goto Lc6
            int r14 = com.tencent.mm.plugin.recordvideo.plugin.professional.ProfessionalCameraKitPluginLayout.f146637p1
            boolean r14 = r7.getEnableLandscape()
            r8 = 0
            if (r14 == 0) goto L72
            r14 = r8
            goto L7d
        L72:
            ki3.x3 r14 = r7.getOrientationPlugin()
            int r14 = r14.f290316f
            int r14 = -r14
            int r14 = r14 + 360
            int r14 = r14 % 360
        L7d:
            fn0.b r9 = r1.f356643b
            if (r9 == 0) goto L84
            java.lang.String r10 = r9.f231932j
            goto L85
        L84:
            r10 = r6
        L85:
            android.graphics.Bitmap$CompressFormat r11 = android.graphics.Bitmap.CompressFormat.JPEG
            if (r9 == 0) goto L8c
            java.lang.String r9 = r9.f231932j
            goto L8d
        L8c:
            r9 = r6
        L8d:
            r12 = 100
            com.tencent.mm.sdk.platformtools.x.u0(r10, r14, r11, r12, r9)
            r13.f382564d = r1
            r13.f382565e = r4
            vi3.l5 r14 = r7.D
            java.lang.Object r14 = r14.a(r8, r8, r13)
            if (r14 != r0) goto L9f
            return r0
        L9f:
            int r14 = com.tencent.mm.plugin.recordvideo.plugin.professional.ProfessionalCameraKitPluginLayout.f146637p1
            uh3.y r14 = r7.getNavigator()
            if (r14 == 0) goto Lae
            fn0.b r1 = r1.f356643b
            vh3.h r14 = (vh3.h) r14
            r14.e(r5, r1)
        Lae:
            r13.f382564d = r6
            r13.f382565e = r3
            kotlinx.coroutines.o0 r14 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r14 = kotlinx.coroutines.internal.b0.f293133a
            vi3.n1 r1 = new vi3.n1
            r1.<init>(r7, r6)
            java.lang.Object r14 = kotlinx.coroutines.l.g(r14, r1, r13)
            if (r14 != r0) goto Lc2
            goto Lc3
        Lc2:
            r14 = r2
        Lc3:
            if (r14 != r0) goto Lc6
            return r0
        Lc6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vi3.i1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
