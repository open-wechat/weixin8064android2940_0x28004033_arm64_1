package ok;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes13.dex */
public abstract class d implements p, rk.j {

    /* renamed from: a, reason: collision with root package name */
    public volatile rk.h f320286a;

    /* renamed from: b, reason: collision with root package name */
    public volatile tk.c f320287b;

    /* renamed from: c, reason: collision with root package name */
    public volatile yt0.b f320288c;

    /* renamed from: d, reason: collision with root package name */
    public volatile String f320289d;

    /* renamed from: e, reason: collision with root package name */
    public nk.k f320290e;

    /* renamed from: f, reason: collision with root package name */
    public volatile String f320291f;

    /* renamed from: g, reason: collision with root package name */
    public volatile String f320292g;

    /* renamed from: q, reason: collision with root package name */
    public int f320302q;

    /* renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f320293h = new AtomicBoolean(false);

    /* renamed from: i, reason: collision with root package name */
    public final AtomicInteger f320294i = new AtomicInteger(0);

    /* renamed from: j, reason: collision with root package name */
    public final AtomicBoolean f320295j = new AtomicBoolean(false);

    /* renamed from: k, reason: collision with root package name */
    public final AtomicBoolean f320296k = new AtomicBoolean(false);

    /* renamed from: l, reason: collision with root package name */
    public final AtomicBoolean f320297l = new AtomicBoolean(false);

    /* renamed from: m, reason: collision with root package name */
    public final AtomicBoolean f320298m = new AtomicBoolean(false);

    /* renamed from: n, reason: collision with root package name */
    public final AtomicBoolean f320299n = new AtomicBoolean(false);

    /* renamed from: o, reason: collision with root package name */
    public int f320300o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f320301p = 0;

    /* renamed from: r, reason: collision with root package name */
    public int f320303r = -1;

    /* renamed from: s, reason: collision with root package name */
    public final Object f320304s = new Object();

    /* renamed from: t, reason: collision with root package name */
    public final Object f320305t = new Object();

    public d(rk.h hVar, tk.c cVar) {
        this.f320286a = hVar;
        this.f320287b = cVar;
        this.f320288c = this.f320287b.a();
        this.f320289d = this.f320288c.f439313a;
        this.f320291f = this.f320288c.f439315c;
        this.f320302q = this.f320288c.f439316d;
        this.f320292g = this.f320288c.f439314b;
    }

    public void A(kk.d dVar) {
        if (this.f320290e == null) {
            int i16 = uk.b.f373543a;
            m2.e("MicroMsg.Mix.AudioDecoderBase", "process is null", null);
            return;
        }
        int i17 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioDecoderBase", "writeCacheAndPlay", null);
        s();
        while (true) {
            if (!i()) {
                y();
                kk.e eVarC = this.f320290e.c(3536);
                if (dVar.k() > 0 && eVarC == null) {
                    dVar.a();
                    break;
                }
                if (dVar.k() == 0 && eVarC == null) {
                    dVar.h();
                    break;
                } else {
                    if (eVarC == null) {
                        break;
                    }
                    if (!dVar.f290806b) {
                        dVar.m(eVarC);
                    }
                    z(eVarC);
                }
            } else {
                break;
            }
        }
        r();
    }

    @Override // ok.p
    public void a(int i16) {
        int i17 = this.f320302q;
        synchronized (this.f320304s) {
            this.f320302q = i16;
            this.f320303r = i16 / 20;
            Object[] objArr = {Integer.valueOf(i17), Integer.valueOf(i16)};
            int i18 = uk.b.f373543a;
            m2.j("MicroMsg.Mix.AudioDecoderBase", "seek preStartTime:%d, seek position:%d", objArr);
        }
    }

    @Override // ok.p
    public void c(float f16, float f17) {
    }

    @Override // ok.p
    public void d() {
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioDecoderBase", "pauseOnBackground", null);
        pause();
    }

