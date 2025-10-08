package wi3;

import android.opengl.EGLContext;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.c0;
import iw1.e0;
import kn0.s;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.q2;
import oh5.f0;
import th5.n;

/* loaded from: classes13.dex */
public final class l extends cm0.c {

    /* renamed from: m, reason: collision with root package name */
    public final boolean f392249m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f392250n;

    /* renamed from: o, reason: collision with root package name */
    public s f392251o;

    /* renamed from: p, reason: collision with root package name */
    public RecordConfigProvider f392252p;

    /* renamed from: q, reason: collision with root package name */
    public EGLContext f392253q;

    /* renamed from: r, reason: collision with root package name */
    public int f392254r;

    /* renamed from: s, reason: collision with root package name */
    public int f392255s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f392256t;

    /* renamed from: u, reason: collision with root package name */
    public final long f392257u;

    /* renamed from: v, reason: collision with root package name */
    public long f392258v;

    /* renamed from: w, reason: collision with root package name */
    public q2 f392259w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        super(false, 1, null);
        z16 = (i16 & 1) != 0 ? false : z16;
        this.f392249m = z16;
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_camerakit_record_glfence, false);
        this.f392250n = zNa;
        this.f392257u = 1500L;
        m2.j("MicroMsg.CameraKitRecorder", "enableGlFence:" + zNa, null);
    }

    public static final void d(l lVar) {
        s sVar;
        String strD;
        Bundle bundle;
        VideoTransPara videoTransPara;
        if (lVar.f392252p == null || lVar.f392253q == null) {
            return;
        }
        m2.j("MicroMsg.CameraKitRecorder", "create recorder", null);
        s sVar2 = lVar.f392251o;
        if (sVar2 != null) {
            sVar2.cancel();
        }
        RecordConfigProvider recordConfigProvider = lVar.f392252p;
        VideoTransPara videoTransPara2 = (VideoTransPara) ((recordConfigProvider == null || (videoTransPara = recordConfigProvider.f146462n) == null) ? null : videoTransPara.clone());
        if (videoTransPara2 == null) {
            return;
        }
        int i16 = videoTransPara2.f66756g;
        RecordConfigProvider recordConfigProvider2 = lVar.f392252p;
        int i17 = 2;
        if (recordConfigProvider2 != null && (bundle = recordConfigProvider2.M) != null) {
            i17 = bundle.getInt("key_record_bitrate_ratio", 2);
        }
        videoTransPara2.f66756g = i16 * i17;
        s sVar3 = new s(videoTransPara2, new a(), lVar.f392253q, -1);
        lVar.f392251o = sVar3;
        sVar3.G = lVar.f392256t;
        sVar3.k(0);
        s sVar4 = lVar.f392251o;
        if (sVar4 != null) {
            if (lVar.f392249m) {
                strD = kk3.h.d(kk3.h.f290933a, null, null, 3, null);
            } else {
                RecordConfigProvider recordConfigProvider3 = lVar.f392252p;
                strD = recordConfigProvider3 != null ? recordConfigProvider3.A : null;
            }
            sVar4.f291692c = strD;
        }
        if (kk3.h.f290933a.f() || (sVar = lVar.f392251o) == null) {
            return;
        }
        RecordConfigProvider recordConfigProvider4 = lVar.f392252p;
        sVar.f291709t = recordConfigProvider4 != null ? recordConfigProvider4.C : null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ql0.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof wi3.b
            if (r0 == 0) goto L13
            r0 = r7
            wi3.b r0 = (wi3.b) r0
            int r1 = r0.f392224g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f392224g = r1
            goto L18
        L13:
            wi3.b r0 = new wi3.b
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f392222e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f392224g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            java.lang.Object r0 = r0.f392221d
            wi3.l r0 = (wi3.l) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L59
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L35:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.String r7 = "MicroMsg.CameraKitRecorder"
            java.lang.String r2 = "create"
            r5 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r7, r2, r5)
            r0.f392221d = r6
            r0.f392224g = r4
            boolean r7 = r6.f25042d
            if (r7 == 0) goto L55
            android.opengl.EGLContext r7 = android.opengl.EGL14.eglGetCurrentContext()
            cm0.a r0 = new cm0.a
            r0.<init>(r6, r7)
            r7 = 0
            r6.c(r7, r0)
        L55:
            if (r3 != r1) goto L58
            return r1
        L58:
            r0 = r6
        L59:
            android.opengl.EGLContext r7 = android.opengl.EGL14.eglGetCurrentContext()
            r0.f392253q = r7
            wi3.c r7 = new wi3.c
            r7.<init>(r0)
            kotlinx.coroutines.q2 r7 = r0.c(r4, r7)
            r0.f392259w = r7
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: wi3.l.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void e(RecordConfigProvider configProvider, boolean z16) {
        o.g(configProvider, "configProvider");
        this.f392252p = configProvider;
        this.f392259w = c(true, new f(z16, this));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ql0.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object f(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof wi3.d
            if (r0 == 0) goto L13
            r0 = r7
            wi3.d r0 = (wi3.d) r0
            int r1 = r0.f392229g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f392229g = r1
            goto L18
        L13:
            wi3.d r0 = new wi3.d
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f392227e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f392229g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            java.lang.Object r0 = r0.f392226d
            wi3.l r0 = (wi3.l) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L56
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L36:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.String r7 = "MicroMsg.CameraKitRecorder"
            java.lang.String r2 = "release"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r2, r5)
            r0.f392226d = r6
            r0.f392229g = r4
            kotlinx.coroutines.x0 r7 = r6.f25045g
            if (r7 == 0) goto L4b
            kotlinx.coroutines.y0.c(r7, r5)
        L4b:
            android.os.HandlerThread r7 = r6.f25044f
            if (r7 == 0) goto L52
            r7.quitSafely()
        L52:
            if (r3 != r1) goto L55
            return r1
        L55:
            r0 = r6
        L56:
            r0.f392253q = r5
            r7 = 0
            r0.f392254r = r7
            r0.f392255s = r7
            kn0.s r7 = r0.f392251o
            if (r7 == 0) goto L64
            r7.cancel()
        L64:
            kn0.s r7 = r0.f392251o
            if (r7 == 0) goto L6b
            r7.clear()
        L6b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: wi3.l.f(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // ql0.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object g(lm0.c r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wi3.l.g(lm0.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void h() {
        m2.j("MicroMsg.CameraKitRecorder", "reset", null);
        boolean z16 = false;
        this.f392254r = 0;
        this.f392255s = 0;
        s sVar = this.f392251o;
        if (sVar != null && sVar.f291715z) {
            z16 = true;
        }
        if (z16) {
            if (sVar != null) {
                sVar.cancel();
            }
            s sVar2 = this.f392251o;
            if (sVar2 != null) {
                sVar2.clear();
            }
            this.f392251o = null;
            synchronized (this.f25047i) {
                this.f25043e.clear();
            }
            this.f392259w = c(true, new h(this));
        }
    }

    public final void i(boolean z16) {
        m2.j("MicroMsg.CameraKitRecorder", "setMute " + z16, null);
        this.f392256t = z16;
        s sVar = this.f392251o;
        if (sVar != null) {
            sVar.G = z16;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object j(int r9, boolean r10, kotlin.coroutines.Continuation r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof wi3.i
            if (r0 == 0) goto L13
            r0 = r11
            wi3.i r0 = (wi3.i) r0
            int r1 = r0.f392244i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f392244i = r1
            goto L18
        L13:
            wi3.i r0 = new wi3.i
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.f392242g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f392244i
            r3 = 0
            java.lang.String r4 = "MicroMsg.CameraKitRecorder"
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L3e
            if (r2 != r6) goto L36
            boolean r9 = r0.f392241f
            int r10 = r0.f392240e
            java.lang.Object r0 = r0.f392239d
            wi3.l r0 = (wi3.l) r0
            kotlin.ResultKt.throwOnFailure(r11)
            r7 = r10
            r10 = r9
            r9 = r7
            goto L6c
        L36:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3e:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlinx.coroutines.q2 r11 = r8.f392259w
            if (r11 == 0) goto L4d
            boolean r11 = r11.a()
            if (r11 != r6) goto L4d
            r11 = r6
            goto L4e
        L4d:
            r11 = r5
        L4e:
            if (r11 == 0) goto L6b
            java.lang.String r11 = "startRecord >> but initRecorderJob is no finish, go to join it"
            com.tencent.mm.sdk.platformtools.m2.s(r4, r11, r3)
            kotlinx.coroutines.q2 r11 = r8.f392259w
            if (r11 == 0) goto L6b
            r0.f392239d = r8
            r0.f392240e = r9
            r0.f392241f = r10
            r0.f392244i = r6
            kotlinx.coroutines.b3 r11 = (kotlinx.coroutines.b3) r11
            java.lang.Object r11 = r11.S(r0)
            if (r11 != r1) goto L6b
            return r1
        L6b:
            r0 = r8
        L6c:
            long r1 = java.lang.System.currentTimeMillis()
            r0.f392258v = r1
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r1 = "startRecord >> "
            r11.<init>(r1)
            r11.append(r9)
            java.lang.String r1 = ", "
            r11.append(r1)
            r11.append(r10)
            r11.append(r1)
            long r1 = r0.f392258v
            r11.append(r1)
            java.lang.String r11 = r11.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r11, r3)
            kn0.s r11 = r0.f392251o
            if (r11 == 0) goto L9f
            int r9 = r11.y(r5, r10, r9)
            vh5.b.b(r9)
        L9f:
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: wi3.l.j(int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object k(boolean z16, Continuation continuation) {
        f0 f0Var;
        s sVar;
        n nVar = new n(uh5.f.b(continuation));
        m2.j("MicroMsg.CameraKitRecorder", "stopRecord >> startTime >> " + this.f392258v, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = this.f392258v;
        if (jCurrentTimeMillis - j16 <= this.f392257u || j16 == 0) {
            this.f392258v = 0L;
            h();
            Result.Companion companion = Result.INSTANCE;
            nVar.resumeWith(Result.m311constructorimpl(new oh5.l(new Integer(-4), null)));
        } else {
            this.f392258v = 0L;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (z16 && (sVar = this.f392251o) != null) {
                sVar.D = new j(nVar);
            }
            s sVar2 = this.f392251o;
            if (sVar2 != null) {
                sVar2.g(new k(this, jCurrentTimeMillis2, nVar));
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                Result.Companion companion2 = Result.INSTANCE;
                nVar.resumeWith(Result.m311constructorimpl(new oh5.l(new Integer(-1), null)));
            }
        }
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }
}
