package si3;

import android.media.Image;
import android.media.ImageReader;
import android.os.Bundle;
import android.os.HandlerThread;
import android.view.Surface;
import android.view.ViewGroup;
import com.tencent.maas.camerafun.MJVideoFrame;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.model.ImproveRecordMaasFilterItem;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tavkit.component.TAVExporter;
import com.tencent.tavkit.component.TAVPlayer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import js0.k8;
import ki3.r2;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import ls0.g5;

/* loaded from: classes13.dex */
public final class n0 implements r2, ImageReader.OnImageAvailableListener {
    public q2 A;
    public q2 B;
    public long C;
    public boolean D;
    public final oh5.g E;

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f356593d;

    /* renamed from: e, reason: collision with root package name */
    public final li3.a f356594e;

    /* renamed from: f, reason: collision with root package name */
    public zj0.p0 f356595f;

    /* renamed from: g, reason: collision with root package name */
    public final x0 f356596g;

    /* renamed from: h, reason: collision with root package name */
    public int f356597h;

    /* renamed from: i, reason: collision with root package name */
    public ImproveRecordMaasFilterItem f356598i;

    /* renamed from: m, reason: collision with root package name */
    public final em0.h f356599m;

    /* renamed from: n, reason: collision with root package name */
    public RecordConfigProvider f356600n;

    /* renamed from: o, reason: collision with root package name */
    public final t0 f356601o;

    /* renamed from: p, reason: collision with root package name */
    public ImageReader f356602p;

    /* renamed from: q, reason: collision with root package name */
    public final HandlerThread f356603q;

    /* renamed from: r, reason: collision with root package name */
    public final b f356604r;

    /* renamed from: s, reason: collision with root package name */
    public final w0 f356605s;

    /* renamed from: t, reason: collision with root package name */
    public MJVideoFrame f356606t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f356607u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f356608v;

    /* renamed from: w, reason: collision with root package name */
    public s0 f356609w;

    /* renamed from: x, reason: collision with root package name */
    public final b f356610x;

    /* renamed from: y, reason: collision with root package name */
    public MJTime f356611y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f356612z;

