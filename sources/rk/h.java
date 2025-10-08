package rk;

import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.tencent.mm.autogen.events.AudioPlayerEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.g0;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import ok.p;
import ok.q;
import x61.x0;

/* loaded from: classes13.dex */
public class h {

    /* renamed from: a */
    public AudioTrack f346689a;

    /* renamed from: h */
    public Thread f346696h;

    /* renamed from: i */
    public qk.b f346697i;

    /* renamed from: j */
    public b f346698j;

    /* renamed from: k */
    public q f346699k;

    /* renamed from: l */
    public k f346700l;

    /* renamed from: t */
    public ok.b f346708t;

    /* renamed from: u */
    public final byte[] f346709u;

    /* renamed from: v */
    public Handler f346710v;

    /* renamed from: w */
    public volatile boolean f346711w;

    /* renamed from: x */
    public int f346712x;

    /* renamed from: y */
    public final Runnable f346713y;

    /* renamed from: z */
    public final ArrayList f346714z;

    /* renamed from: b */
    public final AtomicBoolean f346690b = new AtomicBoolean(false);

    /* renamed from: c */
    public final AtomicBoolean f346691c = new AtomicBoolean(false);

    /* renamed from: d */
    public final AtomicBoolean f346692d = new AtomicBoolean(true);

    /* renamed from: e */
    public final Queue f346693e = new ArrayDeque();

    /* renamed from: f */
    public final Object f346694f = new Object();

    /* renamed from: g */
    public final Object f346695g = new Object();

    /* renamed from: m */
    public volatile HashMap f346701m = new HashMap();

    /* renamed from: n */
    public volatile HashMap f346702n = new HashMap();

    /* renamed from: o */
    public volatile HashMap f346703o = new HashMap();

    /* renamed from: p */
    public volatile HashMap f346704p = new HashMap();

    /* renamed from: q */
    public volatile HashMap f346705q = new HashMap();

    /* renamed from: r */
    public volatile HashMap f346706r = new HashMap();

    /* renamed from: s */
    public final ArrayList f346707s = new ArrayList();

