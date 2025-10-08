package vl0;

import am0.k;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Range;
import androidx.lifecycle.y;
import com.tencent.mm.autogen.mmdata.rpt.CameraReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import oh5.f0;
import ql0.x;
import th5.n;

/* loaded from: classes13.dex */
public abstract class f implements i {

    /* renamed from: d */
    public final int f384190d;

    /* renamed from: e */
    public Context f384191e;

    /* renamed from: f */
    public y f384192f;

    /* renamed from: g */
    public ql0.y f384193g;

    /* renamed from: h */
    public x f384194h;

    /* renamed from: i */
    public am0.c f384195i;

    /* renamed from: m */
    public am0.b f384196m;

    /* renamed from: o */
    public Continuation f384198o;

    /* renamed from: q */
    public boolean f384200q;

    /* renamed from: r */
    public int f384201r;

    /* renamed from: n */
    public final am0.d f384197n = new am0.d(null, null, false, 0, 0, false, 0, 127, null);

    /* renamed from: p */
    public final r4 f384199p = r4.H("MicroMsg.Camera.BaseCameraInstance");

    /* renamed from: s */
    public em0.f f384202s = em0.f.f222058d;

    public f(int i16) {
        this.f384190d = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object D(vl0.f r9, kotlin.coroutines.Continuation r10) {
        /*
            boolean r0 = r10 instanceof vl0.a
            if (r0 == 0) goto L13
            r0 = r10
            vl0.a r0 = (vl0.a) r0
            int r1 = r0.f384167g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f384167g = r1
            goto L18
        L13:
            vl0.a r0 = new vl0.a
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.f384165e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f384167g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            r5 = 2
            r6 = 0
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L36
            if (r2 != r5) goto L2e
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lbb
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L36:
            java.lang.Object r9 = r0.f384164d
            vl0.f r9 = (vl0.f) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto La8
        L3e:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.String r10 = "onResume"
            java.lang.String r2 = "MicroMsg.Camera.BaseCameraInstance"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r10, r6)
            r0.f384164d = r9
            r0.f384167g = r4
            r9.getClass()
            th5.n r10 = new th5.n
            kotlin.coroutines.Continuation r7 = uh5.f.b(r0)
            r10.<init>(r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "makeSureScreenReady >> "
            r7.<init>(r8)
            am0.d r8 = r9.f384197n
            am0.k r8 = r8.f4299b
            am0.j r8 = r8.f4314a
            int r8 = r8.f4312a
            r7.append(r8)
            java.lang.String r8 = ", "
            r7.append(r8)
            am0.d r8 = r9.f384197n
            am0.k r8 = r8.f4299b
            am0.j r8 = r8.f4314a
            int r8 = r8.f4313b
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r7, r6)
            am0.d r2 = r9.f384197n
            am0.k r2 = r2.f4299b
            am0.j r2 = r2.f4314a
            int r7 = r2.f4312a
            if (r7 <= 0) goto L90
            int r2 = r2.f4313b
            if (r2 <= 0) goto L90
            goto L91
        L90:
            r4 = 0
        L91:
            if (r4 == 0) goto L9b
            java.lang.Object r2 = kotlin.Result.m311constructorimpl(r3)
            r10.resumeWith(r2)
            goto L9d
        L9b:
            r9.f384198o = r10
        L9d:
            java.lang.Object r10 = r10.a()
            if (r10 != r1) goto La4
            goto La5
        La4:
            r10 = r3
        La5:
            if (r10 != r1) goto La8
            return r1
        La8:
            boolean r10 = r9.w()
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            r0.f384164d = r6
            r0.f384167g = r5
            java.lang.Object r9 = r9.p(r10, r0)
            if (r9 != r1) goto Lbb
            return r1
        Lbb:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vl0.f.D(vl0.f, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object E(vl0.f r22, int r23, int r24, int r25, boolean r26, kotlin.coroutines.Continuation r27) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vl0.f.E(vl0.f, int, int, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object G(vl0.f r10, kotlin.coroutines.Continuation r11) {
        /*
            boolean r0 = r11 instanceof vl0.d
            if (r0 == 0) goto L13
            r0 = r11
            vl0.d r0 = (vl0.d) r0
            int r1 = r0.f384185h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f384185h = r1
            goto L18
        L13:
            vl0.d r0 = new vl0.d
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.f384183f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f384185h
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L46
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            int r10 = r0.f384182e
            java.lang.Object r0 = r0.f384181d
            vl0.f r0 = (vl0.f) r0
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lce
        L32:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3a:
            int r10 = r0.f384182e
            java.lang.Object r2 = r0.f384181d
            vl0.f r2 = (vl0.f) r2
            kotlin.ResultKt.throwOnFailure(r11)
            r7 = r10
            r10 = r2
            goto Lad
        L46:
            kotlin.ResultKt.throwOnFailure(r11)
            int r11 = r10.d()
            int r2 = r10.A()
            int r6 = r2 - r11
            int r6 = r6 + 360
            int r6 = r6 % 360
            int r7 = r11 - r2
            int r7 = r7 + 360
            int r7 = r7 % 360
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "cameraRotate:"
            r8.<init>(r9)
            r8.append(r11)
            java.lang.String r11 = " displayRotate:"
            r8.append(r11)
            r8.append(r2)
            java.lang.String r11 = " render rotate:"
            r8.append(r11)
            r8.append(r6)
            java.lang.String r11 = " mirror:"
            r8.append(r11)
            boolean r11 = r10.needMirror()
            r8.append(r11)
            java.lang.String r11 = " focusRotate:"
            r8.append(r11)
            r8.append(r7)
            java.lang.String r11 = r8.toString()
            java.lang.String r2 = "MicroMsg.Camera.BaseCameraInstance"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r11, r5)
            ql0.x r11 = r10.f384194h
            if (r11 == 0) goto Laf
            r0.f384181d = r10
            r0.f384182e = r7
            r0.f384185h = r4
            ql0.u r2 = new ql0.u
            r2.<init>(r6, r11, r5)
            java.lang.String r4 = "updateInputRotate"
            java.lang.Object r11 = r11.m(r4, r2, r0)
            if (r11 != r1) goto Lad
            return r1
        Lad:
            oh5.f0 r11 = (oh5.f0) r11
        Laf:
            ql0.x r11 = r10.f384194h
            if (r11 == 0) goto Ld2
            boolean r2 = r10.needMirror()
            r0.f384181d = r10
            r0.f384182e = r7
            r0.f384185h = r3
            ql0.t r3 = new ql0.t
            r3.<init>(r2, r11, r5)
            java.lang.String r2 = "updateInputMirror"
            java.lang.Object r11 = r11.m(r2, r3, r0)
            if (r11 != r1) goto Lcc
            return r1
        Lcc:
            r0 = r10
            r10 = r7
        Lce:
            oh5.f0 r11 = (oh5.f0) r11
            r7 = r10
            r10 = r0
        Ld2:
            r10.F(r7)
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: vl0.f.G(vl0.f, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0071 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object H(vl0.f r7, kotlin.coroutines.Continuation r8) {
        /*
            boolean r0 = r8 instanceof vl0.e
            if (r0 == 0) goto L13
            r0 = r8
            vl0.e r0 = (vl0.e) r0
            int r1 = r0.f384189g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f384189g = r1
            goto L18
        L13:
            vl0.e r0 = new vl0.e
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f384187e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f384189g
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L50
            if (r2 == r6) goto L48
            if (r2 == r5) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            kotlin.ResultKt.throwOnFailure(r8)
            goto L91
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            java.lang.Object r7 = r0.f384186d
            vl0.f r7 = (vl0.f) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L81
        L40:
            java.lang.Object r7 = r0.f384186d
            vl0.f r7 = (vl0.f) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L72
        L48:
            java.lang.Object r7 = r0.f384186d
            vl0.f r7 = (vl0.f) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L62
        L50:
            kotlin.ResultKt.throwOnFailure(r8)
            ql0.x r8 = r7.f384194h
            if (r8 == 0) goto L64
            r0.f384186d = r7
            r0.f384189g = r6
            java.lang.Object r8 = r8.k(r0)
            if (r8 != r1) goto L62
            return r1
        L62:
            oh5.f0 r8 = (oh5.f0) r8
        L64:
            r0.f384186d = r7
            r0.f384189g = r5
            r7.getClass()
            java.lang.Object r8 = G(r7, r0)
            if (r8 != r1) goto L72
            return r1
        L72:
            ql0.x r8 = r7.f384194h
            if (r8 == 0) goto L81
            r0.f384186d = r7
            r0.f384189g = r4
            java.lang.Object r8 = r8.i(r0)
            if (r8 != r1) goto L81
            return r1
        L81:
            ql0.x r7 = r7.f384194h
            if (r7 == 0) goto L92
            r8 = 0
            r0.f384186d = r8
            r0.f384189g = r3
            java.lang.Object r8 = r7.o(r0)
            if (r8 != r1) goto L91
            return r1
        L91:
            return r8
        L92:
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: vl0.f.H(vl0.f, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int A() {
        /*
            r4 = this;
            android.content.Context r0 = r4.f384191e
            r1 = 0
            if (r0 == 0) goto L33
            int r0 = com.tencent.mm.ui.nk.l(r0)
            if (r0 == 0) goto L1e
            r2 = 1
            if (r0 == r2) goto L1b
            r2 = 2
            if (r0 == r2) goto L18
            r2 = 3
            if (r0 == r2) goto L15
            goto L1e
        L15:
            r0 = 270(0x10e, float:3.78E-43)
            goto L1f
        L18:
            r0 = 180(0xb4, float:2.52E-43)
            goto L1f
        L1b:
            r0 = 90
            goto L1f
        L1e:
            r0 = 0
        L1f:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "displayRotation:"
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "MicroMsg.Camera.BaseCameraInstance"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r2, r1)
            return r0
        L33:
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.o(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vl0.f.A():int");
    }

    public am0.j B() {
        return this.f384197n.f4299b.f4315b;
    }

    public final boolean C() {
        am0.b bVar = this.f384196m;
        if (bVar != null && bVar.f4289a) {
            if ((bVar != null && bVar.f4290b) && this.f384200q && w()) {
                return true;
            }
        }
        return false;
    }

    public abstract void F(int i16);

    @Override // vl0.j
    public Object i(Continuation continuation) {
        m2.j("MicroMsg.Camera.BaseCameraInstance", "onPause", null);
        Object objS = s(continuation);
        return objS == uh5.a.f373049d ? objS : f0.f319900a;
    }

    @Override // vl0.i
    public Object j(int i16, int i17, Continuation continuation) {
        m2.j("MicroMsg.Camera.BaseCameraInstance", "updateScreenSize >> " + i16 + ", " + i17, null);
        Continuation continuation2 = this.f384198o;
        f0 f0Var = f0.f319900a;
        if (continuation2 != null) {
            ((n) continuation2).resumeWith(Result.m311constructorimpl(f0Var));
        }
        this.f384198o = null;
        return f0Var;
    }

    @Override // vl0.i
    public Object l(int i16, int i17, int i18, boolean z16, Continuation continuation) {
        return E(this, i16, i17, i18, z16, continuation);
    }

    @Override // vl0.i
    public Object n(Context context, y yVar, x xVar, ql0.y yVar2, Continuation continuation) {
        o.g(context, "<set-?>");
        this.f384191e = context;
        this.f384192f = yVar;
        this.f384194h = xVar;
        if (xVar != null) {
            xVar.f337984y = m();
        }
        this.f384193g = yVar2;
        k kVar = xVar.f337972m;
        am0.d dVar = this.f384197n;
        dVar.getClass();
        o.g(kVar, "<set-?>");
        dVar.f4299b = kVar;
        rl0.c cVar = rl0.c.f346827a;
        rl0.c.f346830d = dVar;
        return f0.f319900a;
    }

    @Override // vl0.i
    public boolean needMirror() {
        return w();
    }

    @Override // vl0.i
    public Object o(em0.f fVar, Continuation continuation) {
        m2.j("MicroMsg.Camera.BaseCameraInstance", "setCameraViewRatio >> " + fVar + ", " + this.f384202s, null);
        this.f384202s = fVar;
        return f0.f319900a;
    }

    @Override // vl0.i
    public boolean q() {
        return this.f384197n.f4298a.f4287b;
    }

    @Override // vl0.i
    public Object s(Continuation continuation) {
        this.f384197n.f4303f = false;
        return f0.f319900a;
    }

    @Override // vl0.j
    public Object t(Continuation continuation) {
        return D(this, continuation);
    }

    @Override // vl0.i
    public boolean u() {
        return this.f384197n.f4298a.f4288c;
    }

    public final Bitmap y(int i16, int i17, int i18, Bitmap bitmap, boolean z16) {
        if (bitmap == null) {
            return null;
        }
        if (i16 > 0 && i17 > 0) {
            float fMin = Math.min((i16 * 1.0f) / bitmap.getWidth(), (i17 * 1.0f) / bitmap.getHeight());
            return fMin >= 1.0f ? i18 == 0 ? bitmap : com.tencent.mm.sdk.platformtools.x.s0(bitmap, i18) : com.tencent.mm.sdk.platformtools.x.w0(bitmap, i18, fMin, fMin, z16);
        }
        if (i16 > 0) {
            float fMin2 = (i16 * 1.0f) / Math.min(bitmap.getHeight(), bitmap.getWidth());
            return (fMin2 < 1.0f || i18 != 0 || z16) ? com.tencent.mm.sdk.platformtools.x.w0(bitmap, i18, Math.min(fMin2, 1.0f), Math.min(fMin2, 1.0f), z16) : bitmap;
        }
        if (i17 > 0) {
            float fMin3 = Math.min((i17 * 1.0f) / Math.max(bitmap.getHeight(), bitmap.getWidth()), 1.0f);
            return (fMin3 < 1.0f || i18 != 0 || z16) ? com.tencent.mm.sdk.platformtools.x.w0(bitmap, i18, Math.min(fMin3, 1.0f), Math.min(fMin3, 1.0f), z16) : bitmap;
        }
        if (i18 <= 0) {
            return bitmap;
        }
        m2.e("MicroMsg.Camera.BaseCameraInstance", "BitmapUtil mirror error", null);
        return com.tencent.mm.sdk.platformtools.x.t0(bitmap, i18, true);
    }

    public final void z(Range range, int i16, int i17) {
        dm0.a aVar = dm0.a.f214982a;
        boolean z16 = this.f384200q;
        int i18 = this.f384190d;
        CameraReportStruct cameraReportStructA = aVar.a(i18);
        if (cameraReportStructA != null) {
            cameraReportStructA.W = z16 ? 1L : 2L;
        }
        int i19 = w() ? 1 : 2;
        CameraReportStruct cameraReportStructA2 = aVar.a(i18);
        if (cameraReportStructA2 != null) {
            cameraReportStructA2.V = i19;
        }
        CameraReportStruct cameraReportStructA3 = aVar.a(i18);
        if (cameraReportStructA3 != null) {
            cameraReportStructA3.f52840f = i17;
        }
        CameraReportStruct cameraReportStructA4 = aVar.a(i18);
        if (cameraReportStructA4 != null) {
            cameraReportStructA4.U = i16;
        }
        Integer num = range != null ? (Integer) range.getLower() : null;
        int iIntValue = num == null ? 0 : num.intValue();
        CameraReportStruct cameraReportStructA5 = aVar.a(i18);
        if (cameraReportStructA5 != null) {
            cameraReportStructA5.S = iIntValue;
        }
        Integer num2 = range != null ? (Integer) range.getUpper() : null;
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        CameraReportStruct cameraReportStructA6 = aVar.a(i18);
        if (cameraReportStructA6 != null) {
            cameraReportStructA6.T = iIntValue2;
        }
    }
}
