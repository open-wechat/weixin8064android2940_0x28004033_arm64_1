package sl0;

import android.os.Bundle;
import kotlinx.coroutines.flow.h3;
import kotlinx.coroutines.flow.i2;

/* loaded from: classes13.dex */
public abstract class f0 extends q {

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f357102v = 0;

    /* renamed from: u, reason: collision with root package name */
    public final i2 f357103u = h3.a(new oh5.l(em0.g.f222062d, new Bundle()));

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object q(sl0.f0 r5, int r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof sl0.y
            if (r0 == 0) goto L13
            r0 = r7
            sl0.y r0 = (sl0.y) r0
            int r1 = r0.f357192f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f357192f = r1
            goto L18
        L13:
            sl0.y r0 = new sl0.y
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f357190d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f357192f
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L28
            kotlin.ResultKt.throwOnFailure(r7)
            goto L40
        L28:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L30:
            kotlin.ResultKt.throwOnFailure(r7)
            vl0.i r5 = r5.f357097e
            if (r5 == 0) goto L49
            r0.f357192f = r4
            java.lang.Object r7 = r5.f(r6, r0)
            if (r7 != r1) goto L40
            return r1
        L40:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r5 = r7.booleanValue()
            if (r5 == 0) goto L49
            r3 = r4
        L49:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: sl0.f0.q(sl0.f0, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object r(sl0.f0 r8, int r9, int r10, int r11, java.lang.String r12, boolean r13, kotlin.coroutines.Continuation r14) throws java.io.IOException {
        /*
            boolean r0 = r14 instanceof sl0.e0
            if (r0 == 0) goto L13
            r0 = r14
            sl0.e0 r0 = (sl0.e0) r0
            int r1 = r0.f357095h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f357095h = r1
            goto L18
        L13:
            sl0.e0 r0 = new sl0.e0
            r0.<init>(r8, r14)
        L18:
            r6 = r0
            java.lang.Object r14 = r6.f357093f
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f357095h
            r7 = 1
            if (r1 == 0) goto L39
            if (r1 != r7) goto L31
            java.lang.Object r8 = r6.f357092e
            r12 = r8
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r8 = r6.f357091d
            sl0.f0 r8 = (sl0.f0) r8
            kotlin.ResultKt.throwOnFailure(r14)
            goto L51
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L39:
            kotlin.ResultKt.throwOnFailure(r14)
            r6.f357091d = r8
            r6.f357092e = r12
            r6.f357095h = r7
            r8.getClass()
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r13
            java.lang.Object r14 = s(r1, r2, r3, r4, r5, r6)
            if (r14 != r0) goto L51
            return r0
        L51:
            oh5.l r14 = (oh5.l) r14
            java.lang.Object r9 = r14.f319907d
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            if (r9 != 0) goto L8e
            java.lang.Object r9 = r14.f319908e
            android.graphics.Bitmap r9 = (android.graphics.Bitmap) r9
            r10 = 100
            android.graphics.Bitmap$CompressFormat r11 = android.graphics.Bitmap.CompressFormat.JPEG
            com.tencent.mm.sdk.platformtools.x.z0(r9, r10, r11, r12, r7)
            long r9 = com.tencent.mm.vfs.w6.l(r12)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "takePicture size:"
            r11.<init>(r12)
            r11.append(r9)
            java.lang.String r11 = r11.toString()
            r12 = 0
            java.lang.String r13 = "MicroMsg.Camera.CameraKit"
            com.tencent.mm.sdk.platformtools.m2.j(r13, r11, r12)
            dm0.a r11 = dm0.a.f214982a
            int r8 = r8.f357096d
            com.tencent.mm.autogen.mmdata.rpt.CameraReportStruct r8 = r11.a(r8)
            if (r8 == 0) goto L8e
            int r9 = (int) r9
            r8.A = r9
        L8e:
            java.lang.Object r8 = r14.f319907d
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: sl0.f0.r(sl0.f0, int, int, int, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object s(sl0.f0 r9, int r10, int r11, int r12, boolean r13, kotlin.coroutines.Continuation r14) {
        /*
            boolean r0 = r14 instanceof sl0.d0
            if (r0 == 0) goto L13
            r0 = r14
            sl0.d0 r0 = (sl0.d0) r0
            int r1 = r0.f357089h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f357089h = r1
            goto L18
        L13:
            sl0.d0 r0 = new sl0.d0
            r0.<init>(r9, r14)
        L18:
            r6 = r0
            java.lang.Object r14 = r6.f357087f
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f357089h
            r2 = 1
            if (r1 == 0) goto L38
            if (r1 != r2) goto L30
            long r9 = r6.f357086e
            java.lang.Object r11 = r6.f357085d
            sl0.f0 r11 = (sl0.f0) r11
            kotlin.ResultKt.throwOnFailure(r14)
            r7 = r9
            r9 = r11
            goto L61
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L38:
            kotlin.ResultKt.throwOnFailure(r14)
            vl0.i r1 = r9.f357097e
            if (r1 != 0) goto L4c
            oh5.l r9 = new oh5.l
            java.lang.Integer r10 = new java.lang.Integer
            r11 = -2
            r10.<init>(r11)
            r11 = 0
            r9.<init>(r10, r11)
            return r9
        L4c:
            long r7 = java.lang.System.currentTimeMillis()
            r6.f357085d = r9
            r6.f357086e = r7
            r6.f357089h = r2
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            java.lang.Object r14 = r1.l(r2, r3, r4, r5, r6)
            if (r14 != r0) goto L61
            return r0
        L61:
            android.graphics.Bitmap r14 = (android.graphics.Bitmap) r14
            dm0.a r10 = dm0.a.f214982a
            int r11 = r9.f357096d
            r12 = 0
            if (r14 == 0) goto L6f
            int r13 = r14.getWidth()
            goto L70
        L6f:
            r13 = r12
        L70:
            if (r14 == 0) goto L77
            int r0 = r14.getHeight()
            goto L78
        L77:
            r0 = r12
        L78:
            com.tencent.mm.autogen.mmdata.rpt.CameraReportStruct r11 = r10.a(r11)
            if (r11 == 0) goto L82
            r11.B = r13
            r11.C = r0
        L82:
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r7
            int r9 = r9.f357096d
            com.tencent.mm.autogen.mmdata.rpt.CameraReportStruct r9 = r10.a(r9)
            if (r9 == 0) goto L91
            r9.f52855u = r0
        L91:
            if (r14 != 0) goto L94
            r12 = -1
        L94:
            oh5.l r9 = new oh5.l
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r12)
            r9.<init>(r10, r14)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: sl0.f0.s(sl0.f0, int, int, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ql0.b0
    public void setCustomRender(ql0.c cVar) {
        k().setCustomRender(cVar);
    }
}