    public String e() {
        yt0.b bVarG = g();
        if (bVarG != null) {
            return bVarG.f439313a;
        }
        int i16 = uk.b.f373543a;
        m2.e("MicroMsg.Mix.AudioDecoderBase", "param is null", null);
        return this.f320289d;
    }

    public kk.d f() {
        return lk.j.a().b(this.f320291f);
    }

    public yt0.b g() {
        return this.f320287b != null ? this.f320287b.a() : this.f320288c;
    }

    @Override // ok.p
    public long getCurrentPosition() {
        return -1L;
    }

    public boolean h() {
        return this.f320295j.get();
    }

    public boolean i() {
        return this.f320296k.get();
    }

    public void j(int i16) {
        if (i16 < 50) {
            this.f320297l.set(false);
            return;
        }
        kk.d dVarF = f();
        g();
        if (!dVarF.f290806b) {
            this.f320297l.set(false);
            return;
        }
        this.f320297l.set(true);
        synchronized (this.f320305t) {
            try {
                Object[] objArr = {Integer.valueOf(i16)};
                int i17 = uk.b.f373543a;
                m2.j("MicroMsg.Mix.AudioDecoderBase", "lockWriteBuffer, writeSize:%d", objArr);
                this.f320305t.wait();
            } catch (Exception e16) {
                int i18 = uk.b.f373543a;
                m2.n("MicroMsg.Mix.AudioDecoderBase", e16, "lockWriteBuffer", new Object[0]);
            }
        }
    }

    public void k() {
        synchronized (this.f320305t) {
            try {
                this.f320305t.notify();
            } catch (Exception e16) {
                int i16 = uk.b.f373543a;
                m2.n("MicroMsg.Mix.AudioDecoderBase", e16, "notifyDecode", new Object[0]);
            }
        }
    }

    public abstract void l();

    public void m(int i16) {
        Object[] objArr = {Integer.valueOf(i16)};
        int i17 = uk.b.f373543a;
        m2.e("MicroMsg.Mix.AudioDecoderBase", "onError, errType:%d", objArr);
        this.f320296k.set(true);
        q(9, i16, "");
    }

    public void n(boolean z16) {
        Object[] objArr = {Boolean.valueOf(z16)};
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioDecoderBase", "onError needTry:%b", objArr);
        this.f320296k.set(true);
        p(9);
        kk.d dVarF = f();
        if (dVarF.f290806b) {
            return;
        }
        dVarF.g();
    }

    public void o() {
        WeakReference weakReference;
        qk.b bVar = this.f320286a.f346697i;
        String strE = e();
        if (!bVar.f337714m.containsKey(strE) || (weakReference = (WeakReference) bVar.f337714m.remove(strE)) == null || weakReference.get() == null) {
            return;
        }
        weakReference.clear();
    }

    public void p(int i16) {
        q(i16, 0, "");
    }

