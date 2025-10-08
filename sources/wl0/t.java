package wl0;

import android.graphics.Rect;
import android.hardware.Camera;
import android.util.Range;
import com.tencent.mm.autogen.mmdata.rpt.CameraKitMethodReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.CameraReportStruct;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.f1;
import kotlinx.coroutines.flow.i2;
import oh5.f0;
import ph5.c0;
import ql0.x;
import ql0.y;
import vn.d1;

/* loaded from: classes13.dex */
public final class t extends vl0.f {
    public boolean A;

    /* renamed from: t, reason: collision with root package name */
    public final i2 f393396t;

    /* renamed from: u, reason: collision with root package name */
    public vn.h f393397u;

    /* renamed from: v, reason: collision with root package name */
    public d1 f393398v;

    /* renamed from: w, reason: collision with root package name */
    public final d f393399w;

    /* renamed from: x, reason: collision with root package name */
    public final v f393400x;

    /* renamed from: y, reason: collision with root package name */
    public final b f393401y;

    /* renamed from: z, reason: collision with root package name */
    public IListener f393402z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(i2 stateFlow, int i16) {
        super(i16);
        kotlin.jvm.internal.o.g(stateFlow, "stateFlow");
        this.f393396t = stateFlow;
        this.f393399w = new d();
        this.f393400x = new v();
        this.f393401y = new b();
    }

