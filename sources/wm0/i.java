package wm0;

import android.content.Context;
import android.graphics.ImageFormat;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Size;
import android.view.SurfaceHolder;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import ph5.c0;
import ph5.n0;
import vn.d1;
import vn.v1;
import w63.x;
import w63.y;

/* loaded from: classes13.dex */
public class i extends b {
    public vn.h A;
    public final Camera.AutoFocusCallback B;
    public final v63.c C;
    public final v63.c D;
    public final v63.c E;
    public final v63.c F;
    public final v63.c G;
    public me5.b H;
    public final ArrayList I;

    /* renamed from: J */
    public final Object f393535J;
    public boolean K;
    public int L;

    /* renamed from: w */
    public final String f393536w;

    /* renamed from: x */
    public final float f393537x;

    /* renamed from: y */
    public final List f393538y;

    /* renamed from: z */
    public d1 f393539z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f393536w = "MicroMsg.CommonCamera1";
        this.f393537x = 10.0f;
        this.f393538y = new ArrayList();
        this.B = new e(this);
        this.C = new v63.c("prevcameraCallback");
        this.D = new v63.c("cameraCallback");
        this.E = new v63.c("cameraPreviewCallback");
        this.F = new v63.c("cameraCropCallback");
        this.G = new v63.c("finishCallbackTimeCallback");
        this.I = new ArrayList();
        this.f393535J = new Object();
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00a4  */
    @Override // wm0.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public float[] A() {
        /*
            r10 = this;
            me5.b r0 = r10.H
            r1 = 10
            if (r0 != 0) goto Lab
            vn.d1 r0 = r10.f393539z
            if (r0 == 0) goto L2d
            android.hardware.Camera$Parameters r0 = r0.c()     // Catch: java.lang.Exception -> L1d
            kotlin.jvm.internal.o.d(r0)     // Catch: java.lang.Exception -> L1d
            boolean r2 = r0.isZoomSupported()     // Catch: java.lang.Exception -> L1d
            if (r2 != 0) goto L18
            goto L2d
        L18:
            java.util.List r0 = r0.getZoomRatios()     // Catch: java.lang.Exception -> L1d
            goto L2e
        L1d:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r2 = r10.f393536w
            java.lang.String r3 = "getZoom error: %s"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r3, r0)
        L2d:
            r0 = 0
        L2e:
            if (r0 == 0) goto La4
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L38
            goto La4
        L38:
            int r2 = r0.size()
            r3 = 1
            int r2 = r2 - r3
            java.lang.Object r2 = r0.get(r2)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            int r4 = r2 / 10
            r5 = 4
            int r2 = r2 + r5
            int r2 = r2 / r1
            if (r2 <= r4) goto L51
            int r4 = r4 + 1
        L51:
            me5.b r2 = new me5.b
            r2.<init>(r4)
            r10.H = r2
            if (r1 > r4) goto Lab
            r2 = r1
        L5b:
            int r6 = r2 * 10
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            int r7 = r0.indexOf(r7)
            if (r7 >= 0) goto L97
            r7 = r3
        L68:
            if (r7 > r5) goto L9f
            int r8 = r6 - r7
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
            int r9 = r0.indexOf(r9)
            if (r9 <= 0) goto L7f
            me5.b r6 = r10.H
            kotlin.jvm.internal.o.d(r6)
            r6.a(r2, r8)
            goto L9f
        L7f:
            int r8 = r6 + r7
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
            int r9 = r0.indexOf(r9)
            if (r9 <= 0) goto L94
            me5.b r6 = r10.H
            kotlin.jvm.internal.o.d(r6)
            r6.a(r2, r8)
            goto L9f
        L94:
            int r7 = r7 + 1
            goto L68
        L97:
            me5.b r7 = r10.H
            kotlin.jvm.internal.o.d(r7)
            r7.a(r2, r6)
        L9f:
            if (r2 == r4) goto Lab
            int r2 = r2 + 1
            goto L5b
        La4:
            me5.b r0 = new me5.b
            r0.<init>()
            r10.H = r0
        Lab:
            me5.b r0 = r10.H
            kotlin.jvm.internal.o.d(r0)
            int r0 = r0.f304619f
            float[] r0 = new float[r0]
            me5.b r2 = r10.H
            kotlin.jvm.internal.o.d(r2)
            int r2 = r2.f304619f
            r3 = 0
        Lbc:
            if (r3 >= r2) goto Ld2
            me5.b r4 = r10.H
            kotlin.jvm.internal.o.d(r4)
            int[] r4 = r4.f304617d
            r4 = r4[r3]
            float r4 = (float) r4
            r5 = 1065353216(0x3f800000, float:1.0)
            float r4 = r4 * r5
            float r5 = (float) r1
            float r4 = r4 / r5
            r0[r3] = r4
            int r3 = r3 + 1
            goto Lbc
        Ld2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: wm0.i.A():float[]");
    }

    @Override // wm0.o
    public void B(int i16) {
        jn0.c cVar;
        HashMap map;
        jn0.b bVar;
        Boolean bool;
        HashMap map2;
        SightParams sightParams = y.f389387b.f389388a;
        boolean zBooleanValue = false;
        int i17 = sightParams != null ? sightParams.f140027t : 0;
        vn.e eVar = v1.f384934b;
        if ((eVar.f384790w != 1 || (i17 != 0 && i17 != 1)) && eVar.f384789v == 1 && (i17 == 0 || i17 == 5)) {
            zBooleanValue = true;
        }
        jn0.c cVar2 = this.f393511m;
        if (cVar2 != null) {
            if ((cVar2 != null ? cVar2.f281386a : null) != null) {
                if (((cVar2 == null || (map2 = cVar2.f281386a) == null) ? null : (jn0.b) map2.get(Integer.valueOf(!this.f393505g ? 1 : 0))) != null && (cVar = this.f393511m) != null && (map = cVar.f281386a) != null && (bVar = (jn0.b) map.get(Integer.valueOf(!this.f393505g ? 1 : 0))) != null && (bool = bVar.f281385d) != null) {
                    zBooleanValue = bool.booleanValue();
                }
            }
        }
        d1 d1Var = this.f393539z;
        Camera.Parameters parametersC = d1Var != null ? d1Var.c() : null;
        if (parametersC != null) {
            if (zBooleanValue) {
                Z(parametersC, i16);
            } else {
                Y(parametersC, i16);
            }
            m2.j(this.f393501c, "use fix mode %B, supported preview frame rates %s", Boolean.valueOf(zBooleanValue), parametersC.getSupportedPreviewFrameRates());
            d1 d1Var2 = this.f393539z;
            if (d1Var2 != null) {
                d1Var2.f(parametersC);
            }
            d1 d1Var3 = this.f393539z;
            if (d1Var3 != null) {
                d1Var3.k();
            }
        }
    }

    @Override // wm0.b
    public boolean D() {
        vn.h hVar = this.A;
        if (hVar == null) {
            return false;
        }
        int i16 = hVar.f384826b;
        return i16 == 90 || i16 == 270;
    }

    @Override // wm0.b
    public Size[] F() {
        Camera.Parameters parametersC;
        List<Camera.Size> supportedPreviewSizes;
        d1 d1Var = this.f393539z;
        if (d1Var == null || (parametersC = d1Var.c()) == null || (supportedPreviewSizes = parametersC.getSupportedPreviewSizes()) == null) {
            return null;
        }
        int size = supportedPreviewSizes.size();
        Size[] sizeArr = new Size[size];
        for (int i16 = 0; i16 < size; i16++) {
            Camera.Size size2 = supportedPreviewSizes.get(i16);
            sizeArr[i16] = new Size(size2.width, size2.height);
        }
        return sizeArr;
    }

    @Override // wm0.b
    public boolean J(int i16, int i17) {
        try {
            d1 d1Var = this.f393539z;
            Camera.Parameters parametersC = d1Var != null ? d1Var.c() : null;
            if (parametersC != null) {
                parametersC.setPreviewSize(i16, i17);
            }
            d1 d1Var2 = this.f393539z;
            if (d1Var2 == null) {
                return true;
            }
            d1Var2.f(parametersC);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // wm0.b
    public void L(SurfaceHolder surfaceHolder, boolean z16, int i16) {
        this.f393513o = surfaceHolder;
        this.f393507i = z16;
        this.f393514p = i16;
        if (z16) {
            W(null, surfaceHolder, i16);
        } else {
            X(null, surfaceHolder, i16);
        }
    }

    public final boolean N(byte[] frame) {
        kotlin.jvm.internal.o.g(frame, "frame");
        boolean z16 = x8.f182599a;
        SystemClock.elapsedRealtime();
        synchronized (this.f393535J) {
            List list = this.f393538y;
            boolean zA = false;
            if (list != null && ((ArrayList) list).size() != 0) {
                Iterator it = ((ArrayList) this.f393538y).iterator();
                while (it.hasNext()) {
                    zA |= ((v63.o) it.next()).a(frame);
                }
                return zA;
            }
            return false;
        }
    }

    public boolean O(SurfaceTexture surfaceTexture, SurfaceHolder surfaceHolder) throws IOException {
        d1 d1Var = this.f393539z;
        if (d1Var == null) {
            return false;
        }
        String str = this.f393536w;
        if (surfaceTexture == null && surfaceHolder == null) {
            m2.j(str, "doStartPreview error, surfaceTexture and surface is null", null);
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markCameraOpenFailed", null);
            g0.INSTANCE.B(985L, 5L, 1L);
            return false;
        }
        if (surfaceTexture != null) {
            d1Var.i(surfaceTexture);
        } else {
            Camera camera = d1Var.f384764a;
            if (camera != null) {
                camera.setPreviewDisplay(surfaceHolder);
            }
        }
        d1Var.k();
        m2.j(str, "doStartPreview finish", null);
        m2.j("MicroMsg.MediaEditorIDKeyStat", "markCameraOpenSuccess", null);
        g0.INSTANCE.B(985L, 4L, 1L);
        return true;
    }

    public final void P(Camera.Parameters parameters) {
        List<Integer> zoomRatios;
        List<Integer> zoomRatios2;
        Integer num = (parameters == null || (zoomRatios2 = parameters.getZoomRatios()) == null) ? null : (Integer) n0.V(zoomRatios2);
        int i16 = 0;
        int iIntValue = num == null ? 0 : num.intValue();
        ArrayList arrayList = this.I;
        arrayList.clear();
        arrayList.add(0);
        float f16 = this.f393537x;
        float f17 = iIntValue + f16;
        if (parameters == null || (zoomRatios = parameters.getZoomRatios()) == null) {
            return;
        }
        for (Object obj : zoomRatios) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            if ((((Integer) obj) != null ? Float.valueOf(r5.intValue()) : null).floatValue() > f17) {
                f17 += f16;
                arrayList.add(Integer.valueOf(i16));
            }
            i16 = i17;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x002e A[Catch: Exception -> 0x00ee, TryCatch #0 {Exception -> 0x00ee, blocks: (B:72:0x002a, B:74:0x002e, B:76:0x004c, B:78:0x0051, B:82:0x005a, B:84:0x0064, B:85:0x0084, B:87:0x0088, B:88:0x00a1, B:90:0x00a5, B:92:0x00b3, B:94:0x00c3, B:95:0x00c5, B:98:0x00ea, B:75:0x0035), top: B:103:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0035 A[Catch: Exception -> 0x00ee, TryCatch #0 {Exception -> 0x00ee, blocks: (B:72:0x002a, B:74:0x002e, B:76:0x004c, B:78:0x0051, B:82:0x005a, B:84:0x0064, B:85:0x0084, B:87:0x0088, B:88:0x00a1, B:90:0x00a5, B:92:0x00b3, B:94:0x00c3, B:95:0x00c5, B:98:0x00ea, B:75:0x0035), top: B:103:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0051 A[Catch: Exception -> 0x00ee, TryCatch #0 {Exception -> 0x00ee, blocks: (B:72:0x002a, B:74:0x002e, B:76:0x004c, B:78:0x0051, B:82:0x005a, B:84:0x0064, B:85:0x0084, B:87:0x0088, B:88:0x00a1, B:90:0x00a5, B:92:0x00b3, B:94:0x00c3, B:95:0x00c5, B:98:0x00ea, B:75:0x0035), top: B:103:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0059 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x005a A[Catch: Exception -> 0x00ee, TryCatch #0 {Exception -> 0x00ee, blocks: (B:72:0x002a, B:74:0x002e, B:76:0x004c, B:78:0x0051, B:82:0x005a, B:84:0x0064, B:85:0x0084, B:87:0x0088, B:88:0x00a1, B:90:0x00a5, B:92:0x00b3, B:94:0x00c3, B:95:0x00c5, B:98:0x00ea, B:75:0x0035), top: B:103:0x002a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean Q(int r19) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wm0.i.Q(int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00b6 A[Catch: Exception -> 0x010c, TryCatch #0 {Exception -> 0x010c, blocks: (B:51:0x000d, B:53:0x0018, B:55:0x0036, B:59:0x0079, B:61:0x00a2, B:66:0x00af, B:68:0x00b6, B:71:0x00bc, B:73:0x00ca, B:78:0x00d7, B:80:0x00dd, B:83:0x00e3, B:58:0x0073, B:54:0x001f), top: B:88:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bc A[Catch: Exception -> 0x010c, TryCatch #0 {Exception -> 0x010c, blocks: (B:51:0x000d, B:53:0x0018, B:55:0x0036, B:59:0x0079, B:61:0x00a2, B:66:0x00af, B:68:0x00b6, B:71:0x00bc, B:73:0x00ca, B:78:0x00d7, B:80:0x00dd, B:83:0x00e3, B:58:0x0073, B:54:0x001f), top: B:88:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dd A[Catch: Exception -> 0x010c, TryCatch #0 {Exception -> 0x010c, blocks: (B:51:0x000d, B:53:0x0018, B:55:0x0036, B:59:0x0079, B:61:0x00a2, B:66:0x00af, B:68:0x00b6, B:71:0x00bc, B:73:0x00ca, B:78:0x00d7, B:80:0x00dd, B:83:0x00e3, B:58:0x0073, B:54:0x001f), top: B:88:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e3 A[Catch: Exception -> 0x010c, TRY_LEAVE, TryCatch #0 {Exception -> 0x010c, blocks: (B:51:0x000d, B:53:0x0018, B:55:0x0036, B:59:0x0079, B:61:0x00a2, B:66:0x00af, B:68:0x00b6, B:71:0x00bc, B:73:0x00ca, B:78:0x00d7, B:80:0x00dd, B:83:0x00e3, B:58:0x0073, B:54:0x001f), top: B:88:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean R(int r12, float r13) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wm0.i.R(int, float):boolean");
    }

    public final boolean S(float f16, int i16) {
        Camera.Parameters parametersC;
        Object next;
        d1 d1Var = this.f393539z;
        String str = this.f393536w;
        if (d1Var == null || this.A == null) {
            m2.e(str, "maybe sth. is wrong ,camera is null", null);
            return false;
        }
        if (d1Var != null) {
            try {
                parametersC = d1Var.c();
            } catch (Exception e16) {
                m2.n(str, e16, "setPreviewSize Exception, %s, %s", Looper.myLooper(), e16.getMessage());
                return false;
            }
        } else {
            parametersC = null;
        }
        if (parametersC == null) {
            return false;
        }
        List<Camera.Size> supportedPreviewSizes = parametersC.getSupportedPreviewSizes();
        kotlin.jvm.internal.o.f(supportedPreviewSizes, "getSupportedPreviewSizes(...)");
        n0.D0(supportedPreviewSizes, new f());
        Iterator<T> it = supportedPreviewSizes.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Camera.Size size = (Camera.Size) next;
            if (((double) Math.abs(((((float) size.width) * 1.0f) / ((float) size.height)) - f16)) <= 0.1d && size.width <= i16) {
                break;
            }
        }
        Camera.Size size2 = (Camera.Size) next;
        if (size2 == null) {
            return false;
        }
        parametersC.setPreviewSize(size2.width, size2.height);
        v63.g0 g0Var = this.f393509k;
        g0Var.f379380c = size2.width;
        g0Var.f379379b = size2.height;
        this.f393517s = new Point(size2.width, size2.height);
        m2.j(str, "selectRatioAndResolutionLimitPreviewSize final select target:" + size2.width + 'x' + size2.height, null);
        d1 d1Var2 = this.f393539z;
        if (d1Var2 != null) {
            d1Var2.f(parametersC);
        }
        return true;
    }

    public final void T() {
        Camera.Parameters parametersC;
        d1 d1Var = this.f393539z;
        if (d1Var == null || d1Var == null) {
            return;
        }
        String str = this.f393536w;
        if (d1Var != null) {
            try {
                parametersC = d1Var.c();
            } catch (Exception e16) {
                m2.e(str, "setPreviewCallbackImpl error: %s", e16.getMessage());
                return;
            }
        } else {
            parametersC = null;
        }
        if (parametersC == null) {
            return;
        }
        v63.g0 g0Var = this.f393509k;
        int bitsPerPixel = ((g0Var.f379380c * g0Var.f379379b) * ImageFormat.getBitsPerPixel(parametersC.getPreviewFormat())) / 8;
        m2.j(str, "setPreviewCallbackImpl  size: " + bitsPerPixel, null);
        for (int i16 = 0; i16 < 5; i16++) {
            byte[] bArrM = x.f389385d.m(Integer.valueOf(bitsPerPixel));
            d1 d1Var2 = this.f393539z;
            if (d1Var2 != null) {
                d1Var2.a(bArrM);
            }
        }
        this.C.d();
        this.D.d();
        this.E.d();
        this.F.d();
        this.G.d();
        d1 d1Var3 = this.f393539z;
        if (d1Var3 != null) {
            d1Var3.h(new g(this));
        }
    }

    public void U() {
        String str = this.f393536w;
        d1 d1Var = this.f393539z;
        if (d1Var != null) {
            try {
                kotlin.jvm.internal.o.d(d1Var);
                Camera.Parameters parametersC = d1Var.c();
                m2.j(str, "setPreviewCallbackImpl", null);
                v63.g0 g0Var = this.f393509k;
                int i16 = g0Var.f379380c * g0Var.f379379b;
                kotlin.jvm.internal.o.d(parametersC);
                int bitsPerPixel = (i16 * ImageFormat.getBitsPerPixel(parametersC.getPreviewFormat())) / 8;
                for (int i17 = 0; i17 < 5; i17++) {
                    byte[] bArrM = x.f389385d.m(Integer.valueOf(bitsPerPixel));
                    d1 d1Var2 = this.f393539z;
                    kotlin.jvm.internal.o.d(d1Var2);
                    d1Var2.a(bArrM);
                }
                this.C.d();
                this.D.d();
                this.E.d();
                this.F.d();
                this.G.d();
                d1 d1Var3 = this.f393539z;
                kotlin.jvm.internal.o.d(d1Var3);
                d1Var3.h(new h(this));
            } catch (Exception e16) {
                m2.e(str, "setPreviewCallbackImpl error: %s", e16.getMessage());
            }
        }
    }

    public void V() {
        d1 d1Var;
        d1 d1Var2;
        d1 d1Var3;
        jn0.c cVar;
        HashMap map;
        jn0.b bVar;
        HashMap map2;
        SightParams sightParams = y.f389387b.f389388a;
        Integer numValueOf = sightParams != null ? Integer.valueOf(sightParams.f140027t) : 0;
        Object[] objArr = new Object[6];
        objArr[0] = numValueOf;
        vn.e eVar = v1.f384934b;
        boolean z16 = true;
        objArr[1] = eVar.f384790w == 1 ? "Range" : eVar.f384789v == 1 ? "Fix" : "Error";
        objArr[2] = Boolean.valueOf(eVar.f384791x == 1);
        objArr[3] = Boolean.valueOf(eVar.f384792y == 1);
        objArr[4] = Boolean.valueOf(eVar.f384793z == 1);
        objArr[5] = Boolean.valueOf(eVar.A == 1);
        String str = this.f393536w;
        m2.j(str, "startPreview Texture:: sightTest %s, config list: setFPS[%s], setYUV420SP[%B], useMetering[%B], useContinueFocus[%B] mUseContinueVideoFocusMode[%B]", objArr);
        boolean zBooleanValue = !(eVar.f384790w == 1 && (numValueOf.intValue() == 0 || numValueOf.intValue() == 1)) && eVar.f384789v == 1 && (numValueOf.intValue() == 0 || numValueOf.intValue() == 5);
        jn0.c cVar2 = this.f393511m;
        if (cVar2 != null) {
            if ((cVar2 != null ? cVar2.f281386a : null) != null) {
                if (((cVar2 == null || (map2 = cVar2.f281386a) == null) ? null : (jn0.b) map2.get(Integer.valueOf(!this.f393505g ? 1 : 0))) != null && (cVar = this.f393511m) != null && (map = cVar.f281386a) != null && (bVar = (jn0.b) map.get(Integer.valueOf(!this.f393505g ? 1 : 0))) != null) {
                    Integer num = bVar.f281384c;
                    if (num != null) {
                        this.L = num.intValue();
                    }
                    Boolean bool = bVar.f281385d;
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    }
                }
            }
        }
        d1 d1Var4 = this.f393539z;
        String str2 = this.f393501c;
        if (d1Var4 != null) {
            try {
                Camera.Parameters parametersC = d1Var4.c();
                if (zBooleanValue) {
                    Z(parametersC, this.L);
                } else {
                    kotlin.jvm.internal.o.d(parametersC);
                    Y(parametersC, this.L);
                }
                m2.j(str2, "use fix mode %B, supported preview frame rates %s", Boolean.valueOf(zBooleanValue), parametersC.getSupportedPreviewFrameRates());
                d1Var4.f(parametersC);
            } catch (Exception e16) {
                m2.j(str2, "setPreviewFrameRate Exception, %s, %s", Looper.myLooper(), e16.getMessage());
            }
        }
        if (v1.f384934b.f384791x == 1 && ((numValueOf.intValue() == 0 || numValueOf.intValue() == 2) && (d1Var3 = this.f393539z) != null)) {
            try {
                m2.j(str, "safeSetPreviewFormat", null);
                Camera.Parameters parametersC2 = d1Var3.c();
                List<Integer> supportedPreviewFormats = parametersC2.getSupportedPreviewFormats();
                if (supportedPreviewFormats == null || !supportedPreviewFormats.contains(17)) {
                    m2.e(str, "not support YCbCr_420_SP", null);
                }
                parametersC2.setPreviewFormat(17);
                d1Var3.f(parametersC2);
            } catch (Exception e17) {
                m2.j(str, "setPreviewFormat Exception, %s, %s", Looper.myLooper(), e17.getMessage());
            }
        }
        int i16 = v1.f384941i.f384807i;
        if (i16 != -1 && i16 == 1 && eo.h.b(14) && (d1Var2 = this.f393539z) != null) {
            try {
                m2.j(str, "safeSetMetering", null);
                Camera.Parameters parametersC3 = d1Var2.c();
                if (parametersC3.getMaxNumMeteringAreas() > 0) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new Camera.Area(new Rect(-1000, -1000, 1000, 1000), 600));
                    parametersC3.setMeteringAreas(arrayList);
                }
                d1Var2.f(parametersC3);
            } catch (Exception e18) {
                m2.j(str, "safeSetMetering Exception, %s, %s", Looper.myLooper(), e18.getMessage());
            }
        }
        if (v1.f384934b.f384793z == 1 && ((numValueOf.intValue() == 0 || numValueOf.intValue() == 4) && (d1Var = this.f393539z) != null)) {
            try {
                Camera.Parameters parametersC4 = d1Var.c();
                List<String> supportedFocusModes = parametersC4.getSupportedFocusModes();
                if (supportedFocusModes != null && supportedFocusModes.contains("continuous-picture")) {
                    m2.j(str, "support continuous picture", null);
                    parametersC4.setFocusMode("continuous-picture");
                } else if (supportedFocusModes != null && supportedFocusModes.contains("continuous-video")) {
                    m2.j(str, "support continuous video", null);
                    parametersC4.setFocusMode("continuous-video");
                } else if (supportedFocusModes == null || !supportedFocusModes.contains("auto")) {
                    m2.j(str, "not support continuous video or auto focus", null);
                } else {
                    m2.j(str, "support auto focus", null);
                    parametersC4.setFocusMode("auto");
                }
                this.f393503e.f424792m = parametersC4.getFocusMode();
                d1Var.f(parametersC4);
            } catch (Exception e19) {
                m2.j(str, "setFocusMode Exception, %s, %s", Looper.myLooper(), e19.getMessage());
            }
        }
        if (v1.f384934b.A == 1 && numValueOf.intValue() != 0) {
            numValueOf.intValue();
        }
        try {
            d1 d1Var5 = this.f393539z;
            Camera.Parameters parametersC5 = d1Var5 != null ? d1Var5.c() : null;
            if (parametersC5 == null || !parametersC5.isZoomSupported()) {
                z16 = false;
            }
            if (z16) {
                parametersC5.setZoom(0);
            }
            d1 d1Var6 = this.f393539z;
            if (d1Var6 != null) {
                d1Var6.f(parametersC5);
            }
        } catch (Exception e26) {
            m2.e(str, "safeResetZoom error: %s", e26.getMessage());
        }
        try {
            d1 d1Var7 = this.f393539z;
            P(d1Var7 != null ? d1Var7.c() : null);
        } catch (Exception unused) {
            m2.j(str, "current get parameters is null", null);
        }
    }

    public final void W(SurfaceTexture surfaceTexture, SurfaceHolder surfaceHolder, int i16) {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String str = "start startPreviewWithCPU,Looper.myLooper(): " + Looper.myLooper() + ",surfaceTexture:" + surfaceTexture + ", surface:" + surfaceHolder;
        String str2 = this.f393536w;
        m2.j(str2, str, null);
        if (G()) {
            m2.j(str2, "startPreviewWithCPU, camera previewing", null);
            return;
        }
        try {
            Q(i16);
            V();
            T();
            if (O(surfaceTexture, surfaceHolder)) {
                this.f393506h = a.f393496e;
            }
        } catch (Exception e16) {
            m2.e(str2, "start preview FAILED, %s, %s", Looper.myLooper(), e16.getMessage());
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markCameraOpenFailed", null);
            g0.INSTANCE.B(985L, 5L, 1L);
        }
        m2.j(str2, "start preview end, use %dms %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Looper.myLooper());
    }

    public void X(SurfaceTexture surfaceTexture, SurfaceHolder surfaceHolder, int i16) {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String str = "start startPreviewWithGPU,Looper.myLooper(): " + Looper.myLooper() + "  ,surfaceTexture:" + surfaceTexture + ", surface:" + surfaceHolder;
        String str2 = this.f393536w;
        m2.j(str2, str, null);
        if (G()) {
            m2.j(str2, "startPreviewWithGPU, camera previewing", null);
            return;
        }
        try {
            if (this.f393508j) {
                R(i16, 0.0f);
                U();
            } else {
                I(i16);
            }
            V();
            if (O(surfaceTexture, surfaceHolder)) {
                this.f393506h = a.f393496e;
            }
        } catch (Exception e16) {
            m2.e(str2, "start preview FAILED, %s, %s", Looper.myLooper(), e16.getMessage());
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markCameraOpenFailed", null);
            g0.INSTANCE.B(985L, 5L, 1L);
        }
        m2.j(str2, "start preview end, use %dms %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Looper.myLooper());
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Y(android.hardware.Camera.Parameters r17, int r18) {
        /*
            r16 = this;
            r1 = r16
            r0 = r17
            r2 = r18
            java.lang.String r3 = "p"
            kotlin.jvm.internal.o.g(r0, r3)
            vn.e r3 = vn.v1.f384934b
            int r3 = r3.f384787t
            java.lang.String r4 = r1.f393501c
            if (r3 <= 0) goto L1b
            r0 = 0
            java.lang.String r2 = "set frame rate > 0, do not try set preview fps range"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r0)
            return
        L1b:
            java.util.List r3 = r17.getSupportedPreviewFpsRange()
            if (r3 == 0) goto Lc3
            int r5 = r3.size()
            if (r5 != 0) goto L29
            goto Lc3
        L29:
            int r5 = r3.size()
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = 0
            r8 = r6
            r9 = r7
            r10 = r9
        L33:
            r11 = 1
            if (r9 >= r5) goto L77
            java.lang.Object r12 = r3.get(r9)
            int[] r12 = (int[]) r12
            if (r12 == 0) goto L74
            int r13 = r12.length
            if (r13 > r11) goto L42
            goto L74
        L42:
            r13 = r12[r7]
            r12 = r12[r11]
            java.lang.Integer r14 = java.lang.Integer.valueOf(r9)
            java.lang.Integer r15 = java.lang.Integer.valueOf(r13)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r12)
            java.lang.Object[] r11 = new java.lang.Object[]{r14, r15, r11}
            java.lang.String r14 = r1.f393536w
            java.lang.String r15 = "dkfps %d:[%d %d]"
            com.tencent.mm.sdk.platformtools.m2.j(r14, r15, r11)
            if (r13 < 0) goto L74
            if (r12 >= r13) goto L62
            goto L74
        L62:
            if (r12 < r8) goto L68
            if (r10 != 0) goto L68
            r8 = r12
            r6 = r13
        L68:
            if (r2 == 0) goto L6f
            int r11 = r2 * 1000
            if (r12 < r11) goto L74
            goto L73
        L6f:
            r11 = 30000(0x7530, float:4.2039E-41)
            if (r12 < r11) goto L74
        L73:
            r10 = 1
        L74:
            int r9 = r9 + 1
            goto L33
        L77:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r8)
            r5 = 30
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r5}
            java.lang.String r3 = "dkfps get fit  [%d %d], max target fps %d"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r3, r2)
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r6 == r2) goto Lc3
            if (r8 != r2) goto L96
            goto Lc3
        L96:
            r0.setPreviewFpsRange(r6, r8)     // Catch: java.lang.Exception -> Lb0
            java.lang.String r0 = "set fps range %d %d"
            r2 = 2
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> Lb0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Exception -> Lb0
            r2[r7] = r3     // Catch: java.lang.Exception -> Lb0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Exception -> Lb0
            r5 = 1
            r2[r5] = r3     // Catch: java.lang.Exception -> Lb0
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r2)     // Catch: java.lang.Exception -> Lb0
            goto Lc3
        Lb0:
            r0 = move-exception
            android.os.Looper r2 = android.os.Looper.myLooper()
            java.lang.String r0 = r0.getMessage()
            java.lang.Object[] r0 = new java.lang.Object[]{r2, r0}
            java.lang.String r2 = "trySetPreviewFpsRangeParameters Exception, %s, %s"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r0)
        Lc3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wm0.i.Y(android.hardware.Camera$Parameters, int):void");
    }

    public void Z(Camera.Parameters parameters, int i16) {
        int iMin;
        int i17 = v1.f384934b.f384787t;
        String str = this.f393501c;
        if (i17 > 0) {
            m2.j(str, "set frame rate > 0, do not try set preview frame rate", null);
            return;
        }
        if (parameters == null) {
            m2.e(this.f393536w, "trySetPreviewFrameRateParameters error, p is null!", null);
            return;
        }
        try {
            List<Integer> supportedPreviewFrameRates = parameters.getSupportedPreviewFrameRates();
            if (supportedPreviewFrameRates == null || supportedPreviewFrameRates.size() <= 0) {
                return;
            }
            if (i16 != 0) {
                Object objMax = Collections.max(supportedPreviewFrameRates);
                kotlin.jvm.internal.o.f(objMax, "max(...)");
                iMin = Math.min(i16, ((Number) objMax).intValue());
            } else {
                Object objMax2 = Collections.max(supportedPreviewFrameRates);
                kotlin.jvm.internal.o.f(objMax2, "max(...)");
                iMin = Math.min(30, ((Number) objMax2).intValue());
            }
            parameters.setPreviewFrameRate(iMin);
            m2.j(str, "set preview frame rate %d", Integer.valueOf(iMin));
        } catch (Exception e16) {
            m2.j(str, "trySetPreviewFrameRateParameters Exception, %s, %s", Looper.myLooper(), e16.getMessage());
        }
    }

    @Override // wm0.o
    public boolean a() {
        Camera camera;
        String str = this.f393536w;
        try {
            m2.j(str, "triggerAutoFocus", null);
            d1 d1Var = this.f393539z;
            if (d1Var != null && (camera = d1Var.f384764a) != null) {
                camera.cancelAutoFocus();
            }
            d1 d1Var2 = this.f393539z;
            if (d1Var2 == null) {
                return true;
            }
            d1Var2.b(this.B);
            return true;
        } catch (Exception e16) {
            m2.s(str, "autofocus fail, exception %s", e16.getMessage());
            return false;
        }
    }

    @Override // wm0.o
    public int c() {
        return 1;
    }

    @Override // wm0.o
    public int d() {
        if (this.A == null || !G()) {
            return -1;
        }
        vn.h hVar = this.A;
        if (hVar != null) {
            return hVar.f384826b;
        }
        return 0;
    }

    @Override // wm0.o
    public boolean e(Context context, boolean z16) {
        String str = this.f393536w;
        kotlin.jvm.internal.o.g(context, "context");
        try {
            if (this.f393520v) {
                m2.j(str, "initCamera, already open", null);
                return true;
            }
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markCameraOpen", null);
            g0.INSTANCE.B(985L, 3L, 1L);
            this.f393505g = z16;
            release();
            int iA = z16 ? vn.i.a() : vn.i.b();
            m2.o(str, "use camera id %d, SrvDeviceInfo id %d", Integer.valueOf(iA), Integer.valueOf(v1.f384934b.B));
            this.A = new r().a(context, iA, null);
            m2.j(str, "open camera end, %s", Looper.myLooper());
            vn.h hVar = this.A;
            if (hVar == null) {
                m2.j(str, "open camera FAILED, %s", Looper.myLooper());
                K();
                return false;
            }
            d1 d1Var = hVar != null ? hVar.f384825a : null;
            this.f393539z = d1Var;
            if (d1Var != null) {
                d1Var.j("CommonCamera1");
            }
            this.K = false;
            v63.g0 g0Var = this.f393509k;
            vn.h hVar2 = this.A;
            g0Var.f379382e = hVar2 != null ? hVar2.f384826b : 0;
            if (this.f393539z != null) {
                this.f393520v = true;
                return true;
            }
            m2.e(str, "start camera FAILED!", null);
            K();
            return false;
        } catch (Exception e16) {
            m2.n(str, e16, "init camera failed!", new Object[0]);
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markCameraOpenFailed", null);
            g0.INSTANCE.B(985L, 5L, 1L);
            return false;
        }
    }

    @Override // wm0.o
    public int f() {
        return !this.f393505g ? 1 : 0;
    }

    @Override // wm0.o
    public void g(float f16, float f17, int i16, int i17, long j16) {
        if (G() && !eo.h.a(14)) {
            int i18 = xm0.c.f424779o;
            xm0.c cVar = this.f393503e;
            cVar.removeMessages(4354);
            cVar.f424787h = f16;
            cVar.f424788i = f17;
            cVar.f424789j = i16;
            cVar.f424790k = i17;
            cVar.sendMessageDelayed(cVar.obtainMessage(4354, this.f393539z), j16);
        }
    }

    @Override // wm0.o
    public int getFlashMode() {
        Camera.Parameters parametersC;
        d1 d1Var = this.f393539z;
        String flashMode = (d1Var == null || (parametersC = d1Var.c()) == null) ? null : parametersC.getFlashMode();
        if (flashMode == null) {
            return 2;
        }
        int iHashCode = flashMode.hashCode();
        if (iHashCode == 3551) {
            return !flashMode.equals("on") ? 2 : 1;
        }
        if (iHashCode != 109935) {
            return (iHashCode == 3005871 && flashMode.equals("auto")) ? 3 : 2;
        }
        flashMode.equals("off");
        return 2;
    }

    @Override // wm0.o
    public void i(v63.o oVar) {
        m2.o(this.f393536w, "addFrameDataCallback " + oVar, new Object[0]);
        if (oVar == null) {
            return;
        }
        synchronized (this.f393535J) {
            ((ArrayList) this.f393538y).add(oVar);
        }
    }

    @Override // wm0.o
    public void j(String tag, boolean z16) {
        kotlin.jvm.internal.o.g(tag, "tag");
    }

    @Override // wm0.o
    public void k(di5.l lVar) {
    }

    @Override // wm0.o
    public void l(String tag, int i16) {
        kotlin.jvm.internal.o.g(tag, "tag");
    }

    @Override // wm0.o
    public void m(float f16) {
        d1 d1Var;
        Camera.Parameters parametersC;
        if (this.f393519u || (d1Var = this.f393539z) == null) {
            return;
        }
        try {
            try {
                kotlin.jvm.internal.o.d(d1Var);
                parametersC = d1Var.c();
                kotlin.jvm.internal.o.d(parametersC);
            } catch (Exception e16) {
                m2.e(this.f393536w, "setForceZoomTargetRatio error: %s", e16.getMessage());
            }
            if (parametersC.isZoomSupported()) {
                if (this.H == null) {
                    return;
                }
                List<Integer> zoomRatios = parametersC.getZoomRatios();
                me5.b bVar = this.H;
                kotlin.jvm.internal.o.d(bVar);
                int iIndexOf = zoomRatios.indexOf(Integer.valueOf(bVar.d(fi5.d.b(f16 * 10))));
                if (iIndexOf >= 0 && iIndexOf <= parametersC.getMaxZoom()) {
                    this.f393519u = true;
                    parametersC.setZoom(iIndexOf);
                    d1 d1Var2 = this.f393539z;
                    kotlin.jvm.internal.o.d(d1Var2);
                    d1Var2.f(parametersC);
                }
            }
        } finally {
            this.f393519u = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x005c  */
    @Override // wm0.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.Rect n(float r7, float r8, float r9, int r10, int r11) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wm0.i.n(float, float, float, int, int):android.graphics.Rect");
    }

    @Override // wm0.o
    public String o() {
        try {
            d1 d1Var = this.f393539z;
            Camera.Parameters parametersC = d1Var != null ? d1Var.c() : null;
            String focusMode = parametersC != null ? parametersC.getFocusMode() : null;
            if (focusMode == null) {
                focusMode = "auto";
            }
            int iHashCode = focusMode.hashCode();
            if (iHashCode != -194628547) {
                if (iHashCode != 3005871) {
                    if (iHashCode == 910005312 && focusMode.equals("continuous-picture")) {
                        int i16 = jn0.d.I0;
                        return "continue-picture";
                    }
                } else if (focusMode.equals("auto")) {
                    int i17 = jn0.d.I0;
                    return "auto";
                }
            } else if (focusMode.equals("continuous-video")) {
                int i18 = jn0.d.I0;
                return "continue-video";
            }
            int i19 = jn0.d.I0;
            return "auto";
        } catch (Exception unused) {
            int i26 = jn0.d.I0;
            return "auto";
        }
    }

    @Override // wm0.o
    public void p() {
        if (G()) {
            int i16 = xm0.c.f424779o;
            this.f393503e.removeMessages(4354);
        }
    }

    @Override // wm0.o
    public void q(SurfaceTexture surfaceTexture, boolean z16, int i16) {
        this.f393512n = surfaceTexture;
        this.f393507i = z16;
        this.f393514p = i16;
        if (z16) {
            W(surfaceTexture, null, i16);
        } else {
            X(surfaceTexture, null, i16);
        }
    }

    @Override // wm0.o
    public void r(SurfaceTexture surfaceTexture, boolean z16, Float f16, int i16) {
        this.f393512n = surfaceTexture;
        this.f393507i = z16;
        this.f393514p = i16;
        this.f393516r = f16;
        if (f16 == null) {
            q(surfaceTexture, z16, i16);
            return;
        }
        String str = this.f393536w;
        if (z16) {
            float fFloatValue = f16.floatValue();
            boolean z17 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            m2.j(str, "start startPreviewWithCPURatio,Looper.myLooper(): " + Looper.myLooper() + ",surfaceTexture:" + surfaceTexture + ", surface:null", null);
            if (G()) {
                m2.j(str, "startPreviewWithCPU, camera previewing", null);
                return;
            }
            try {
            } catch (Exception e16) {
                m2.e(str, "start preview FAILED, %s, %s", Looper.myLooper(), e16.getMessage());
                m2.j("MicroMsg.MediaEditorIDKeyStat", "markCameraOpenFailed", null);
                g0.INSTANCE.B(985L, 5L, 1L);
            }
            if (!S(fFloatValue, i16)) {
                X(surfaceTexture, null, i16);
                return;
            }
            V();
            T();
            if (O(surfaceTexture, null)) {
                this.f393506h = a.f393496e;
            }
            m2.j(str, "start preview end, use %dms %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Looper.myLooper());
            return;
        }
        float fFloatValue2 = f16.floatValue();
        boolean z18 = x8.f182599a;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        m2.j(str, "start startPreviewWithGPU,Looper.myLooper(): " + Looper.myLooper() + "  ,surfaceTexture:" + surfaceTexture + ", surface:null", null);
        if (G()) {
            m2.j(str, "startPreviewWithGPU, camera previewing", null);
            return;
        }
        try {
        } catch (Exception e17) {
            m2.e(str, "start preview FAILED, %s, %s", Looper.myLooper(), e17.getMessage());
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markCameraOpenFailed", null);
            g0.INSTANCE.B(985L, 5L, 1L);
        }
        if (!S(fFloatValue2, i16)) {
            X(surfaceTexture, null, i16);
            return;
        }
        V();
        if (this.f393508j) {
            U();
        }
        if (O(surfaceTexture, null)) {
            this.f393506h = a.f393496e;
        }
        m2.j(str, "start preview end, use %dms %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2), Looper.myLooper());
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0093 A[Catch: Exception -> 0x00ca, TryCatch #0 {Exception -> 0x00ca, blocks: (B:51:0x0007, B:54:0x003c, B:57:0x005a, B:61:0x0062, B:63:0x0066, B:66:0x0076, B:75:0x0088, B:77:0x008f, B:81:0x009a, B:83:0x009e, B:84:0x00a1, B:86:0x00a5, B:87:0x00a8, B:78:0x0093, B:80:0x0097, B:88:0x00c3), top: B:93:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x009e A[Catch: Exception -> 0x00ca, TryCatch #0 {Exception -> 0x00ca, blocks: (B:51:0x0007, B:54:0x003c, B:57:0x005a, B:61:0x0062, B:63:0x0066, B:66:0x0076, B:75:0x0088, B:77:0x008f, B:81:0x009a, B:83:0x009e, B:84:0x00a1, B:86:0x00a5, B:87:0x00a8, B:78:0x0093, B:80:0x0097, B:88:0x00c3), top: B:93:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00a5 A[Catch: Exception -> 0x00ca, TryCatch #0 {Exception -> 0x00ca, blocks: (B:51:0x0007, B:54:0x003c, B:57:0x005a, B:61:0x0062, B:63:0x0066, B:66:0x0076, B:75:0x0088, B:77:0x008f, B:81:0x009a, B:83:0x009e, B:84:0x00a1, B:86:0x00a5, B:87:0x00a8, B:78:0x0093, B:80:0x0097, B:88:0x00c3), top: B:93:0x0007 }] */
    @Override // wm0.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void release() {
        /*
            r11 = this;
            java.lang.String r0 = r11.f393536w
            wm0.a r1 = wm0.a.f393495d
            r11.f393506h = r1
            r1 = 0
            v63.c r2 = r11.C     // Catch: java.lang.Exception -> Lca
            java.lang.String r2 = r2.c()     // Catch: java.lang.Exception -> Lca
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r2, r3)     // Catch: java.lang.Exception -> Lca
            v63.c r2 = r11.D     // Catch: java.lang.Exception -> Lca
            java.lang.String r2 = r2.c()     // Catch: java.lang.Exception -> Lca
            com.tencent.mm.sdk.platformtools.m2.j(r0, r2, r3)     // Catch: java.lang.Exception -> Lca
            v63.c r2 = r11.E     // Catch: java.lang.Exception -> Lca
            java.lang.String r2 = r2.c()     // Catch: java.lang.Exception -> Lca
            com.tencent.mm.sdk.platformtools.m2.j(r0, r2, r3)     // Catch: java.lang.Exception -> Lca
            v63.c r2 = r11.F     // Catch: java.lang.Exception -> Lca
            java.lang.String r2 = r2.c()     // Catch: java.lang.Exception -> Lca
            com.tencent.mm.sdk.platformtools.m2.j(r0, r2, r3)     // Catch: java.lang.Exception -> Lca
            v63.c r2 = r11.G     // Catch: java.lang.Exception -> Lca
            java.lang.String r2 = r2.c()     // Catch: java.lang.Exception -> Lca
            com.tencent.mm.sdk.platformtools.m2.j(r0, r2, r3)     // Catch: java.lang.Exception -> Lca
            vn.d1 r2 = r11.f393539z     // Catch: java.lang.Exception -> Lca
            xm0.c r4 = r11.f393503e
            r5 = 1
            if (r2 == 0) goto Lc3
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.f182599a     // Catch: java.lang.Exception -> Lca
            long r6 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Exception -> Lca
            java.lang.String r2 = "release camera beg, %s"
            java.lang.Object[] r8 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> Lca
            android.os.Looper r9 = android.os.Looper.myLooper()     // Catch: java.lang.Exception -> Lca
            r8[r1] = r9     // Catch: java.lang.Exception -> Lca
            com.tencent.mm.sdk.platformtools.m2.j(r0, r2, r8)     // Catch: java.lang.Exception -> Lca
            r4.removeCallbacksAndMessages(r3)     // Catch: java.lang.Exception -> Lca
            r11.K = r5     // Catch: java.lang.Exception -> Lca
            jn0.c r2 = r11.f393511m     // Catch: java.lang.Exception -> Lca
            if (r2 == 0) goto L93
            if (r2 == 0) goto L5d
            java.util.HashSet r8 = r2.f281387b     // Catch: java.lang.Exception -> Lca
            goto L5e
        L5d:
            r8 = r3
        L5e:
            if (r8 == 0) goto L93
            if (r2 == 0) goto L73
            java.util.HashSet r2 = r2.f281387b     // Catch: java.lang.Exception -> Lca
            if (r2 == 0) goto L73
            int r8 = jn0.d.I0     // Catch: java.lang.Exception -> Lca
            java.lang.String r8 = "preview_callback_remove"
            boolean r2 = r2.contains(r8)     // Catch: java.lang.Exception -> Lca
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Exception -> Lca
            goto L74
        L73:
            r2 = r3
        L74:
            if (r2 == 0) goto L81
            java.lang.Boolean r8 = java.lang.Boolean.FALSE     // Catch: java.lang.Exception -> Lca
            boolean r8 = kotlin.jvm.internal.o.b(r2, r8)     // Catch: java.lang.Exception -> Lca
            if (r8 == 0) goto L7f
            goto L81
        L7f:
            r8 = r1
            goto L82
        L81:
            r8 = r5
        L82:
            if (r8 == 0) goto L85
            goto L86
        L85:
            r2 = r3
        L86:
            if (r2 == 0) goto L9a
            r2.booleanValue()     // Catch: java.lang.Exception -> Lca
            vn.d1 r2 = r11.f393539z     // Catch: java.lang.Exception -> Lca
            if (r2 == 0) goto L9a
            r2.g(r3)     // Catch: java.lang.Exception -> Lca
            goto L9a
        L93:
            vn.d1 r2 = r11.f393539z     // Catch: java.lang.Exception -> Lca
            if (r2 == 0) goto L9a
            r2.g(r3)     // Catch: java.lang.Exception -> Lca
        L9a:
            vn.d1 r2 = r11.f393539z     // Catch: java.lang.Exception -> Lca
            if (r2 == 0) goto La1
            r2.l()     // Catch: java.lang.Exception -> Lca
        La1:
            vn.d1 r2 = r11.f393539z     // Catch: java.lang.Exception -> Lca
            if (r2 == 0) goto La8
            r2.d()     // Catch: java.lang.Exception -> Lca
        La8:
            r11.f393539z = r3     // Catch: java.lang.Exception -> Lca
            java.lang.String r2 = "release camera end, use %dms, %s"
            r8 = 2
            java.lang.Object[] r8 = new java.lang.Object[r8]     // Catch: java.lang.Exception -> Lca
            long r9 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Exception -> Lca
            long r9 = r9 - r6
            java.lang.Long r6 = java.lang.Long.valueOf(r9)     // Catch: java.lang.Exception -> Lca
            r8[r1] = r6     // Catch: java.lang.Exception -> Lca
            android.os.Looper r6 = android.os.Looper.myLooper()     // Catch: java.lang.Exception -> Lca
            r8[r5] = r6     // Catch: java.lang.Exception -> Lca
            com.tencent.mm.sdk.platformtools.m2.j(r0, r2, r8)     // Catch: java.lang.Exception -> Lca
        Lc3:
            r4.f424791l = r5     // Catch: java.lang.Exception -> Lca
            r11.f393517s = r3     // Catch: java.lang.Exception -> Lca
            r11.f393520v = r1     // Catch: java.lang.Exception -> Lca
            goto Ld2
        Lca:
            r2 = move-exception
            java.lang.String r3 = "cameraRelease error"
            java.lang.Object[] r1 = new java.lang.Object[r1]
            com.tencent.mm.sdk.platformtools.m2.n(r0, r2, r3, r1)
        Ld2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wm0.i.release():void");
    }

    @Override // wm0.o
    public void s(boolean z16) {
        try {
            d1 d1Var = this.f393539z;
            Camera.Parameters parametersC = d1Var != null ? d1Var.c() : null;
            if (z16) {
                if (parametersC != null) {
                    parametersC.setFlashMode("torch");
                }
            } else if (parametersC != null) {
                parametersC.setFlashMode("off");
            }
            d1 d1Var2 = this.f393539z;
            if (d1Var2 == null) {
                return;
            }
            d1Var2.f(parametersC);
        } catch (Exception e16) {
            m2.n(this.f393536w, e16, "set flash mode error", new Object[0]);
        }
    }

    @Override // wm0.o
    public void setFlashMode(int i16) {
        if (i16 == 1) {
            s(true);
        } else if (i16 == 2) {
            s(false);
        } else {
            if (i16 != 3) {
                return;
            }
            s(false);
        }
    }

    @Override // wm0.o
    public void t(boolean z16, boolean z17, int i16) {
        int iIntValue;
        if (this.f393539z == null || !G()) {
            return;
        }
        try {
            try {
            } catch (Exception e16) {
                m2.e(this.f393536w, "triggerSmallZoom error: %s", e16.getMessage());
            }
            if (this.f393519u) {
                return;
            }
            d1 d1Var = this.f393539z;
            Camera.Parameters parametersC = d1Var != null ? d1Var.c() : null;
            if (parametersC != null && parametersC.isZoomSupported()) {
                this.f393519u = true;
                int zoom = parametersC.getZoom();
                ArrayList arrayList = this.I;
                int iIndexOf = arrayList.indexOf(Integer.valueOf(zoom));
                int maxZoom = parametersC.getMaxZoom();
                if (z16) {
                    if (zoom >= maxZoom) {
                        return;
                    }
                    if (iIndexOf == arrayList.size() - 1) {
                        iIntValue = ((Number) n0.g0(arrayList)).intValue();
                    } else {
                        Object obj = arrayList.get(iIndexOf + 1);
                        kotlin.jvm.internal.o.d(obj);
                        iIntValue = ((Number) obj).intValue();
                    }
                } else {
                    if (zoom == 0) {
                        return;
                    }
                    if (iIndexOf == 0) {
                        iIntValue = ((Number) n0.V(arrayList)).intValue();
                    } else {
                        Object obj2 = arrayList.get(iIndexOf - 1);
                        kotlin.jvm.internal.o.d(obj2);
                        iIntValue = ((Number) obj2).intValue();
                    }
                }
                parametersC.isSmoothZoomSupported();
                parametersC.setZoom(iIntValue);
                d1 d1Var2 = this.f393539z;
                if (d1Var2 != null) {
                    d1Var2.f(parametersC);
                }
            }
        } finally {
            this.f393519u = false;
        }
    }

    @Override // wm0.o
    public void u(int i16, int i17) {
        if (this.f393518t > 0) {
            return;
        }
        Point pointH = oj.h(a3.f181960a);
        int i18 = pointH.y;
        Object[] objArr = {Integer.valueOf(i16), pointH};
        String str = this.f393536w;
        m2.j(str, "calcScrollZoomStep, recordButtonTopLocation: %s, screenSize: %s", objArr);
        if (i18 / 2 >= i16) {
            return;
        }
        try {
            d1 d1Var = this.f393539z;
            if (d1Var != null) {
                Camera.Parameters parametersC = d1Var != null ? d1Var.c() : null;
                int maxZoom = parametersC != null ? parametersC.getMaxZoom() : 0;
                double d16 = maxZoom / ((i16 / 3.0d) / i17);
                if (d16 > 0.0d) {
                    this.f393518t = ((int) d16) + 1;
                }
                m2.j(str, "scrollSmallZoomStep: %s, maxZoom: %s", Integer.valueOf(this.f393518t), Integer.valueOf(maxZoom));
            }
        } catch (Exception e16) {
            m2.e(str, "calcScrollZoomStep error: %s", e16.getMessage());
        }
    }

    @Override // wm0.o
    public void v(v63.o oVar) {
        m2.o(this.f393536w, "removeFrameDataCallback " + oVar, new Object[0]);
        if (oVar == null) {
            return;
        }
        synchronized (this.f393535J) {
            ((ArrayList) this.f393538y).remove(oVar);
        }
    }

    @Override // wm0.o
    public Point w(boolean z16) {
        Point point;
        v63.g0 g0Var = this.f393509k;
        if (z16 && (point = this.f393517s) != null) {
            kotlin.jvm.internal.o.d(point);
            return point;
        }
        return new Point(g0Var.f379380c, g0Var.f379379b);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0019  */
    @Override // wm0.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int x(int r6, int r7) {
        /*
            r5 = this;
            java.lang.String r0 = r5.f393536w
            java.lang.String r1 = "infoOrientation: "
            r2 = 0
            r3 = 0
            android.hardware.Camera$CameraInfo r4 = new android.hardware.Camera$CameraInfo     // Catch: java.lang.Exception -> L63
            r4.<init>()     // Catch: java.lang.Exception -> L63
            android.hardware.Camera.getCameraInfo(r6, r4)     // Catch: java.lang.Exception -> L63
            if (r7 == 0) goto L19
            r6 = 1
            if (r7 == r6) goto L21
            r6 = 2
            if (r7 == r6) goto L1e
            r6 = 3
            if (r7 == r6) goto L1b
        L19:
            r6 = r3
            goto L23
        L1b:
            r6 = 270(0x10e, float:3.78E-43)
            goto L23
        L1e:
            r6 = 180(0xb4, float:2.52E-43)
            goto L23
        L21:
            r6 = 90
        L23:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L63
            r7.<init>(r1)     // Catch: java.lang.Exception -> L63
            int r1 = r4.orientation     // Catch: java.lang.Exception -> L63
            r7.append(r1)     // Catch: java.lang.Exception -> L63
            java.lang.String r1 = ", screenRotation: "
            r7.append(r1)     // Catch: java.lang.Exception -> L63
            r7.append(r6)     // Catch: java.lang.Exception -> L63
            java.lang.String r1 = ", isBackCamera():"
            r7.append(r1)     // Catch: java.lang.Exception -> L63
            boolean r1 = r5.f393505g     // Catch: java.lang.Exception -> L63
            r7.append(r1)     // Catch: java.lang.Exception -> L63
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Exception -> L63
            com.tencent.mm.sdk.platformtools.m2.j(r0, r7, r2)     // Catch: java.lang.Exception -> L63
            boolean r7 = r5.f393505g     // Catch: java.lang.Exception -> L63
            if (r7 != 0) goto L54
            int r7 = r4.orientation     // Catch: java.lang.Exception -> L63
            int r7 = r7 + r6
            int r7 = r7 % 360
            int r6 = 360 - r7
            int r6 = r6 % 360
            goto L5b
        L54:
            int r7 = r4.orientation     // Catch: java.lang.Exception -> L63
            int r7 = r7 - r6
            int r7 = r7 + 360
            int r6 = r7 % 360
        L5b:
            vn.h r7 = r5.A     // Catch: java.lang.Exception -> L63
            if (r7 != 0) goto L60
            goto L62
        L60:
            r7.f384826b = r6     // Catch: java.lang.Exception -> L63
        L62:
            return r6
        L63:
            r6 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r1 = "setCameraDisplayOrientation failed cause "
            r7.<init>(r1)
            java.lang.String r6 = r6.getMessage()
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r6, r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: wm0.i.x(int, int):int");
    }

    @Override // wm0.o
    public boolean y(Rect focusArea, Rect meteringArea) {
        String str = this.f393536w;
        kotlin.jvm.internal.o.g(focusArea, "focusArea");
        kotlin.jvm.internal.o.g(meteringArea, "meteringArea");
        try {
            m2.j(str, "focus on area :: focus rect %s, meter rect %s", focusArea, meteringArea);
            d1 d1Var = this.f393539z;
            Camera.Parameters parametersC = d1Var != null ? d1Var.c() : null;
            List<String> supportedFocusModes = parametersC != null ? parametersC.getSupportedFocusModes() : null;
            if (supportedFocusModes != null && supportedFocusModes.contains("auto")) {
                parametersC.setFocusMode("auto");
            }
            if ((parametersC != null ? parametersC.getMaxNumFocusAreas() : 0) > 0) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(new Camera.Area(focusArea, 1000));
                if (parametersC != null) {
                    parametersC.setFocusAreas(arrayList);
                }
            }
            if ((parametersC != null ? parametersC.getMaxNumMeteringAreas() : 0) > 0) {
                ArrayList arrayList2 = new ArrayList(1);
                arrayList2.add(new Camera.Area(meteringArea, 1000));
                if (parametersC != null) {
                    parametersC.setMeteringAreas(arrayList2);
                }
            }
            d1 d1Var2 = this.f393539z;
            if (d1Var2 != null) {
                d1Var2.f(parametersC);
            }
            d1 d1Var3 = this.f393539z;
            if (d1Var3 != null) {
                d1Var3.b(this.B);
            }
            return true;
        } catch (Exception e16) {
            m2.s(str, "autofocus with area fail, exception %s", e16.getMessage());
            return false;
        }
    }

    @Override // wm0.o
    public c z() {
        int i16;
        int i17;
        int i18;
        Point point;
        Point point2;
        int i19 = 0;
        String str = this.f393536w;
        m2.o(str, "generateCameraConfig", new Object[0]);
        if (this.f393539z == null) {
            m2.j(str, "generateCameraConfig, camera is null!!", null);
            return null;
        }
        if (!G()) {
            m2.j(str, "generateCameraConfig, camera not previewing", null);
            return null;
        }
        d1 d1Var = this.f393539z;
        v63.g0 g0Var = this.f393509k;
        if (d1Var == null || this.A == null) {
            i16 = 0;
        } else {
            try {
                i16 = (!this.f393507i || (point2 = this.f393517s) == null) ? g0Var.f379380c : point2.x;
            } catch (Exception e16) {
                m2.e(str, "getPreviewWidth: %s", e16.getMessage());
            }
        }
        c cVar = this.f393510l;
        cVar.getClass();
        c.f393523c = i16;
        if (this.f393539z == null || this.A == null) {
            i17 = 0;
        } else {
            try {
                i17 = (!this.f393507i || (point = this.f393517s) == null) ? g0Var.f379379b : point.y;
            } catch (Exception e17) {
                m2.e(str, "getPreviewHeight: %s", e17.getMessage());
            }
        }
        c.f393522b = i17;
        vn.h hVar = this.A;
        boolean z16 = hVar != null && ((i18 = hVar.f384826b) == 90 || i18 == 270);
        int i26 = g0Var.f379380c;
        c.f393526f = i26;
        int i27 = g0Var.f379379b;
        c.f393527g = i27;
        if (z16) {
            c.f393526f = i27;
            c.f393527g = i26;
        }
        if (hVar == null || !G()) {
            i19 = -1;
        } else {
            vn.h hVar2 = this.A;
            if (hVar2 != null) {
                i19 = hVar2.f384826b;
            }
        }
        c.f393524d = i19;
        c.f393528h = !this.f393505g;
        c.f393529i = this.f393507i;
        return cVar;
    }
}