    public h(boolean z16) {
        new HashMap();
        new HashMap();
        new HashMap();
        new HashMap();
        new HashMap();
        new HashMap();
        this.f346709u = new byte[2];
        this.f346711w = false;
        this.f346712x = 0;
        this.f346713y = new d(this);
        this.f346714z = new ArrayList();
        qk.b bVar = new qk.b(this);
        this.f346697i = bVar;
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioMixController", "onInit", null);
        if (bVar.f337709h == null) {
            Thread thread = new Thread(bVar.f337725x, "audio_mix_controller");
            bVar.f337709h = thread;
            thread.start();
        }
        bVar.f337712k.clear();
        qk.c cVar = new qk.c();
        bVar.f337702a = cVar;
        if (cVar.f337726a == null) {
            cVar.f337726a = new qk.h();
        }
        if (this.f346699k == null) {
            this.f346699k = new f(this);
        }
        if (z16) {
            i();
        }
        this.f346710v = new Handler(Looper.myLooper());
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0074 A[Catch: all -> 0x00bd, TRY_LEAVE, TryCatch #2 {, blocks: (B:42:0x0001, B:44:0x0039, B:45:0x0040, B:48:0x0052, B:49:0x005b, B:51:0x005f, B:56:0x0069, B:58:0x0074, B:59:0x0087, B:62:0x0090), top: B:75:0x0001, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(rk.h r13) throws java.lang.IllegalStateException {
        /*
            monitor-enter(r13)
            java.lang.String r0 = "MicroMsg.Mix.AudioMixPlayerImpl"
            java.lang.String r1 = "createAudioTrack"
            int r2 = uk.b.f373543a     // Catch: java.lang.Throwable -> Lbd
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)     // Catch: java.lang.Throwable -> Lbd
            r0 = 12
            r1 = 44100(0xac44, float:6.1797E-41)
            r3 = 2
            int r9 = android.media.AudioTrack.getMinBufferSize(r1, r0, r3)     // Catch: java.lang.Throwable -> Lbd
            int r0 = r9 / 3536
            java.lang.String r0 = "MicroMsg.Mix.AudioMixPlayerImpl"
            java.lang.String r4 = "miniBufferSize:%d, channels:%d, sampleRate:%d"
            r5 = 3
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> Lbd
            java.lang.Integer r6 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> Lbd
            r11 = 0
            r5[r11] = r6     // Catch: java.lang.Throwable -> Lbd
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> Lbd
            r12 = 1
            r5[r12] = r6     // Catch: java.lang.Throwable -> Lbd
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> Lbd
            r5[r3] = r1     // Catch: java.lang.Throwable -> Lbd
            com.tencent.mm.sdk.platformtools.m2.j(r0, r4, r5)     // Catch: java.lang.Throwable -> Lbd
            android.media.AudioTrack r0 = r13.f346689a     // Catch: java.lang.Throwable -> Lbd
            if (r0 != 0) goto L5b
            java.lang.String r0 = "MicroMsg.Mix.AudioMixPlayerImpl"
            java.lang.String r1 = "audioTrack is null, new AudioTrack"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r2)     // Catch: java.lang.Throwable -> Lbd
            android.media.AudioTrack r0 = new android.media.AudioTrack     // Catch: java.lang.IllegalArgumentException -> L51 java.lang.Throwable -> Lbd
            r5 = 3
            r6 = 44100(0xac44, float:6.1797E-41)
            r8 = 2
            r10 = 1
            r7 = 12
            r4 = r0
            r4.<init>(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.IllegalArgumentException -> L51 java.lang.Throwable -> Lbd
            r13.f346689a = r0     // Catch: java.lang.IllegalArgumentException -> L51 java.lang.Throwable -> Lbd
            goto L5b
        L51:
            r0 = move-exception
            java.lang.String r1 = "MicroMsg.Mix.AudioMixPlayerImpl"
            java.lang.String r3 = "AudioTrack create"
            java.lang.Object[] r4 = new java.lang.Object[r11]     // Catch: java.lang.Throwable -> Lbd
            com.tencent.mm.sdk.platformtools.m2.n(r1, r0, r3, r4)     // Catch: java.lang.Throwable -> Lbd
        L5b:
            android.media.AudioTrack r0 = r13.f346689a     // Catch: java.lang.Throwable -> Lbd
            if (r0 == 0) goto L69
            int r0 = r0.getState()     // Catch: java.lang.Throwable -> Lbd
            if (r0 == r12) goto L66
            goto L69
        L66:
            monitor-exit(r13)
            r11 = r12
            goto L9a
        L69:
            java.lang.String r0 = "MicroMsg.Mix.AudioMixPlayerImpl"
            java.lang.String r1 = "audio track not initialized"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r2)     // Catch: java.lang.Throwable -> Lbd
            android.media.AudioTrack r0 = r13.f346689a     // Catch: java.lang.Throwable -> Lbd
            if (r0 == 0) goto L99
            java.lang.String r1 = "MicroMsg.Mix.AudioMixPlayerImpl"
            java.lang.String r3 = "AudioTrack getState"
            java.lang.Object[] r4 = new java.lang.Object[r12]     // Catch: java.lang.Throwable -> Lbd
            int r0 = r0.getState()     // Catch: java.lang.Throwable -> Lbd
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Lbd
            r4[r11] = r0     // Catch: java.lang.Throwable -> Lbd
            com.tencent.mm.sdk.platformtools.m2.e(r1, r3, r4)     // Catch: java.lang.Throwable -> Lbd
            android.media.AudioTrack r0 = r13.f346689a     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> Lbd
            r0.release()     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> Lbd
            r13.f346689a = r2     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> Lbd
            goto L99
        L8f:
            r0 = move-exception
            java.lang.String r1 = "MicroMsg.Mix.AudioMixPlayerImpl"
            java.lang.String r3 = "AudioTrack release"
            java.lang.Object[] r4 = new java.lang.Object[r11]     // Catch: java.lang.Throwable -> Lbd
            com.tencent.mm.sdk.platformtools.m2.n(r1, r0, r3, r4)     // Catch: java.lang.Throwable -> Lbd
        L99:
            monitor-exit(r13)
        L9a:
            if (r11 != 0) goto Lb0
            r13 = 710(0x2c6, float:9.95E-43)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            int r0 = uk.b.f373543a
            java.lang.String r0 = "MicroMsg.Mix.AudioMixPlayerImpl"
            java.lang.String r1 = "onError, errCode:%d"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r13)
            goto Lbc
        Lb0:
            java.lang.String r0 = "MicroMsg.Mix.AudioMixPlayerImpl"
            java.lang.String r1 = "create AudioTrack success"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            android.media.AudioTrack r13 = r13.f346689a
            r13.play()
        Lbc:
            return
        Lbd:
            r0 = move-exception
            monitor-exit(r13)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: rk.h.a(rk.h):void");
    }

    public static void b(h hVar, kk.b bVar) {
        kk.c cVar;
        if (hVar.f346698j != null && hVar.f346711w) {
            if (lk.g.f298509d == null) {
                synchronized (lk.g.class) {
                    if (lk.g.f298509d == null) {
                        lk.g.f298509d = new lk.g();
                    }
                }
            }
            lk.g gVar = lk.g.f298509d;
            synchronized (gVar) {
                if (gVar.f298510a.size() > 0) {
                    cVar = (kk.c) gVar.f298510a.remove(gVar.f298510a.size() - 1);
                } else if (gVar.f298512c >= gVar.f298511b) {
                    Object[] objArr = {Integer.valueOf(gVar.f298512c)};
                    int i16 = uk.b.f373543a;
                    m2.e("MicroMsg.Mix.AudioOutputMixBufferPool", "size >= FIX_SIZE, size:%d", objArr);
                    cVar = null;
                } else {
                    gVar.f298512c++;
                    cVar = new kk.c();
                }
            }
            if (cVar == null) {
                return;
            }
            byte[] bArr = cVar.f290803c;
            if (bArr == null || bArr.length < bVar.f290803c.length) {
                cVar.f290803c = new byte[bVar.f290803c.length];
            }
            byte[] bArr2 = bVar.f290803c;
            System.arraycopy(bArr2, 0, cVar.f290803c, 0, bArr2.length);
            hVar.f346710v.post(new g(hVar, cVar));
        }
    }

    public yt0.b c(String str) {
        if (this.f346701m.containsKey(str)) {
            return (yt0.b) this.f346701m.get(str);
        }
        return null;
    }

    public int d(String str) {
        yt0.b bVar;
        if (!this.f346701m.containsKey(str) || (bVar = (yt0.b) this.f346701m.get(str)) == null) {
            return 0;
        }
        String str2 = bVar.f439315c;
        if (TextUtils.isEmpty(str2)) {
            return 0;
        }
        return (int) lk.j.a().b(str2).f290808d;
    }

    public int e() {
        int i16;
        synchronized (this.f346695g) {
            Set setKeySet = this.f346704p.keySet();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(setKeySet);
            Iterator it = arrayList.iterator();
            i16 = 0;
            while (it.hasNext()) {
                i iVar = (i) this.f346704p.get((String) it.next());
                if (iVar != null && (iVar.a(0) || iVar.a(1) || iVar.a(2))) {
                    i16++;
                }
            }
        }
        return i16;
    }

    public int f(String str) {
        yt0.b bVar;
        int iB;
        p pVar;
        if (!this.f346701m.containsKey(str) || (bVar = (yt0.b) this.f346701m.get(str)) == null) {
            return 0;
        }
        if (bVar.f439338z) {
            iB = (int) this.f346697i.b(str);
        } else {
            ok.c cVar = (ok.c) this.f346708t.f320278b.get(str);
            long currentPosition = -1;
            if (cVar != null && (pVar = cVar.f320285i) != null) {
                currentPosition = pVar.getCurrentPosition();
            }
            iB = (int) currentPosition;
        }
        if (iB != -1) {
            bVar.f439318f = iB;
        } else {
            iB = bVar.f439318f;
        }
        if (iB == -1) {
            return 0;
        }
        int iD = d(str);
        return (iD <= 0 || iB <= iD) ? iB : iD;
    }

    public int g() {
        int i16;
        synchronized (this.f346695g) {
            Set setKeySet = this.f346704p.keySet();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(setKeySet);
            Iterator it = arrayList.iterator();
            i16 = 0;
            while (it.hasNext()) {
                i iVar = (i) this.f346704p.get((String) it.next());
                if (iVar != null && (iVar.a(0) || iVar.a(1))) {
                    i16++;
                }
            }
        }
        return i16;
    }

    public int h(String str) {
        i iVar;
        Object obj;
        if (!this.f346704p.containsKey(str) || (iVar = (i) this.f346704p.get(str)) == null) {
            return -1;
        }
        synchronized (iVar) {
            obj = iVar.f346715a;
        }
        return ((Integer) obj).intValue();
    }

    public void i() {
        AtomicBoolean atomicBoolean = this.f346690b;
        if (atomicBoolean.get()) {
            return;
        }
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioMixPlayerImpl", "initThread", null);
        atomicBoolean.set(true);
        this.f346692d.set(false);
        this.f346691c.set(false);
        n();
    }

    public boolean j(String str) {
        if (this.f346704p.containsKey(str)) {
            i iVar = (i) this.f346704p.get(str);
            if (iVar != null && iVar.a(0) && !this.f346697i.f337705d.get()) {
                return true;
            }
            if (!this.f346697i.f337705d.get() && !this.f346697i.d(str) && this.f346708t.b(str)) {
                return true;
            }
        }
        return false;
    }

    public void k(kk.b bVar) {
        boolean z16;
        Iterator it = bVar.f290804d.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            synchronized (this.f346695g) {
                if (!TextUtils.isEmpty(str) && (!this.f346706r.containsKey(str) || !((Boolean) this.f346706r.get(str)).booleanValue())) {
                    if (this.f346706r.containsKey(str)) {
                        this.f346706r.put(str, Boolean.TRUE);
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    if (z16) {
                        this.f346710v.post(new e(this, str));
                    }
                }
            }
        }
    }

    public void l(int i16, String str) {
        ok.d dVar;
        WeakReference weakReference = (WeakReference) this.f346697i.f337714m.get(str);
        m(i16, str, (weakReference == null || weakReference.get() == null || (dVar = (ok.d) weakReference.get()) == null) ? "" : dVar.f320292g);
    }

    public void m(int i16, String str, String str2) {
        yt0.b bVar = (yt0.b) this.f346701m.get(str);
        if (bVar == null) {
            return;
        }
        AudioPlayerEvent audioPlayerEvent = new AudioPlayerEvent();
        g0 g0Var = audioPlayerEvent.f51336g;
        g0Var.f212879c = str;
        g0Var.f212877a = i16;
        g0Var.f212881e = bVar.f439326n;
        if (TextUtils.isEmpty(str2)) {
            str2 = bVar.f439314b;
        }
        g0 g0Var2 = audioPlayerEvent.f51336g;
        g0Var2.f212884h = str2;
        g0Var2.f212880d = AudioPlayerEvent.f(i16);
        q qVar = this.f346699k;
        if (qVar != null) {
            ((f) qVar).a(audioPlayerEvent);
        }
    }

    public final void n() {
        synchronized (this) {
            if (this.f346696h == null) {
                Thread thread = new Thread(this.f346713y, "audio_mix_player");
                this.f346696h = thread;
                thread.start();
                Object[] objArr = {Long.valueOf(this.f346696h.getId())};
                int i16 = uk.b.f373543a;
                m2.j("MicroMsg.Mix.AudioMixPlayerImpl", "start playback thread id:%d", objArr);
            }
        }
    }

    public void o(float f16, float f17) {
        try {
            AudioTrack audioTrack = this.f346689a;
            if (audioTrack != null) {
                audioTrack.setStereoVolume(f16, f17);
            }
        } catch (Exception e16) {
            int i16 = uk.b.f373543a;
            m2.n("MicroMsg.Mix.AudioMixPlayerImpl", e16, x0.NAME, new Object[0]);
        }
    }

    public void p() {
        synchronized (this.f346694f) {
            int i16 = uk.b.f373543a;
            m2.j("MicroMsg.Mix.AudioMixPlayerImpl", "sync notify", null);
            try {
                this.f346694f.notifyAll();
            } catch (Exception e16) {
                m2.n("MicroMsg.Mix.AudioMixPlayerImpl", e16, "syncNotify", new Object[0]);
            }
        }
    }
}