    public n0(ViewGroup parent, ui3.z status, li3.a kitContext) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(kitContext, "kitContext");
        this.f356593d = parent;
        this.f356594e = kitContext;
        this.f356596g = y0.a(p1.f293216c.plus(r3.a(null, 1, null)));
        this.f356597h = 1;
        em0.j jVar = kitContext.f298283e;
        this.f356599m = jVar instanceof em0.h ? (em0.h) jVar : null;
        this.f356601o = new t0(null, null, 0, 0, 0, 31, null);
        int i16 = wd5.i.f391268b;
        this.f356603q = wd5.f.a("ProfessionalRecordTemplate-Use", -2);
        this.f356604r = new b();
        this.f356605s = new w0(0, 0, 0, 0, 15, null);
        this.f356607u = oh5.h.a(new j0(this));
        this.f356610x = new b();
        this.E = oh5.h.a(new v(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(si3.n0 r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: si3.n0.a(si3.n0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final ViewGroup b(n0 n0Var) {
        Object value = ((oh5.n) n0Var.f356607u).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ViewGroup) value;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(si3.n0 r9, int r10, boolean r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: si3.n0.c(si3.n0, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof si3.c
            if (r0 == 0) goto L13
            r0 = r6
            si3.c r0 = (si3.c) r0
            int r1 = r0.f356528g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f356528g = r1
            goto L18
        L13:
            si3.c r0 = new si3.c
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f356526e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f356528g
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            java.lang.Object r0 = r0.f356525d
            si3.n0 r0 = (si3.n0) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L58
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.q2 r6 = r5.A
            if (r6 == 0) goto L43
            boolean r6 = r6.a()
            if (r6 != r4) goto L43
            r6 = r4
            goto L44
        L43:
            r6 = r3
        L44:
            if (r6 == 0) goto L57
            kotlinx.coroutines.q2 r6 = r5.A
            if (r6 == 0) goto L57
            r0.f356525d = r5
            r0.f356528g = r4
            kotlinx.coroutines.b3 r6 = (kotlinx.coroutines.b3) r6
            java.lang.Object r6 = r6.S(r0)
            if (r6 != r1) goto L57
            return r1
        L57:
            r0 = r5
        L58:
            kotlinx.coroutines.q2 r6 = r0.A
            if (r6 == 0) goto L65
            kotlinx.coroutines.b3 r6 = (kotlinx.coroutines.b3) r6
            boolean r6 = r6.P()
            if (r6 != r4) goto L65
            r3 = r4
        L65:
            if (r3 != 0) goto L6f
            kotlinx.coroutines.q2 r6 = r0.A
            if (r6 != 0) goto L6c
            goto L6f
        L6c:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        L6f:
            kotlinx.coroutines.q2 r6 = r0.A
            r0 = 0
            if (r6 == 0) goto L7b
            kotlinx.coroutines.b3 r6 = (kotlinx.coroutines.b3) r6
            java.util.concurrent.CancellationException r6 = r6.C()
            goto L7c
        L7b:
            r6 = r0
        L7c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "setup failed:"
            r1.<init>(r2)
            r1.append(r6)
            r2 = 32
            r1.append(r2)
            if (r6 == 0) goto L93
            java.lang.Throwable r3 = r6.getCause()
            goto L94
        L93:
            r3 = r0
        L94:
            r1.append(r3)
            r1.append(r2)
            if (r6 == 0) goto La1
            java.lang.String r6 = r6.getMessage()
            goto La2
        La1:
            r6 = r0
        La2:
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            java.lang.String r1 = "MicroMsg.ProfessionalTemplateCorePlugin"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r6, r0)
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: si3.n0.d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object e(int i16, int i17, Continuation continuation) {
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new d(this, i16, i17, null), continuation);
        return objG == uh5.a.f373049d ? objG : oh5.f0.f319900a;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00dd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: si3.n0.f(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object g(Continuation continuation) {
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new g(this, null), continuation);
        return objG == uh5.a.f373049d ? objG : oh5.f0.f319900a;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0195 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0196 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(com.tencent.mm.plugin.recordvideo.model.ImproveRecordMaasFilterItem r18, boolean r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: si3.n0.h(com.tencent.mm.plugin.recordvideo.model.ImproveRecordMaasFilterItem, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object i(String str, Continuation continuation) {
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new e0(this, str, null), continuation);
        return objG == uh5.a.f373049d ? objG : oh5.f0.f319900a;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object j(kotlin.coroutines.Continuation r30) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: si3.n0.j(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object k(java.lang.String r36, kotlin.coroutines.Continuation r37) {
        /*
            r35 = this;
            r0 = r35
            r1 = r37
            boolean r2 = r1 instanceof si3.i0
            if (r2 == 0) goto L17
            r2 = r1
            si3.i0 r2 = (si3.i0) r2
            int r3 = r2.f356572g
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f356572g = r3
            goto L1c
        L17:
            si3.i0 r2 = new si3.i0
            r2.<init>(r0, r1)
        L1c:
            r10 = r2
            java.lang.Object r1 = r10.f356570e
            uh5.a r2 = uh5.a.f373049d
            int r3 = r10.f356572g
            r13 = -2
            r14 = 0
            r4 = 1
            if (r3 == 0) goto L3b
            if (r3 != r4) goto L33
            java.lang.Object r2 = r10.f356569d
            java.lang.String r2 = (java.lang.String) r2
            kotlin.ResultKt.throwOnFailure(r1)
            r15 = r2
            goto L63
        L33:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L3b:
            kotlin.ResultKt.throwOnFailure(r1)
            com.tencent.maas.camerafun.MJVideoFrame r1 = r0.f356606t
            if (r1 != 0) goto L48
            si3.v0 r1 = new si3.v0
            r1.<init>(r13, r14)
            return r1
        L48:
            zj0.p0 r3 = r0.f356595f
            if (r3 == 0) goto L66
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 60
            r12 = 0
            r15 = r36
            r10.f356569d = r15
            r10.f356572g = r4
            r4 = r1
            r5 = r36
            java.lang.Object r1 = zj0.p0.A(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            if (r1 != r2) goto L63
            return r2
        L63:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            goto L69
        L66:
            r15 = r36
            r1 = r14
        L69:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "takePicture >> "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "MicroMsg.ProfessionalTemplateCorePlugin"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r2, r14)
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.o.b(r1, r2)
            if (r1 == 0) goto Lbd
            java.lang.String r1 = "input"
            kotlin.jvm.internal.o.g(r15, r1)
            fn0.b r1 = new fn0.b
            r16 = r1
            r17 = 0
            r18 = 0
            r19 = 1
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 65019(0xfdfb, float:9.1111E-41)
            r34 = 0
            r26 = r15
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            si3.v0 r2 = new si3.v0
            r3 = 0
            r2.<init>(r3, r1)
            goto Lc2
        Lbd:
            si3.v0 r2 = new si3.v0
            r2.<init>(r13, r14)
        Lc2:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: si3.n0.k(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object l(boolean z16, Surface surface, Continuation continuation) {
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new l0(z16, surface, this, null), continuation);
        return objG == uh5.a.f373049d ? objG : oh5.f0.f319900a;
    }

    public final void m() {
        VideoTransPara videoTransParaTa;
        li3.c cVar;
        androidx.lifecycle.j0 j0Var = (androidx.lifecycle.j0) this.f356594e.f298285g.get(7);
        Bundle bundle = (j0Var == null || (cVar = (li3.c) j0Var.getValue()) == null) ? null : cVar.f298295c;
        int i16 = bundle != null ? bundle.getInt("PARAM_1_INT") : 3;
        float f16 = i16 != 2 ? i16 != 3 ? 1.0f : 0.5625f : 0.75f;
        m2.j("MicroMsg.ProfessionalTemplateCorePlugin", "updateOutputSize >> scale: " + f16, null);
        RecordConfigProvider recordConfigProvider = this.f356600n;
        if (recordConfigProvider == null || (videoTransParaTa = recordConfigProvider.f146462n) == null) {
            videoTransParaTa = mu0.r.Ka().Ta();
        }
        int i17 = videoTransParaTa.f66753d;
        t0 t0Var = this.f356601o;
        if (i17 <= 540) {
            yf.c cVar2 = yf.c.DIMENSION_LEVEL_540;
            t0Var.getClass();
            t0Var.f356632a = cVar2;
            am0.j jVar = t0Var.f356633b;
            jVar.f4312a = TAVPlayer.VIDEO_PLAYER_WIDTH;
            jVar.f4313b = (int) (TAVPlayer.VIDEO_PLAYER_WIDTH / f16);
            return;
        }
        if (i17 <= 720) {
            yf.c cVar3 = yf.c.DIMENSION_LEVEL_720;
            t0Var.getClass();
            t0Var.f356632a = cVar3;
            am0.j jVar2 = t0Var.f356633b;
            jVar2.f4312a = TAVExporter.VIDEO_EXPORT_WIDTH;
            jVar2.f4313b = (int) (TAVExporter.VIDEO_EXPORT_WIDTH / f16);
            return;
        }
        yf.c cVar4 = yf.c.DIMENSION_LEVEL_1080;
        t0Var.getClass();
        t0Var.f356632a = cVar4;
        am0.j jVar3 = t0Var.f356633b;
        jVar3.f4312a = 1080;
        jVar3.f4313b = (int) (1080 / f16);
    }

    @Override // ki3.r2
    public void onAttach() {
        m2.j("MicroMsg.ProfessionalTemplateCorePlugin", "onAttach", null);
        if (this.f356597h == 1 && this.f356598i == null) {
            return;
        }
        kotlinx.coroutines.l.d(this.f356596g, null, null, new w(this, null), 3, null);
    }

    @Override // ki3.r2
    public void onDetach() {
        m2.j("MicroMsg.ProfessionalTemplateCorePlugin", "onDetach", null);
        kotlinx.coroutines.l.d(this.f356596g, null, null, new x(this, null), 3, null);
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public void onImageAvailable(ImageReader imageReader) {
        b bVar = this.f356604r;
        w0 w0Var = this.f356605s;
        System.currentTimeMillis();
        Image imageAcquireNextImage = imageReader != null ? imageReader.acquireNextImage() : null;
        if (imageAcquireNextImage != null) {
            imageAcquireNextImage.getTimestamp();
        }
        if (imageAcquireNextImage != null) {
            try {
                try {
                } catch (Exception e16) {
                    m2.n("MicroMsg.ProfessionalTemplateCorePlugin", e16, "onImageAvailable error", new Object[0]);
                }
                if (imageAcquireNextImage.getPlanes() != null) {
                    Image.Plane plane = imageAcquireNextImage.getPlanes()[0];
                    ByteBuffer buffer = plane.getBuffer();
                    buffer.position(0);
                    bVar.a(imageAcquireNextImage.getWidth() * imageAcquireNextImage.getHeight() * plane.getPixelStride());
                    int rowStride = plane.getRowStride();
                    int pixelStride = plane.getPixelStride();
                    ArrayList arrayList = bVar.f356521a;
                    int i16 = bVar.f356522b;
                    bVar.f356522b = i16 + 1;
                    Object obj = arrayList.get(i16 % arrayList.size());
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    ByteBuffer byteBuffer = (ByteBuffer) obj;
                    byteBuffer.clear();
                    SightVideoJNI.nativeBufferCopy(buffer, byteBuffer, imageAcquireNextImage.getWidth() * pixelStride, imageAcquireNextImage.getHeight(), rowStride - (imageAcquireNextImage.getWidth() * pixelStride));
                    MJVideoFrame mJVideoFrame = new MJVideoFrame(imageAcquireNextImage.getWidth(), imageAcquireNextImage.getHeight(), imageAcquireNextImage.getWidth() * plane.getPixelStride(), imageAcquireNextImage.getPlanes()[0].getPixelStride(), byteBuffer, 0, imageAcquireNextImage.getTimestamp());
                    this.f356606t = mJVideoFrame;
                    w0Var.f356646a = imageAcquireNextImage.getWidth();
                    w0Var.f356647b = imageAcquireNextImage.getHeight();
                    w0Var.f356648c = imageAcquireNextImage.getWidth() * plane.getPixelStride();
                    w0Var.f356649d = imageAcquireNextImage.getPlanes()[0].getPixelStride();
                    zj0.p0 p0Var = this.f356595f;
                    if (p0Var != null) {
                        p0Var.d0(mJVideoFrame);
                    }
                    imageAcquireNextImage.close();
                    System.currentTimeMillis();
                    return;
                }
            } finally {
                imageAcquireNextImage.close();
            }
        }
        if (imageAcquireNextImage != null) {
        }
    }

    @Override // ki3.r2
    public void onPause() {
        m2.j("MicroMsg.ProfessionalTemplateCorePlugin", "onPause", null);
        kotlinx.coroutines.l.d(this.f356596g, null, null, new y(this, null), 3, null);
    }

    @Override // ki3.r2
    public void onResume() {
        m2.j("MicroMsg.ProfessionalTemplateCorePlugin", "onResume", null);
        kotlinx.coroutines.l.d(this.f356596g, null, null, new z(this, null), 3, null);
    }

    @Override // ki3.r2
    public void release() {
        m2.j("MicroMsg.ProfessionalTemplateCorePlugin", "release", null);
        ((k8) ((zj0.q0) bv4.n0.c(zj0.q0.class))).getClass();
        g5 g5Var = g5.f299614a;
        g5.f299630q = null;
        kotlinx.coroutines.l.d(this.f356596g, null, null, new b0(this, null), 3, null);
        q2 q2Var = this.A;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f356603q.quitSafely();
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        this.f356600n = configProvider;
        VideoTransPara videoTransParaTa = configProvider.f146462n;
        if (videoTransParaTa == null) {
            videoTransParaTa = mu0.r.Ka().Ta();
        }
        int i16 = videoTransParaTa.f66755f;
        t0 t0Var = this.f356601o;
        t0Var.f356635d = videoTransParaTa.f66760n;
        t0Var.f356634c = videoTransParaTa.f66756g / i16;
        t0Var.f356636e = videoTransParaTa.f66759m * i16;
        m();
        m2.j("MicroMsg.ProfessionalTemplateCorePlugin", "outputInfo:" + this.f356601o, null);
        zi3.j jVar = zi3.j.f445084a;
        ((rd5.t0) rd5.t0.f344539d).p(zi3.i.f445083d);
        this.f356594e.D3(12, new h(this));
        this.f356594e.D3(13, new i(this));
        this.f356594e.E3(new t(this));
    }
}
