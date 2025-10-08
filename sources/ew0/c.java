package ew0;

import android.media.AudioTrack;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import ho4.j0;
import ho4.k0;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import oh5.f0;

/* loaded from: classes13.dex */
public final class c implements f {

    /* renamed from: a, reason: collision with root package name */
    public final di5.a f224301a;

    /* renamed from: b, reason: collision with root package name */
    public AudioTrack f224302b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f224303c;

    /* renamed from: d, reason: collision with root package name */
    public int f224304d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f224305e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f224306f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f224307g;

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f224308h;

    /* renamed from: i, reason: collision with root package name */
    public int f224309i;

    /* renamed from: j, reason: collision with root package name */
    public j0 f224310j;

    /* renamed from: k, reason: collision with root package name */
    public final a f224311k;

    public c(boolean z16, di5.a onPlayInterrupt) {
        o.g(onPlayInterrupt, "onPlayInterrupt");
        this.f224301a = onPlayInterrupt;
        this.f224303c = z16;
        this.f224304d = 16000;
        this.f224306f = new Object();
        this.f224307g = new Object();
        this.f224311k = new a(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005e A[Catch: all -> 0x0064, TRY_LEAVE, TryCatch #0 {, blocks: (B:10:0x0043, B:12:0x004e, B:17:0x005a, B:18:0x005e), top: B:24:0x0043 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void d(ew0.c r2, boolean r3, int r4, int r5, java.lang.Object r6) {
        /*
            r6 = r5 & 1
            if (r6 == 0) goto L6
            boolean r3 = r2.f224303c
        L6:
            r5 = r5 & 2
            if (r5 == 0) goto Lc
            int r4 = r2.f224304d
        Lc:
            r2.getClass()
            java.lang.String r5 = "MicroMsg.MSP.AudioTrackAudioPlayer"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "setPlayParams "
            r6.<init>(r0)
            r6.append(r3)
            java.lang.String r0 = ", sampleRate: "
            r6.append(r0)
            r6.append(r4)
            java.lang.String r0 = "; curPR: "
            r6.append(r0)
            boolean r0 = r2.f224303c
            r6.append(r0)
            java.lang.String r0 = ", curSR: "
            r6.append(r0)
            int r0 = r2.f224304d
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            r0 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r5, r6, r0)
            java.lang.Object r5 = r2.f224306f
            monitor-enter(r5)
            java.lang.String r6 = "MicroMsg.MSP.AudioTrackAudioPlayer"
            java.lang.String r1 = "real do"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r1, r0)     // Catch: java.lang.Throwable -> L64
            android.media.AudioTrack r6 = r2.f224302b     // Catch: java.lang.Throwable -> L64
            if (r6 == 0) goto L5e
            int r6 = r6.getPlayState()     // Catch: java.lang.Throwable -> L64
            r0 = 3
            if (r6 != r0) goto L57
            r6 = 1
            goto L58
        L57:
            r6 = 0
        L58:
            if (r6 == 0) goto L5e
            r2.b(r3, r4)     // Catch: java.lang.Throwable -> L64
            goto L62
        L5e:
            r2.f224303c = r3     // Catch: java.lang.Throwable -> L64
            r2.f224304d = r4     // Catch: java.lang.Throwable -> L64
        L62:
            monitor-exit(r5)
            return
        L64:
            r2 = move-exception
            monitor-exit(r5)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ew0.c.d(ew0.c, boolean, int, int, java.lang.Object):void");
    }

    public final void a(boolean z16) {
        m2.j("MicroMsg.MSP.AudioTrackAudioPlayer", "pausePlay " + z16 + ", curState " + this.f224308h, null);
        if (z16) {
            synchronized (this.f224307g) {
                this.f224308h = true;
            }
        } else {
            synchronized (this.f224307g) {
                this.f224308h = false;
                this.f224307g.notifyAll();
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:65|12|(1:14)|15|(2:(1:21)(1:20)|(3:23|(1:27)|(8:63|30|(1:32)|33|37|(1:39)|40|58)))|66|42|(1:44)(1:45)|46|50|(1:52)|53|(1:55)(1:56)|57|58) */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00dc, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00dd, code lost:
    
        r9 = kotlin.Result.INSTANCE;
        kotlin.Result.m311constructorimpl(kotlin.ResultKt.createFailure(r8));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(boolean r8, int r9) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ew0.c.b(boolean, int):void");
    }

    public final void c(boolean z16) {
        Object objM311constructorimpl;
        m2.o("MicroMsg.MSP.AudioTrackAudioPlayer", "release audioTrack forceStop: " + z16 + ' ' + this.f224302b, new Object[0]);
        a(false);
        synchronized (this.f224306f) {
            this.f224305e = false;
            AudioTrack audioTrack = this.f224302b;
            if (audioTrack == null) {
                this.f224302b = null;
                this.f224309i = 0;
            } else {
                if (z16) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        audioTrack.pause();
                        audioTrack.flush();
                        audioTrack.release();
                        j0 j0Var = this.f224310j;
                        if (j0Var != null) {
                            bv4.m mVarC = n0.c(k0.class);
                            o.f(mVarC, "getService(...)");
                            ((k0) mVarC).nh(j0Var);
                        }
                        this.f224310j = null;
                        objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
                    } catch (Throwable th6) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
                    }
                    Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
                    if (thM314exceptionOrNullimpl != null) {
                        m2.e("MicroMsg.MSP.AudioTrackAudioPlayer", "stop audio track error", thM314exceptionOrNullimpl);
                    }
                    Result.m310boximpl(objM311constructorimpl);
                } else {
                    audioTrack.setNotificationMarkerPosition(this.f224309i / 2);
                    audioTrack.setPlaybackPositionUpdateListener(new b(this));
                }
                this.f224302b = null;
                this.f224309i = 0;
            }
        }
    }

    public boolean e(m rawAudioInfo) {
        o.g(rawAudioInfo, "rawAudioInfo");
        synchronized (this.f224307g) {
            if (this.f224308h) {
                this.f224307g.wait();
            }
        }
        synchronized (this.f224306f) {
            if (this.f224302b != null && this.f224305e) {
                if (rawAudioInfo.f224342d != this.f224304d) {
                    m2.j("MicroMsg.MSP.AudioTrackAudioPlayer", "sample rate not match, new is " + rawAudioInfo.f224342d, null);
                    b(this.f224303c, rawAudioInfo.f224342d);
                }
                rawAudioInfo.f224341c.rewind();
                AudioTrack audioTrack = this.f224302b;
                if (audioTrack != null) {
                    audioTrack.write(rawAudioInfo.f224341c.array(), 0, rawAudioInfo.f224341c.limit());
                }
                this.f224309i += rawAudioInfo.f224341c.limit();
                return true;
            }
            m2.s("MicroMsg.MSP.AudioTrackAudioPlayer", "write error canWrite: " + this.f224305e + ' ' + this.f224302b, null);
            return false;
        }
    }
}