    @Override // ok.p
    public void pause() {
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioDecoderBase", "pause", null);
        p(5);
        this.f320295j.set(true);
        this.f320298m.set(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001d A[PHI: r4
  0x001d: PHI (r4v3 int) = (r4v1 int), (r4v2 int) binds: [B:15:0x001b, B:42:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0026 A[PHI: r5
  0x0026: PHI (r5v2 int) = (r5v0 int), (r5v1 int) binds: [B:20:0x0024, B:30:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(int r8, int r9, java.lang.String r10) {
        /*
            r7 = this;
            rk.h r0 = r7.f320286a
            if (r0 != 0) goto L5
            return
        L5:
            java.util.concurrent.atomic.AtomicInteger r0 = r7.f320294i
            r0.set(r8)
            r0 = -1
            r1 = 4
            if (r8 != 0) goto Lf
            goto L50
        Lf:
            r2 = 1
            if (r8 != r2) goto L13
            goto L50
        L13:
            r2 = 9
            r3 = 3
            if (r8 != r3) goto L19
            goto L51
        L19:
            r4 = 7
            r5 = 2
            if (r8 != r5) goto L1f
        L1d:
            r2 = r4
            goto L51
        L1f:
            if (r8 != r1) goto L23
            r2 = 0
            goto L51
        L23:
            r6 = 5
            if (r8 != r6) goto L28
        L26:
            r2 = r5
            goto L51
        L28:
            r5 = 6
            if (r8 != r5) goto L2d
        L2b:
            r2 = r3
            goto L51
        L2d:
            if (r8 != r4) goto L31
            r2 = r6
            goto L51
        L31:
            if (r8 != r2) goto L35
            r2 = r1
            goto L51
        L35:
            r2 = 11
            if (r8 != r2) goto L3a
            goto L26
        L3a:
            r3 = 12
            if (r8 != r3) goto L41
            r2 = 10
            goto L51
        L41:
            r4 = 13
            if (r8 != r4) goto L46
            goto L51
        L46:
            r2 = 14
            if (r8 != r2) goto L4b
            goto L2b
        L4b:
            r2 = 15
            if (r8 != r2) goto L50
            goto L1d
        L50:
            r2 = r0
        L51:
            java.lang.String r8 = r7.e()
            boolean r3 = android.text.TextUtils.isEmpty(r8)
            if (r3 == 0) goto L5c
            return
        L5c:
            rk.h r3 = r7.f320286a
            if (r2 != r0) goto L61
            goto L9a
        L61:
            if (r3 == 0) goto L93
            if (r2 != r1) goto L93
            java.util.HashMap r0 = r3.f346701m
            java.lang.Object r0 = r0.get(r8)
            yt0.b r0 = (yt0.b) r0
            if (r0 != 0) goto L70
            goto L9a
        L70:
            com.tencent.mm.autogen.events.AudioPlayerEvent r1 = new com.tencent.mm.autogen.events.AudioPlayerEvent
            r1.<init>()
            dl.g0 r4 = r1.f51336g
            r4.f212879c = r8
            r4.f212877a = r2
            java.lang.String r8 = r0.f439326n
            r4.f212881e = r8
            r4.f212882f = r9
            r4.f212883g = r10
            java.lang.String r8 = com.tencent.mm.autogen.events.AudioPlayerEvent.f(r2)
            r4.f212880d = r8
            ok.q r8 = r3.f346699k
            if (r8 == 0) goto L9a
            rk.f r8 = (rk.f) r8
            r8.a(r1)
            goto L9a
        L93:
            if (r3 == 0) goto L9a
            java.lang.String r9 = r7.f320292g
            r3.m(r2, r8, r9)
        L9a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ok.d.q(int, int, java.lang.String):void");
    }

    public void r() {
    }

    public void s() {
    }

    public void t(kk.e eVar) {
        Object obj;
        if (this.f320287b.a().f439338z) {
            if (!this.f320299n.get()) {
                this.f320299n.set(true);
                p(14);
            }
            qk.b bVar = this.f320286a.f346697i;
            String strE = e();
            bVar.getClass();
            Object obj2 = null;
            int size = 0;
            if (eVar == null || TextUtils.isEmpty(strE) || eVar.f290825f == null) {
                int i16 = uk.b.f373543a;
                m2.e("MicroMsg.Mix.AudioMixController", "track is invalid", null);
            } else {
                if (!bVar.f337712k.containsKey(strE)) {
                    int i17 = uk.b.f373543a;
                    m2.e("MicroMsg.Mix.AudioMixController", "queue not exist for audioId:%s", strE);
                    synchronized (bVar.f337715n) {
                        bVar.f337712k.put(strE, new ArrayList());
                        if (!bVar.f337710i.contains(strE)) {
                            bVar.f337710i.add(strE);
                        }
                        if (!bVar.f337711j.containsKey(strE)) {
                            obj2 = new Object();
                            bVar.f337711j.put(strE, obj2);
                        }
                    }
                }
                if (obj2 == null) {
                    if (bVar.f337711j.containsKey(strE)) {
                        obj2 = bVar.f337711j.get(strE);
                    } else {
                        synchronized (bVar.f337715n) {
                            if (bVar.f337711j.containsKey(strE)) {
                                obj = bVar.f337711j.get(strE);
                            } else {
                                obj = new Object();
                                bVar.f337711j.put(strE, obj);
                            }
                        }
                        obj2 = obj;
                    }
                }
                if (obj2 == null) {
                    obj2 = new Object();
                }
                Object obj3 = obj2;
                if (!bVar.f337714m.containsKey(strE)) {
                    bVar.f337714m.put(strE, new WeakReference(this));
                }
                List list = (List) bVar.f337712k.get(strE);
                synchronized (obj3) {
                    if (list != null) {
                        list.add(0, eVar);
                        synchronized (bVar.f337715n) {
                            try {
                                bVar.f337715n.notifyAll();
                            } catch (Exception e16) {
                                int i18 = uk.b.f373543a;
                                m2.n("MicroMsg.Mix.AudioMixController", e16, "writePcmDataTrack", new Object[0]);
                            }
                        }
                        size = list.size();
                    } else if (eVar.f290826g) {
                        lk.h.a().c(eVar);
                    }
                }
            }
            j(size);
        }
    }

    public void u() {
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioDecoderBase", "readCacheAndPlay", null);
        kk.d dVarF = f();
        s();
        int iK = dVarF.k();
        int i17 = 0;
        while (i17 < iK && !i()) {
            y();
            synchronized (this.f320304s) {
                int i18 = this.f320303r;
                if (i18 >= 0 && i18 < iK) {
                    this.f320303r = -1;
                    m2.j("MicroMsg.Mix.AudioDecoderBase", "seek to pos:%s", Integer.valueOf(i18));
                    i17 = i18;
                }
            }
            kk.e eVarE = dVarF.e(i17);
            if (eVarE != null) {
                z(eVarE);
            }
            i17++;
        }
        r();
    }

    public void v() {
        AtomicBoolean atomicBoolean = this.f320298m;
        if (atomicBoolean.get() || this.f320296k.get()) {
            return;
        }
        atomicBoolean.set(true);
        p(13);
    }

    public void w() {
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioDecoderBase", "stop", null);
        c(0.0f, 0.0f);
        p(6);
        this.f320296k.set(true);
        this.f320295j.set(false);
        k();
        this.f320298m.set(false);
        this.f320299n.set(false);
    }

    public void x(int i16) {
        if (i16 < 20 && this.f320297l.get() && !h() && !i()) {
            Object[] objArr = {Integer.valueOf(i16)};
            int i17 = uk.b.f373543a;
            m2.j("MicroMsg.Mix.AudioDecoderBase", "unLockWrite, queueSize:%d", objArr);
            k();
        }
    }

    public void y() {
        synchronized (this.f320305t) {
            while (!i() && h()) {
                try {
                    int i16 = uk.b.f373543a;
                    m2.j("MicroMsg.Mix.AudioDecoderBase", "waitDecode", null);
                    this.f320305t.wait();
                } catch (Exception e16) {
                    int i17 = uk.b.f373543a;
                    m2.n("MicroMsg.Mix.AudioDecoderBase", e16, "waitDecode", new Object[0]);
                }
            }
        }
    }

    public void z(kk.e eVar) {
        int i16;
        if (this.f320293h.get() || eVar == null) {
            return;
        }
        long j16 = eVar.f290824e;
        if (j16 > 0 && (i16 = this.f320302q) > 0 && j16 < i16) {
            if (eVar.f290826g) {
                lk.h.a().c(eVar);
            }
        } else {
            if (this.f320286a == null || this.f320286a.f346697i == null) {
                return;
            }
            eVar.f290820a = e();
            t(eVar);
        }
    }
}
