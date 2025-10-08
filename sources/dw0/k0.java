package dw0;

import android.content.Context;
import android.media.AudioTrack;
import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.InputStream;
import java.util.concurrent.ExecutionException;

/* loaded from: classes13.dex */
public class k0 implements wk.h {

    /* renamed from: a, reason: collision with root package name */
    public AudioTrack f216641a;

    /* renamed from: b, reason: collision with root package name */
    public String f216642b;

    /* renamed from: c, reason: collision with root package name */
    public wk.e f216643c;

    /* renamed from: d, reason: collision with root package name */
    public wk.f f216644d;

    /* renamed from: e, reason: collision with root package name */
    public volatile int f216645e;

    /* renamed from: f, reason: collision with root package name */
    public int f216646f;

    /* renamed from: g, reason: collision with root package name */
    public de5.c f216647g;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.qqpinyin.voicerecoapi.a f216648h;

    /* renamed from: i, reason: collision with root package name */
    public MediaPlayer.OnCompletionListener f216649i;

    /* renamed from: j, reason: collision with root package name */
    public MediaPlayer.OnErrorListener f216650j;

    /* renamed from: k, reason: collision with root package name */
    public int f216651k;

    /* renamed from: l, reason: collision with root package name */
    public final eo.e f216652l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f216653m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f216654n;

    /* renamed from: o, reason: collision with root package name */
    public final byte[] f216655o;

    /* renamed from: p, reason: collision with root package name */
    public int f216656p;

    /* renamed from: q, reason: collision with root package name */
    public InputStream f216657q;

    /* renamed from: r, reason: collision with root package name */
    public int f216658r;

    public k0() {
        this.f216642b = "";
        this.f216643c = null;
        this.f216644d = null;
        this.f216645e = 0;
        this.f216646f = 2;
        this.f216648h = null;
        this.f216653m = false;
        this.f216654n = true;
        this.f216655o = new byte[2000];
        this.f216656p = 0;
        this.f216657q = null;
        this.f216658r = 314;
        jt.e1.a();
        this.f216649i = new h0(this);
        this.f216650j = new i0(this);
        com.tencent.qqpinyin.voicerecoapi.a aVar = new com.tencent.qqpinyin.voicerecoapi.a();
        this.f216648h = aVar;
        int iB = aVar.b();
        if (iB != 0) {
            m2.e("speex", "res: " + iB, null);
        }
    }

    public static void j(k0 k0Var) {
        de5.c cVar = k0Var.f216647g;
        if (cVar == null || cVar.h() == Thread.currentThread()) {
            return;
        }
        try {
            k0Var.f216647g.get();
        } catch (ExecutionException e16) {
            m2.e("MicroMsg.SpeexPlayer", "ExecutionException:%s", e16.toString());
        }
        k0Var.f216647g = null;
    }

    @Override // wk.h
    public void a(wk.f fVar) {
        this.f216644d = fVar;
    }

    @Override // wk.h
    public void b(wk.e eVar) {
        this.f216643c = eVar;
    }

    @Override // wk.h
    public double c() {
        return 0.0d;
    }

