package xl0;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.util.SizeF;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.i2;
import oh5.f0;
import ph5.z;
import ql0.x;
import ql0.y;

/* loaded from: classes13.dex */
public final class s extends vl0.f {
    public final b A;
    public final p B;
    public final h C;
    public final i D;

    /* renamed from: t, reason: collision with root package name */
    public final CameraManager f424644t;

    /* renamed from: u, reason: collision with root package name */
    public int f424645u;

    /* renamed from: v, reason: collision with root package name */
    public CaptureRequest.Builder f424646v;

    /* renamed from: w, reason: collision with root package name */
    public CameraDevice f424647w;

    /* renamed from: x, reason: collision with root package name */
    public CameraCharacteristics f424648x;

    /* renamed from: y, reason: collision with root package name */
    public CameraCaptureSession f424649y;

    /* renamed from: z, reason: collision with root package name */
    public final t f424650z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(i2 stateFlow, int i16) {
        super(i16);
        kotlin.jvm.internal.o.g(stateFlow, "stateFlow");
        Object systemService = a3.f181960a.getSystemService("camera");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
        this.f424644t = (CameraManager) systemService;
        this.f424645u = 1;
        this.f424650z = new t();
        this.A = new b();
        this.B = new p(this);
        this.C = new h(this, i16);
        this.D = new i(i16, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object I(xl0.s r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xl0.s.I(xl0.s, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object J(xl0.s r9, kotlin.coroutines.Continuation r10) throws android.hardware.camera2.CameraAccessException {
        /*
            r9.getClass()
            boolean r0 = r10 instanceof xl0.k
            if (r0 == 0) goto L16
            r0 = r10
            xl0.k r0 = (xl0.k) r0
            int r1 = r0.f424625h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f424625h = r1
            goto L1b
        L16:
            xl0.k r0 = new xl0.k
            r0.<init>(r9, r10)
        L1b:
            java.lang.Object r10 = r0.f424623f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f424625h
            r3 = 0
            r4 = 0
            java.lang.String r5 = "MicroMsg.Camera.Camera2Impl"
            r6 = 1
            if (r2 == 0) goto L43
            if (r2 != r6) goto L3b
            java.lang.Object r9 = r0.f424622e
            android.hardware.camera2.CameraDevice r9 = (android.hardware.camera2.CameraDevice) r9
            java.lang.Object r0 = r0.f424621d
            xl0.s r0 = (xl0.s) r0
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: android.hardware.camera2.CameraAccessException -> L38
            r2 = r9
            r9 = r0
            goto L98
        L38:
            r9 = move-exception
            goto Lac
        L3b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L43:
            kotlin.ResultKt.throwOnFailure(r10)
            am0.d r10 = r9.f384197n
            am0.k r10 = r10.f4299b
            am0.j r10 = r10.f4314a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r7 = "createCaptureSession >> "
            r2.<init>(r7)
            int r7 = r10.f4312a
            r2.append(r7)
            java.lang.String r7 = ", "
            r2.append(r7)
            int r8 = r10.f4313b
            r2.append(r8)
            r2.append(r7)
            java.lang.Thread r8 = java.lang.Thread.currentThread()
            r2.append(r8)
            r2.append(r7)
            android.hardware.camera2.CameraDevice r7 = r9.f424647w
            if (r7 == 0) goto L78
            int r7 = r7.hashCode()
            goto L79
        L78:
            r7 = r4
        L79:
            r2.append(r7)
            java.lang.String r2 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r5, r2, r3)
            android.hardware.camera2.CameraDevice r2 = r9.f424647w     // Catch: android.hardware.camera2.CameraAccessException -> La9
            if (r2 == 0) goto Lc8
            int r7 = r10.f4312a     // Catch: android.hardware.camera2.CameraAccessException -> La9
            int r10 = r10.f4313b     // Catch: android.hardware.camera2.CameraAccessException -> La9
            r0.f424621d = r9     // Catch: android.hardware.camera2.CameraAccessException -> La9
            r0.f424622e = r2     // Catch: android.hardware.camera2.CameraAccessException -> La9
            r0.f424625h = r6     // Catch: android.hardware.camera2.CameraAccessException -> La9
            java.lang.Object r10 = r9.M(r7, r10, r0)     // Catch: android.hardware.camera2.CameraAccessException -> La9
            if (r10 != r1) goto L98
            goto Lca
        L98:
            java.util.List r10 = (java.util.List) r10     // Catch: android.hardware.camera2.CameraAccessException -> La9
            xl0.p r0 = r9.B     // Catch: android.hardware.camera2.CameraAccessException -> La9
            ql0.y r1 = r9.f384193g     // Catch: android.hardware.camera2.CameraAccessException -> La9
            kotlin.jvm.internal.o.d(r1)     // Catch: android.hardware.camera2.CameraAccessException -> La9
            sl0.m r1 = (sl0.m) r1     // Catch: android.hardware.camera2.CameraAccessException -> La9
            android.os.Handler r1 = r1.f357162o     // Catch: android.hardware.camera2.CameraAccessException -> La9
            r2.createCaptureSession(r10, r0, r1)     // Catch: android.hardware.camera2.CameraAccessException -> La9
            goto Lc8
        La9:
            r10 = move-exception
            r0 = r9
            r9 = r10
        Lac:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r1 = "createCaptureSession error >> "
            r10.<init>(r1)
            java.lang.String r9 = r9.getMessage()
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r5, r9, r3)
            dm0.a r9 = dm0.a.f214982a
            int r10 = r0.f384190d
            r9.b(r10, r4)
        Lc8:
            oh5.f0 r1 = oh5.f0.f319900a
        Lca:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: xl0.s.J(xl0.s, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // vl0.f
    public void F(int i16) {
        this.f384197n.f4302e = i16;
        x xVar = this.f384194h;
        kotlin.jvm.internal.o.d(xVar);
        am0.j jVar = xVar.f337972m.f4314a;
        m2.j("MicroMsg.Camera.Camera2Impl", "updateFocusParam >> " + i16 + ", " + jVar.f4313b + ", " + jVar.f4312a, null);
        this.A.a(w() ^ true, i16, B().f4312a, B().f4313b, jVar.f4312a, jVar.f4313b);
    }

    public final void K() {
        m2.j("MicroMsg.Camera.Camera2Impl", "close >> " + Thread.currentThread(), null);
        CameraCaptureSession cameraCaptureSession = this.f424649y;
        if (cameraCaptureSession != null) {
            cameraCaptureSession.close();
        }
        this.f424649y = null;
        CameraDevice cameraDevice = this.f424647w;
        if (cameraDevice != null) {
            cameraDevice.close();
        }
        this.f424647w = null;
        this.f424646v = null;
        this.f424648x = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object L(boolean r23, kotlin.coroutines.Continuation r24) throws android.hardware.camera2.CameraAccessException {
        /*
            Method dump skipped, instructions count: 309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xl0.s.L(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x017a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object M(int r13, int r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xl0.s.M(int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void N(CaptureRequest.Key key, int i16) {
        m2.j("MicroMsg.Camera.Camera2Impl", "makeCaptureRequest key:" + key + " value:" + i16, null);
        CaptureRequest.Builder builder = this.f424646v;
        if (builder != null) {
            builder.set(key, Integer.valueOf(i16));
        }
        O();
    }

    public final Integer O() {
        CaptureRequest captureRequestBuild;
        Integer numValueOf;
        try {
            m2.j("MicroMsg.Camera.Camera2Impl", "setSessionReq >> " + Thread.currentThread(), null);
            CaptureRequest.Builder builder = this.f424646v;
            if (builder != null && (captureRequestBuild = builder.build()) != null) {
                CameraCaptureSession cameraCaptureSession = this.f424649y;
                if (cameraCaptureSession != null) {
                    i iVar = this.D;
                    y yVar = this.f384193g;
                    numValueOf = Integer.valueOf(cameraCaptureSession.setRepeatingRequest(captureRequestBuild, iVar, yVar != null ? ((sl0.m) yVar).f357162o : null));
                } else {
                    numValueOf = null;
                }
                m2.j("MicroMsg.Camera.Camera2Impl", "setSessionReq captureSession:" + this.f424649y + " sequence:" + numValueOf, null);
                return numValueOf;
            }
            return -1;
        } catch (CameraAccessException unused) {
            m2.e("MicroMsg.Camera.Camera2Impl", "setRepeatingRequest failed, errMsg: ", null);
            return -1;
        }
    }

    @Override // vl0.i
    public Float a() {
        m2.j("MicroMsg.Camera.Camera2Impl", "onZoomOut", null);
        y yVar = this.f384193g;
        if (yVar != null) {
            ((sl0.m) yVar).m("onZoomOut", new n(this, null));
        }
        return null;
    }

    @Override // vl0.i
    public Float b() {
        m2.j("MicroMsg.Camera.Camera2Impl", "onZoomIn", null);
        y yVar = this.f384193g;
        if (yVar != null) {
            ((sl0.m) yVar).m("onZoomIn", new m(this, null));
        }
        return null;
    }

    @Override // vl0.h
    public int c(int i16) {
        return 2;
    }

    @Override // vl0.i
    public int d() {
        Integer num;
        CameraCharacteristics cameraCharacteristics = this.f424648x;
        if (cameraCharacteristics == null || (num = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION)) == null) {
            return 0;
        }
        int iIntValue = num.intValue();
        m2.j("MicroMsg.Camera.Camera2Impl", "getCameraOrientation sensorRotation:" + iIntValue + " lensFace:" + ((Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)), null);
        return iIntValue;
    }

    @Override // vl0.i
    public void e(boolean z16) {
    }

    @Override // vl0.h
    public Object f(int i16, Continuation continuation) {
        return Boolean.FALSE;
    }

    @Override // vl0.i
    public boolean g(float f16) {
        return false;
    }

    @Override // vl0.i
    public Float getHorizontalViewAngle() {
        CameraCharacteristics cameraCharacteristics = this.f424648x;
        float[] fArr = cameraCharacteristics != null ? (float[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS) : null;
        CameraCharacteristics cameraCharacteristics2 = this.f424648x;
        SizeF sizeF = cameraCharacteristics2 != null ? (SizeF) cameraCharacteristics2.get(CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE) : null;
        if (fArr != null) {
            if (!(fArr.length == 0) && sizeF != null) {
                return Float.valueOf((float) Math.toDegrees(Math.atan(sizeF.getWidth() / (z.H(fArr) * 2.0d)) * 2.0d));
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b2  */
    @Override // vl0.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(float r13, float r14) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xl0.s.h(float, float):void");
    }

    @Override // vl0.i
    public oh5.l k() {
        return new oh5.l(null, 0);
    }

    @Override // vl0.i
    public int m() {
        return 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0074 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // vl0.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object p(java.lang.Boolean r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r8 = r9 instanceof xl0.q
            if (r8 == 0) goto L13
            r8 = r9
            xl0.q r8 = (xl0.q) r8
            int r0 = r8.f424639g
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r8.f424639g = r0
            goto L18
        L13:
            xl0.q r8 = new xl0.q
            r8.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r8.f424637e
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f424639g
            oh5.f0 r2 = oh5.f0.f319900a
            r3 = 1
            r4 = 0
            r5 = 2
            if (r1 == 0) goto L3d
            if (r1 == r3) goto L35
            if (r1 != r5) goto L2d
            kotlin.ResultKt.throwOnFailure(r9)
            goto L75
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            java.lang.Object r1 = r8.f424636d
            xl0.s r1 = (xl0.s) r1
            kotlin.ResultKt.throwOnFailure(r9)
            goto L66
        L3d:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r1 = "startPreview >> "
            r9.<init>(r1)
            am0.d r1 = r7.f384197n
            boolean r6 = r1.f4303f
            r9.append(r6)
            java.lang.String r9 = r9.toString()
            java.lang.String r6 = "MicroMsg.Camera.Camera2Impl"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r9, r4)
            boolean r9 = r1.f4303f
            if (r9 != 0) goto L75
            r8.f424636d = r7
            r8.f424639g = r3
            r1.f4303f = r3
            if (r2 != r0) goto L65
            return r0
        L65:
            r1 = r7
        L66:
            boolean r9 = r1.w()
            r8.f424636d = r4
            r8.f424639g = r5
            java.lang.Object r8 = r1.L(r9, r8)
            if (r8 != r0) goto L75
            return r0
        L75:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: xl0.s.p(java.lang.Boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00c1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // vl0.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object r(kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xl0.s.r(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // vl0.f, vl0.i
    public Object s(Continuation continuation) {
        m2.j("MicroMsg.Camera.Camera2Impl", "stopPreview", null);
        K();
        super.s(continuation);
        f0 f0Var = f0.f319900a;
        uh5.a aVar = uh5.a.f373049d;
        return f0Var;
    }

    @Override // vl0.i
    public void setLightTorch(boolean z16) {
    }

    @Override // vl0.i
    public void v(int i16) {
    }

    @Override // vl0.i
    public boolean w() {
        return this.f424645u == 1;
    }

    @Override // vl0.i
    public void x(int i16) {
    }
}