    public static final Object I(t tVar, Boolean bool, Continuation continuation) {
        tVar.f384197n.f4303f = true;
        return f0.f319900a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [android.hardware.Camera$ShutterCallback, java.lang.Object, java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object J(wl0.t r19, int r20, int r21, int r22, boolean r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 556
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wl0.t.J(wl0.t, int, int, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // vl0.f
    public void F(int i16) {
        this.f384197n.f4302e = i16;
        x xVar = this.f384194h;
        kotlin.jvm.internal.o.d(xVar);
        am0.j jVar = xVar.f337972m.f4314a;
        this.f393399w.a(!w(), i16, B().f4312a, B().f4313b, jVar.f4312a, jVar.f4313b);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K(vn.h r10) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wl0.t.K(vn.h):void");
    }

    public final String L() {
        StringBuilder sb6 = new StringBuilder("CameraKit-");
        d1 d1Var = this.f393398v;
        sb6.append(d1Var != null ? Integer.valueOf(d1Var.hashCode()) : null);
        return sb6.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object M(boolean r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wl0.t.M(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void N(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        if (tl0.a.f365396c) {
            CameraKitMethodReportStruct cameraKitMethodReportStruct = new CameraKitMethodReportStruct();
            cameraKitMethodReportStruct.f52835i = cameraKitMethodReportStruct.b("SessionId", String.valueOf(this.f384190d), true);
            cameraKitMethodReportStruct.f52830d = cameraKitMethodReportStruct.b("MethodName", name, true);
            cameraKitMethodReportStruct.k();
        }
    }

    public final boolean O(Camera.Parameters parameters) {
        int i16 = this.f384190d;
        try {
            Camera.Size previewSize = parameters.getPreviewSize();
            List<Camera.Size> supportedPictureSizes = parameters.getSupportedPictureSizes();
            if (supportedPictureSizes != null) {
                int i17 = 0;
                for (Object obj : supportedPictureSizes) {
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        c0.p();
                        throw null;
                    }
                    Camera.Size size = (Camera.Size) obj;
                    m2.j("MicroMsg.Camera.Camera1Impl", "setPictureSize: index:" + i17 + " resolution:[" + size.width + ' ' + size.height + ']', null);
                    i17 = i18;
                }
            }
            if (supportedPictureSizes.contains(previewSize)) {
                parameters.setPictureSize(previewSize.width, previewSize.height);
                return true;
            }
            m2.e("MicroMsg.Camera.Camera1Impl", "picture size no contain preview size", null);
            dm0.a.f214982a.c(i16, 1);
            return false;
        } catch (Exception unused) {
            m2.j("MicroMsg.Camera.Camera1Impl", "setPictureSize >> is error", null);
            dm0.a.f214982a.c(i16, 2);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object P(am0.j r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 647
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wl0.t.P(am0.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0030  */
    @Override // vl0.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Float a() {
        /*
            r10 = this;
            wl0.v r0 = r10.f393400x
            boolean r1 = r0.f393406c
            java.lang.String r2 = "MicroMsg.Camera.Camera1ZoomHelper"
            r3 = 0
            if (r1 == 0) goto L10
            java.lang.String r0 = "ignore onZoomOut,for"
            com.tencent.mm.sdk.platformtools.m2.s(r2, r0, r3)
            goto L88
        L10:
            r1 = 1
            r0.f393406c = r1
            vn.h r4 = r0.f393405b
            if (r4 == 0) goto L20
            vn.d1 r4 = r4.f384825a
            if (r4 == 0) goto L20
            android.hardware.Camera$Parameters r4 = r4.c()
            goto L21
        L20:
            r4 = r3
        L21:
            r5 = 0
            if (r4 == 0) goto L30
            boolean r6 = r4.isZoomSupported()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            if (r6 != r1) goto L30
            r6 = r1
            goto L31
        L2c:
            r1 = move-exception
            goto L83
        L2e:
            r1 = move-exception
            goto L7b
        L30:
            r6 = r5
        L31:
            if (r6 == 0) goto L86
            int r6 = r4.getZoom()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            java.util.ArrayList r7 = r0.f393404a
            java.lang.Integer r8 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            int r8 = r7.indexOf(r8)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            int r9 = r4.getMaxZoom()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            if (r6 < r9) goto L48
            goto L86
        L48:
            int r8 = r8 + r1
            int r6 = r7.size()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            int r6 = r6 - r1
            int r1 = java.lang.Math.min(r8, r6)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            java.lang.Object r1 = r7.get(r1)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            java.lang.String r6 = "get(...)"
            kotlin.jvm.internal.o.f(r1, r6)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            int r1 = r1.intValue()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            r4.isSmoothZoomSupported()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            r4.setZoom(r1)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            vn.h r6 = r0.f393405b     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            if (r6 == 0) goto L6e
            vn.d1 r6 = r6.f384825a     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            goto L6f
        L6e:
            r6 = r3
        L6f:
            if (r6 != 0) goto L72
            goto L75
        L72:
            r6.f(r4)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
        L75:
            float r1 = (float) r1     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            java.lang.Float r3 = java.lang.Float.valueOf(r1)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            goto L86
        L7b:
            java.lang.String r4 = "onZoomOut error:"
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L2c
            com.tencent.mm.sdk.platformtools.m2.n(r2, r1, r4, r6)     // Catch: java.lang.Throwable -> L2c
            goto L86
        L83:
            r0.f393406c = r5
            throw r1
        L86:
            r0.f393406c = r5
        L88:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: wl0.t.a():java.lang.Float");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0030  */
    @Override // vl0.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Float b() {
        /*
            r9 = this;
            wl0.v r0 = r9.f393400x
            boolean r1 = r0.f393406c
            java.lang.String r2 = "MicroMsg.Camera.Camera1ZoomHelper"
            r3 = 0
            if (r1 == 0) goto L10
            java.lang.String r0 = "ignore onZoomOut,for"
            com.tencent.mm.sdk.platformtools.m2.s(r2, r0, r3)
            goto L7c
        L10:
            r1 = 1
            r0.f393406c = r1
            vn.h r4 = r0.f393405b
            if (r4 == 0) goto L20
            vn.d1 r4 = r4.f384825a
            if (r4 == 0) goto L20
            android.hardware.Camera$Parameters r4 = r4.c()
            goto L21
        L20:
            r4 = r3
        L21:
            r5 = 0
            if (r4 == 0) goto L30
            boolean r6 = r4.isZoomSupported()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            if (r6 != r1) goto L30
            r6 = r1
            goto L31
        L2c:
            r1 = move-exception
            goto L77
        L2e:
            r1 = move-exception
            goto L6f
        L30:
            r6 = r5
        L31:
            if (r6 == 0) goto L7a
            int r6 = r4.getZoom()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            java.util.ArrayList r7 = r0.f393404a
            java.lang.Integer r8 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            int r8 = r7.indexOf(r8)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            if (r6 != 0) goto L44
            goto L7a
        L44:
            int r8 = r8 - r1
            int r1 = java.lang.Math.max(r5, r8)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            java.lang.Object r1 = r7.get(r1)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            java.lang.String r6 = "get(...)"
            kotlin.jvm.internal.o.f(r1, r6)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            int r1 = r1.intValue()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            r4.setZoom(r1)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            vn.h r6 = r0.f393405b     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            if (r6 == 0) goto L62
            vn.d1 r6 = r6.f384825a     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            goto L63
        L62:
            r6 = r3
        L63:
            if (r6 != 0) goto L66
            goto L69
        L66:
            r6.f(r4)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
        L69:
            float r1 = (float) r1     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            java.lang.Float r3 = java.lang.Float.valueOf(r1)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            goto L7a
        L6f:
            java.lang.String r4 = "onZoomIn error:"
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L2c
            com.tencent.mm.sdk.platformtools.m2.n(r2, r1, r4, r6)     // Catch: java.lang.Throwable -> L2c
            goto L7a
        L77:
            r0.f393406c = r5
            throw r1
        L7a:
            r0.f393406c = r5
        L7c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: wl0.t.b():java.lang.Float");
    }

    @Override // vl0.h
    public int c(int i16) {
        return 2;
    }

    @Override // vl0.i
    public int d() {
        vn.h hVar = this.f393397u;
        if (hVar != null) {
            return hVar.f384826b;
        }
        return 0;
    }

    @Override // vl0.i
    public void e(boolean z16) {
        d1 d1Var;
        int i16 = this.f384190d;
        am0.b bVar = this.f384196m;
        boolean z17 = bVar != null && bVar.f4290b;
        m2.j("MicroMsg.Camera.Camera1Impl", "switchFlash >> " + z16 + ", " + this.f384200q + ", " + w() + ", " + z17, null);
        if (z17) {
            this.f384200q = z16;
            if (w()) {
                try {
                    vn.h hVar = this.f393397u;
                    Camera.Parameters parametersC = (hVar == null || (d1Var = hVar.f384825a) == null) ? null : d1Var.c();
                    if (parametersC != null) {
                        parametersC.setFlashMode(z16 ? "on" : "off");
                    }
                    vn.h hVar2 = this.f393397u;
                    d1 d1Var2 = hVar2 != null ? hVar2.f384825a : null;
                    if (d1Var2 != null) {
                        d1Var2.f(parametersC);
                    }
                    CameraReportStruct cameraReportStructA = dm0.a.f214982a.a(i16);
                    if (cameraReportStructA != null) {
                        cameraReportStructA.Y = 1;
                    }
                } catch (Exception e16) {
                    m2.e("MicroMsg.Camera.Camera1Impl", "switch flash error " + e16.getMessage(), null);
                    CameraReportStruct cameraReportStructA2 = dm0.a.f214982a.a(i16);
                    if (cameraReportStructA2 != null) {
                        cameraReportStructA2.Y = 2;
                    }
                }
            }
        }
    }

    @Override // vl0.h
    public Object f(int i16, Continuation continuation) {
        return Boolean.FALSE;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    @Override // vl0.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean g(float r8) {
        /*
            r7 = this;
            wl0.v r0 = r7.f393400x
            r0.getClass()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "setZoomValue: >> "
            r1.<init>(r2)
            r1.append(r8)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "MicroMsg.Camera.Camera1ZoomHelper"
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r3)
            boolean r1 = r0.f393406c
            r4 = 0
            if (r1 == 0) goto L25
            java.lang.String r8 = "ignore onZoomOut,for"
            com.tencent.mm.sdk.platformtools.m2.s(r2, r8, r3)
            goto L68
        L25:
            r1 = 1
            r0.f393406c = r1
            vn.h r5 = r0.f393405b
            if (r5 == 0) goto L35
            vn.d1 r5 = r5.f384825a
            if (r5 == 0) goto L35
            android.hardware.Camera$Parameters r5 = r5.c()
            goto L36
        L35:
            r5 = r3
        L36:
            if (r5 == 0) goto L44
            boolean r6 = r5.isZoomSupported()     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
            if (r6 != r1) goto L44
            r6 = r1
            goto L45
        L40:
            r8 = move-exception
            goto L63
        L42:
            r8 = move-exception
            goto L5b
        L44:
            r6 = r4
        L45:
            if (r6 == 0) goto L66
            int r8 = (int) r8     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
            r5.setZoom(r8)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
            vn.h r8 = r0.f393405b     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
            if (r8 == 0) goto L51
            vn.d1 r3 = r8.f384825a     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
        L51:
            if (r3 != 0) goto L54
            goto L57
        L54:
            r3.f(r5)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
        L57:
            r0.f393406c = r4
            r4 = r1
            goto L68
        L5b:
            java.lang.String r1 = "onZoomIn error:"
            java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L40
            com.tencent.mm.sdk.platformtools.m2.n(r2, r8, r1, r3)     // Catch: java.lang.Throwable -> L40
            goto L66
        L63:
            r0.f393406c = r4
            throw r8
        L66:
            r0.f393406c = r4
        L68:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: wl0.t.g(float):boolean");
    }

    @Override // vl0.i
    public Float getHorizontalViewAngle() {
        d1 d1Var;
        Camera.Parameters parametersC;
        vn.h hVar = this.f393397u;
        Float fValueOf = (hVar == null || (d1Var = hVar.f384825a) == null || (parametersC = d1Var.c()) == null) ? null : Float.valueOf(parametersC.getHorizontalViewAngle());
        if (kotlin.jvm.internal.o.a(fValueOf, -1.0f)) {
            return null;
        }
        return fValueOf;
    }

    @Override // vl0.i
    public void h(float f16, float f17) {
        int i16;
        d1 d1Var;
        d1 d1Var2;
        d1 d1Var3;
        Camera.Parameters parametersC;
        d dVar = this.f393399w;
        int i17 = dVar.f384204b;
        if (i17 <= 0 || (i16 = dVar.f384203a) <= 0) {
            m2.j("MicroMsg.Camera.Camera1FocusHelper", "ignore focus,for width:" + dVar.f384203a + " height:" + dVar.f384204b, null);
        } else {
            Rect rectB = dVar.b(f16, f17, 1.25f, i16, i17);
            Rect rectB2 = dVar.b(f16, f17, 1.0f, dVar.f384203a, dVar.f384204b);
            try {
                vn.h hVar = dVar.f393327e;
                dVar.f393328f = (hVar == null || (d1Var3 = hVar.f384825a) == null || (parametersC = d1Var3.c()) == null) ? null : parametersC.getFocusMode();
                m2.j("MicroMsg.Camera.Camera1FocusHelper", "focus on point:[" + f16 + ' ' + f17 + "] focusRect:" + rectB + " meteringRect:" + rectB2, null);
                vn.h hVar2 = dVar.f393327e;
                Camera.Parameters parametersC2 = (hVar2 == null || (d1Var2 = hVar2.f384825a) == null) ? null : d1Var2.c();
                List<String> supportedFocusModes = parametersC2 != null ? parametersC2.getSupportedFocusModes() : null;
                if (supportedFocusModes != null && supportedFocusModes.contains("auto")) {
                    parametersC2.setFocusMode("auto");
                }
                boolean z16 = false;
                if ((parametersC2 != null ? parametersC2.getMaxNumFocusAreas() : 0) > 0) {
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(new Camera.Area(rectB, 1000));
                    if (parametersC2 != null) {
                        parametersC2.setFocusAreas(arrayList);
                    }
                }
                if ((parametersC2 != null ? parametersC2.getMaxNumMeteringAreas() : 0) > 0) {
                    ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(new Camera.Area(rectB2, 1000));
                    if (parametersC2 != null) {
                        parametersC2.setMeteringAreas(arrayList2);
                    }
                }
                am0.b bVar = dVar.f393330h;
                if (bVar != null && bVar.f4290b) {
                    z16 = true;
                }
                if (z16) {
                    if (kotlin.jvm.internal.o.b(parametersC2 != null ? parametersC2.getFlashMode() : null, "on")) {
                        parametersC2.setFlashMode("off");
                    }
                }
                vn.h hVar3 = dVar.f393327e;
                d1 d1Var4 = hVar3 != null ? hVar3.f384825a : null;
                if (d1Var4 != null) {
                    d1Var4.f(parametersC2);
                }
                vn.h hVar4 = dVar.f393327e;
                if (hVar4 != null && (d1Var = hVar4.f384825a) != null) {
                    d1Var.b(dVar.f393331i);
                }
            } catch (Exception e16) {
                m2.s("MicroMsg.Camera.Camera1FocusHelper", "autofocus with area fail, exception %s", e16.getMessage());
            }
        }
        StringBuilder sb6 = new StringBuilder("resetExpo >> origin: ");
        b bVar2 = this.f393401y;
        sb6.append(bVar2.f393323f);
        sb6.append(", cur: ");
        sb6.append(bVar2.f393322e);
        m2.j("MicroMsg.Camera1ExpoHelper", sb6.toString(), null);
        int i18 = bVar2.f393323f;
        if (i18 != bVar2.f393322e) {
            bVar2.f393322e = i18;
            bVar2.a(i18);
        }
    }

    @Override // vl0.f, vl0.j
    public Object i(Continuation continuation) {
        IListener iListener = this.f393402z;
        if (iListener != null) {
            iListener.dead();
        }
        Object objI = super.i(continuation);
        return objI == uh5.a.f373049d ? objI : f0.f319900a;
    }

    @Override // vl0.f, vl0.i
    public Object j(int i16, int i17, Continuation continuation) {
        super.j(i16, i17, continuation);
        f0 f0Var = f0.f319900a;
        uh5.a aVar = uh5.a.f373049d;
        return f0Var;
    }

    @Override // vl0.i
    public oh5.l k() {
        b bVar = this.f393401y;
        Range range = bVar.f393324g;
        int i16 = bVar.f393323f;
        m2.j("MicroMsg.Camera.Camera1Impl", "getExpoData >> " + range + ", " + i16, null);
        return new oh5.l(range, Integer.valueOf(i16));
    }

    @Override // vl0.f, vl0.i
    public Object l(int i16, int i17, int i18, boolean z16, Continuation continuation) {
        e1 e1VarB;
        if (!C()) {
            return vl0.f.E(this, i16, i17, i18, z16, continuation);
        }
        if (!this.f384197n.f4303f) {
            m2.e("MicroMsg.Camera.Camera1Impl", "takePictureAsync >> but is no previewing", null);
            return null;
        }
        y yVar = this.f384193g;
        if (yVar == null) {
            m2.e("MicroMsg.Camera.Camera1Impl", "takePictureAsync >> but coroutines is null", null);
            return null;
        }
        if (yVar != null) {
            r rVar = new r(this, i16, i17, i18, z16, null);
            sl0.m mVar = (sl0.m) yVar;
            m2.j("MicroMsg.Camera.Coroutines", "cameraAsyncWithSync Start[takePictureAsync]", null);
            e1VarB = kotlinx.coroutines.l.b(mVar.f357161n, null, null, new sl0.i(mVar, "takePictureAsync", System.currentTimeMillis(), rVar, null), 3, null);
        } else {
            e1VarB = null;
        }
        if (e1VarB != null) {
            return ((f1) e1VarB).f(continuation);
        }
        return null;
    }

    @Override // vl0.i
    public int m() {
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // vl0.f, vl0.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object n(android.content.Context r17, androidx.lifecycle.y r18, ql0.x r19, ql0.y r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wl0.t.n(android.content.Context, androidx.lifecycle.y, ql0.x, ql0.y, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // vl0.f, vl0.i
    public boolean needMirror() {
        return w();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Boolean, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v1, types: [vl0.f] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v6 */
    @Override // vl0.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object p(java.lang.Boolean r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof wl0.k
            if (r0 == 0) goto L13
            r0 = r12
            wl0.k r0 = (wl0.k) r0
            int r1 = r0.f393357h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f393357h = r1
            goto L18
        L13:
            wl0.k r0 = new wl0.k
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.f393355f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f393357h
            java.lang.String r3 = "MicroMsg.Camera.Camera1Impl"
            r4 = 2
            r5 = 1
            r6 = 0
            r7 = 0
            if (r2 == 0) goto L51
            if (r2 == r5) goto L3e
            if (r2 != r4) goto L36
            java.lang.Object r11 = r0.f393353d
            wl0.t r11 = (wl0.t) r11
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L33
            goto Lbd
        L33:
            r12 = move-exception
            goto La0
        L36:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3e:
            java.lang.Object r11 = r0.f393354e
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            java.lang.Object r2 = r0.f393353d
            wl0.t r2 = (wl0.t) r2
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L4e
            r9 = r12
            r12 = r11
            r11 = r2
            r2 = r9
            goto L82
        L4e:
            r12 = move-exception
            r11 = r2
            goto La0
        L51:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r2 = "startPreview isPreviewing:"
            r12.<init>(r2)
            am0.d r2 = r10.f384197n
            boolean r8 = r2.f4303f
            r12.append(r8)
            java.lang.String r12 = r12.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r12, r7)
            boolean r12 = r2.f4303f
            if (r12 != 0) goto Lbd
            ql0.x r12 = r10.f384194h     // Catch: java.lang.Exception -> L85
            if (r12 == 0) goto L87
            r0.f393353d = r10     // Catch: java.lang.Exception -> L85
            r0.f393354e = r11     // Catch: java.lang.Exception -> L85
            r0.f393357h = r5     // Catch: java.lang.Exception -> L85
            java.lang.Object r12 = r12.o(r0)     // Catch: java.lang.Exception -> L85
            if (r12 != r1) goto L7f
            return r1
        L7f:
            r2 = r12
            r12 = r11
            r11 = r10
        L82:
            oh5.f0 r2 = (oh5.f0) r2     // Catch: java.lang.Exception -> L33
            goto L89
        L85:
            r12 = move-exception
            goto L9f
        L87:
            r12 = r11
            r11 = r10
        L89:
            r11.A = r6     // Catch: java.lang.Exception -> L33
            rl0.c r2 = rl0.c.f346827a     // Catch: java.lang.Exception -> L33
            wl0.l r5 = new wl0.l     // Catch: java.lang.Exception -> L33
            r5.<init>(r11, r12, r7)     // Catch: java.lang.Exception -> L33
            r0.f393353d = r11     // Catch: java.lang.Exception -> L33
            r0.f393354e = r7     // Catch: java.lang.Exception -> L33
            r0.f393357h = r4     // Catch: java.lang.Exception -> L33
            java.lang.Object r11 = r2.a(r5, r0)     // Catch: java.lang.Exception -> L33
            if (r11 != r1) goto Lbd
            return r1
        L9f:
            r11 = r10
        La0:
            dm0.a r0 = dm0.a.f214982a
            int r1 = r11.f384190d
            r0.b(r1, r6)
            am0.d r11 = r11.f384197n
            r11.f4303f = r6
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r0 = "startPreview error:"
            r11.<init>(r0)
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r3, r11, r7)
        Lbd:
            oh5.f0 r11 = oh5.f0.f319900a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: wl0.t.p(java.lang.Boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0086 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // vl0.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object r(kotlin.coroutines.Continuation r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof wl0.n
            if (r0 == 0) goto L13
            r0 = r10
            wl0.n r0 = (wl0.n) r0
            int r1 = r0.f393369g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f393369g = r1
            goto L18
        L13:
            wl0.n r0 = new wl0.n
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.f393367e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f393369g
            r3 = 0
            r4 = 5
            r5 = 4
            r6 = 3
            r7 = 2
            r8 = 1
            if (r2 == 0) goto L5d
            if (r2 == r8) goto L55
            if (r2 == r7) goto L4d
            if (r2 == r6) goto L45
            if (r2 == r5) goto L3d
            if (r2 != r4) goto L35
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lb9
        L35:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L3d:
            java.lang.Object r2 = r0.f393366d
            wl0.t r2 = (wl0.t) r2
            kotlin.ResultKt.throwOnFailure(r10)
            goto Laa
        L45:
            java.lang.Object r2 = r0.f393366d
            wl0.t r2 = (wl0.t) r2
            kotlin.ResultKt.throwOnFailure(r10)
            goto L9b
        L4d:
            java.lang.Object r2 = r0.f393366d
            wl0.t r2 = (wl0.t) r2
            kotlin.ResultKt.throwOnFailure(r10)
            goto L87
        L55:
            java.lang.Object r2 = r0.f393366d
            wl0.t r2 = (wl0.t) r2
            kotlin.ResultKt.throwOnFailure(r10)
            goto L78
        L5d:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.String r10 = "MicroMsg.Camera.Camera1Impl"
            java.lang.String r2 = "switchCamera"
            com.tencent.mm.sdk.platformtools.m2.j(r10, r2, r3)
            ql0.x r10 = r9.f384194h
            if (r10 == 0) goto L7b
            r0.f393366d = r9
            r0.f393369g = r8
            java.lang.Object r10 = r10.k(r0)
            if (r10 != r1) goto L77
            return r1
        L77:
            r2 = r9
        L78:
            oh5.f0 r10 = (oh5.f0) r10
            goto L7c
        L7b:
            r2 = r9
        L7c:
            r0.f393366d = r2
            r0.f393369g = r7
            java.lang.Object r10 = r2.s(r0)
            if (r10 != r1) goto L87
            return r1
        L87:
            am0.d r10 = r2.f384197n
            boolean r10 = r10.f4300c
            r10 = r10 ^ r8
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            r0.f393366d = r2
            r0.f393369g = r6
            java.lang.Object r10 = r2.p(r10, r0)
            if (r10 != r1) goto L9b
            return r1
        L9b:
            ql0.x r10 = r2.f384194h
            if (r10 == 0) goto Laa
            r0.f393366d = r2
            r0.f393369g = r5
            java.lang.Object r10 = r10.i(r0)
            if (r10 != r1) goto Laa
            return r1
        Laa:
            ql0.x r10 = r2.f384194h
            if (r10 == 0) goto Lbb
            r0.f393366d = r3
            r0.f393369g = r4
            java.lang.Object r10 = r10.o(r0)
            if (r10 != r1) goto Lb9
            return r1
        Lb9:
            oh5.f0 r10 = (oh5.f0) r10
        Lbb:
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: wl0.t.r(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // vl0.f, vl0.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object s(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof wl0.m
            if (r0 == 0) goto L13
            r0 = r7
            wl0.m r0 = (wl0.m) r0
            int r1 = r0.f393365g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f393365g = r1
            goto L18
        L13:
            wl0.m r0 = new wl0.m
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f393363e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f393365g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            java.lang.Object r0 = r0.f393362d
            wl0.t r0 = (wl0.t) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4c
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L36:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.String r7 = "MicroMsg.Camera.Camera1Impl"
            java.lang.String r2 = "stopPreview"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r2, r5)
            r0.f393362d = r6
            r0.f393365g = r4
            super.s(r0)
            if (r3 != r1) goto L4b
            return r1
        L4b:
            r0 = r6
        L4c:
            r0.K(r5)
            vn.d1 r7 = r0.f393398v
            if (r7 == 0) goto L56
            r7.l()
        L56:
            vn.d1 r7 = r0.f393398v
            if (r7 == 0) goto L5d
            r7.d()
        L5d:
            r0.f393398v = r5
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: wl0.t.s(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // vl0.i
    public void setLightTorch(boolean z16) {
        int i16 = this.f384190d;
        am0.b bVar = this.f384196m;
        boolean z17 = bVar != null && bVar.f4290b;
        m2.j("MicroMsg.Camera.Camera1Impl", "setRecordStatus >> " + this.f384200q + ", " + z17 + ", " + w(), null);
        if (z17 && w()) {
            String str = z16 ? "torch" : "on";
            try {
                d1 d1Var = this.f393398v;
                Camera.Parameters parametersC = d1Var != null ? d1Var.c() : null;
                if (parametersC != null) {
                    parametersC.setFlashMode(str);
                    d1 d1Var2 = this.f393398v;
                    if (d1Var2 != null) {
                        d1Var2.f(parametersC);
                    }
                    CameraReportStruct cameraReportStructA = dm0.a.f214982a.a(i16);
                    if (cameraReportStructA != null) {
                        cameraReportStructA.f52837a0 = 1;
                    }
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.Camera.Camera1Impl", "set torch is error " + e16.getMessage() + ", " + z16, null);
                CameraReportStruct cameraReportStructA2 = dm0.a.f214982a.a(i16);
                if (cameraReportStructA2 != null) {
                    cameraReportStructA2.f52837a0 = 2;
                }
            }
        }
    }

    @Override // vl0.f, vl0.j
    public Object t(Continuation continuation) {
        IListener iListener = this.f393402z;
        if (iListener != null) {
            iListener.alive();
        }
        Object objD = vl0.f.D(this, continuation);
        return objD == uh5.a.f373049d ? objD : f0.f319900a;
    }

    @Override // vl0.i
    public void v(int i16) {
        m2.j("MicroMsg.Camera.Camera1Impl", "onLargeExpo >> " + i16, null);
        StringBuilder sb6 = new StringBuilder("enLargeExpo >> cur: ");
        b bVar = this.f393401y;
        sb6.append(bVar.f393322e);
        sb6.append(", ");
        sb6.append(i16);
        sb6.append(", ");
        sb6.append(bVar.f393321d);
        m2.j("MicroMsg.Camera1ExpoHelper", sb6.toString(), null);
        int i17 = bVar.f393322e;
        int i18 = i16 + i17;
        int i19 = bVar.f393321d;
        if (i18 >= i19) {
            i18 = i19;
        }
        if (i17 != i18) {
            bVar.f393322e = i18;
            bVar.a(i18);
        }
    }

    @Override // vl0.i
    public void x(int i16) {
        m2.j("MicroMsg.Camera.Camera1Impl", "onReduceExpo >> " + i16, null);
        StringBuilder sb6 = new StringBuilder("reduceExpo >> cur: ");
        b bVar = this.f393401y;
        sb6.append(bVar.f393322e);
        sb6.append(", ");
        sb6.append(i16);
        sb6.append(", ");
        sb6.append(bVar.f393321d);
        m2.j("MicroMsg.Camera1ExpoHelper", sb6.toString(), null);
        int i17 = bVar.f393322e;
        int i18 = i17 - i16;
        int i19 = bVar.f393320c;
        if (i18 <= i19) {
            i18 = i19;
        }
        if (i17 != i18) {
            bVar.f393322e = i18;
            bVar.a(i18);
        }
    }
}