    @Override // wk.h
    public boolean d(String str, boolean z16, int i16) {
        return l(str, z16, i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    @Override // wk.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(boolean r13) throws java.lang.IllegalStateException {
        /*
            r12 = this;
            r0 = 1
            r12.f216653m = r0
            r1 = 2
            r12.f216646f = r1
            r2 = 16000(0x3e80, float:2.2421E-41)
            int r1 = android.media.AudioTrack.getMinBufferSize(r2, r1, r1)
            r12.f216651k = r1
            android.media.AudioTrack r1 = r12.f216641a
            java.lang.String r2 = "MicroMsg.SpeexPlayer"
            if (r1 == 0) goto L2e
            r3 = 0
            r1.stop()     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L20
            android.media.AudioTrack r1 = r12.f216641a     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L20
            r1.release()     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L20
            goto L28
        L1e:
            r13 = move-exception
            goto L2b
        L20:
            r1 = move-exception
            java.lang.String r1 = r1.getMessage()     // Catch: java.lang.Throwable -> L1e
            com.tencent.mm.sdk.platformtools.m2.e(r2, r1, r3)     // Catch: java.lang.Throwable -> L1e
        L28:
            r12.f216641a = r3
            goto L2e
        L2b:
            r12.f216641a = r3
            throw r13
        L2e:
            r1 = 3
            r3 = 0
            if (r13 == 0) goto L34
            r13 = r1
            goto L35
        L34:
            r13 = r3
        L35:
            vn.c r4 = vn.v1.f384935c
            boolean r5 = r4.f384701a
            if (r5 == 0) goto L44
            r4.c()
            int r4 = r4.f384715h
            if (r4 != r0) goto L44
            r6 = r1
            goto L45
        L44:
            r6 = r13
        L45:
            sn.e r13 = new sn.e
            r7 = 16000(0x3e80, float:2.2421E-41)
            int r8 = r12.f216646f
            r9 = 2
            int r0 = r12.f216651k
            int r10 = r0 * 8
            r11 = 1
            r5 = r13
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r12.f216641a = r13
            r13.play()     // Catch: java.lang.Exception -> L5b
            goto L69
        L5b:
            r13 = move-exception
            java.lang.String r13 = r13.getMessage()
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            java.lang.String r0 = "audioTrack error:%s"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r13)
        L69:
            r12.f216653m = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: dw0.k0.e(boolean):void");
    }

    @Override // wk.h
    public boolean f(boolean z16) {
        if (this.f216645e != 1) {
            return false;
        }
        this.f216645e = 2;
        synchronized ("") {
            try {
                try {
                    System.currentTimeMillis();
                    "".wait();
                    System.currentTimeMillis();
                } catch (Exception e16) {
                    boolean z17 = x8.f182599a;
                    m2.e("MicroMsg.SpeexPlayer", "exception:%s", c4.c(e16));
                    eo.e eVar = this.f216652l;
                    if (eVar != null && z16 && this.f216654n) {
                        eVar.a();
                    }
                    return false;
                }
            } finally {
                eo.e eVar2 = this.f216652l;
                if (eVar2 != null && z16 && this.f216654n) {
                    eVar2.a();
                }
            }
        }
        return true;
    }

    @Override // wk.h
    public boolean g(float f16) {
        return false;
    }

    @Override // wk.h
    public int getStatus() {
        return this.f216645e;
    }

    @Override // wk.h
    public void h(boolean z16) {
        this.f216654n = z16;
    }

    @Override // wk.h
    public void i(wk.g gVar) {
        m2.e("MicroMsg.SpeexPlayer", "seek not support", null);
    }

    @Override // wk.h
    public boolean isPlaying() {
        return this.f216645e == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k(boolean r8, int r9) throws java.lang.IllegalStateException {
        /*
            r7 = this;
            java.lang.String r9 = "MicroMsg.SpeexPlayer"
            java.lang.String r0 = r7.f216642b
            boolean r0 = com.tencent.mm.vfs.w6.k(r0)
            if (r0 != 0) goto Lb
            return
        Lb:
            r0 = 3
            if (r8 == 0) goto L10
            r8 = r0
            goto L11
        L10:
            r8 = 0
        L11:
            mf1.h r1 = nf1.f.aa()     // Catch: java.lang.Exception -> L8f
            boolean r1 = r1.k()     // Catch: java.lang.Exception -> L8f
            if (r1 != 0) goto L23
            pf1.c r1 = pf1.c.f326869a     // Catch: java.lang.Exception -> L8f
            boolean r1 = r1.b()     // Catch: java.lang.Exception -> L8f
            if (r1 == 0) goto L24
        L23:
            r8 = r0
        L24:
            vn.c r1 = vn.v1.f384935c     // Catch: java.lang.Exception -> L8f
            boolean r2 = r1.f384701a     // Catch: java.lang.Exception -> L8f
            if (r2 == 0) goto L34
            r1.c()     // Catch: java.lang.Exception -> L8f
            int r1 = r1.f384715h     // Catch: java.lang.Exception -> L8f
            r2 = 1
            if (r1 != r2) goto L34
            r1 = r0
            goto L35
        L34:
            r1 = r8
        L35:
            int r8 = r7.f216646f     // Catch: java.lang.Exception -> L8f
            r0 = 2
            r2 = 16000(0x3e80, float:2.2421E-41)
            int r8 = android.media.AudioTrack.getMinBufferSize(r2, r8, r0)     // Catch: java.lang.Exception -> L8f
            r7.f216651k = r8     // Catch: java.lang.Exception -> L8f
            r7.m()     // Catch: java.lang.Exception -> L8f
            sn.e r8 = new sn.e     // Catch: java.lang.Exception -> L8f
            r2 = 16000(0x3e80, float:2.2421E-41)
            int r3 = r7.f216646f     // Catch: java.lang.Exception -> L8f
            r4 = 2
            int r0 = r7.f216651k     // Catch: java.lang.Exception -> L8f
            int r5 = r0 * 8
            r6 = 1
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L8f
            r7.f216641a = r8     // Catch: java.lang.Exception -> L8f
            r8 = 640(0x280, float:8.97E-43)
            r7.f216658r = r8     // Catch: java.lang.Exception -> L8f
            eo.e r8 = r7.f216652l     // Catch: java.lang.Exception -> L8f
            if (r8 == 0) goto L64
            boolean r0 = r7.f216654n     // Catch: java.lang.Exception -> L8f
            if (r0 == 0) goto L64
            r8.b()     // Catch: java.lang.Exception -> L8f
        L64:
            android.media.AudioTrack r8 = r7.f216641a     // Catch: java.lang.Exception -> L8f
            if (r8 == 0) goto Lc3
            r8.play()     // Catch: java.lang.Exception -> L80
            dw0.j0 r8 = new dw0.j0     // Catch: java.lang.Exception -> L8f
            r8.<init>(r7)     // Catch: java.lang.Exception -> L8f
            rd5.u0 r0 = rd5.t0.f344539d     // Catch: java.lang.Exception -> L8f
            rd5.t0 r0 = (rd5.t0) r0     // Catch: java.lang.Exception -> L8f
            r0.getClass()     // Catch: java.lang.Exception -> L8f
            r1 = 0
            de5.c r8 = r0.j(r8, r1)     // Catch: java.lang.Exception -> L8f
            r7.f216647g = r8     // Catch: java.lang.Exception -> L8f
            goto Lc3
        L80:
            r8 = move-exception
            java.lang.String r8 = r8.getMessage()     // Catch: java.lang.Exception -> L8f
            java.lang.Object[] r8 = new java.lang.Object[]{r8}     // Catch: java.lang.Exception -> L8f
            java.lang.String r0 = "audioTrack error:%s"
            com.tencent.mm.sdk.platformtools.m2.e(r9, r0, r8)     // Catch: java.lang.Exception -> L8f
            goto Lc3
        L8f:
            r8 = move-exception
            eo.e r0 = r7.f216652l
            if (r0 == 0) goto L9b
            boolean r1 = r7.f216654n
            if (r1 == 0) goto L9b
            r0.a()
        L9b:
            r7.m()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "playImp : fail, exception = "
            r0.<init>(r1)
            java.lang.String r1 = r8.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 0
            com.tencent.mm.sdk.platformtools.m2.e(r9, r0, r1)
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.f182599a
            java.lang.String r8 = com.tencent.mm.sdk.platformtools.c4.c(r8)
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            java.lang.String r0 = "exception:%s"
            com.tencent.mm.sdk.platformtools.m2.e(r9, r0, r8)
        Lc3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: dw0.k0.k(boolean, int):void");
    }

    public final boolean l(String str, boolean z16, int i16) {
        if (this.f216645e != 0) {
            m2.e("MicroMsg.SpeexPlayer", "startPlay error status:" + this.f216645e, null);
            return false;
        }
        m2.j("MicroMsg.SpeexPlayer", "startPlay", null);
        this.f216645e = 1;
        this.f216642b = str;
        try {
            k(z16, i16);
        } catch (Exception e16) {
            try {
                k(true, i16);
            } catch (Exception unused) {
                m2.e("MicroMsg.SpeexPlayer", "startPlay File[" + this.f216642b + "] failed", null);
                boolean z17 = x8.f182599a;
                m2.e("MicroMsg.SpeexPlayer", "exception:%s", c4.c(e16));
                this.f216645e = -1;
                return false;
            }
        }
        return true;
    }

    public final void m() {
        AudioTrack audioTrack = this.f216641a;
        if (audioTrack != null) {
            audioTrack.stop();
            this.f216641a.release();
            this.f216641a = null;
        }
    }

    @Override // wk.h
    public boolean resume() {
        if (this.f216645e != 2) {
            return false;
        }
        this.f216645e = 1;
        synchronized ("") {
            try {
                try {
                    "".notify();
                } finally {
                    eo.e eVar = this.f216652l;
                    if (eVar != null && this.f216654n) {
                        eVar.b();
                    }
                }
            } catch (Exception e16) {
                boolean z16 = x8.f182599a;
                m2.e("MicroMsg.SpeexPlayer", "exception:%s", c4.c(e16));
                eo.e eVar2 = this.f216652l;
                if (eVar2 != null && this.f216654n) {
                    eVar2.b();
                }
                return false;
            }
        }
        return true;
    }

    @Override // wk.h
    public boolean seek(long j16) {
        m2.e("MicroMsg.SpeexPlayer", "seek not support", null);
        return false;
    }

    @Override // wk.h
    public void setMute(boolean z16) {
        if (!js4.d.b() || !js4.d.g()) {
            m2.j("MicroMsg.SpeexPlayer", "is not mute mode, don't set mute!!", null);
            return;
        }
        AudioTrack audioTrack = this.f216641a;
        if (audioTrack == null) {
            return;
        }
        audioTrack.setVolume(z16 ? 0.0f : 1.0f);
    }

    @Override // wk.h
    public boolean stop() {
        m2.e("MicroMsg.SpeexPlayer", "stop  status:" + this.f216645e, null);
        if (this.f216645e != 1 && this.f216645e != 2) {
            m2.e("MicroMsg.SpeexPlayer", "stop  error status:" + this.f216645e, null);
            try {
                synchronized ("") {
                    "".notify();
                }
                synchronized ("") {
                    "".notify();
                }
            } catch (Exception unused) {
            }
            this.f216645e = 3;
            return false;
        }
        this.f216645e = 3;
        synchronized ("") {
            try {
                try {
                    "".notify();
                } finally {
                    eo.e eVar = this.f216652l;
                    if (eVar != null && this.f216654n) {
                        eVar.a();
                    }
                }
            } catch (Exception e16) {
                boolean z16 = x8.f182599a;
                m2.e("MicroMsg.SpeexPlayer", "exception:%s", c4.c(e16));
                m();
                eo.e eVar2 = this.f216652l;
                if (eVar2 != null && this.f216654n) {
                    eVar2.a();
                }
                return false;
            }
        }
        return true;
    }

    public k0(Context context) {
        this();
        this.f216652l = new eo.e(context);
    }
}
