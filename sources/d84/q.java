package d84;

import android.content.Context;
import android.view.Surface;
import bv4.n0;
import com.tencent.mm.plugin.ting.platform.player.tts.extension.TingTPAudioMixTts;
import com.tencent.mm.plugin.ting.platform.player.tts.extension.TingTPHearingAid;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.TPOptionalParam;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import gf5.kb0;
import hu0.c3;
import rd5.t0;
import urgen.ur_0025.UR_29AB;
import xv.w;
import y64.f0;

/* loaded from: classes9.dex */
public final class q implements a84.c, a84.b {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f209052a;

    /* renamed from: b, reason: collision with root package name */
    public final y64.c f209053b;

    /* renamed from: c, reason: collision with root package name */
    public final int f209054c;

    /* renamed from: d, reason: collision with root package name */
    public a84.a f209055d;

    /* renamed from: e, reason: collision with root package name */
    public kb0 f209056e;

    /* renamed from: f, reason: collision with root package name */
    public float f209057f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f209058g;

    /* renamed from: h, reason: collision with root package name */
    public de5.c f209059h;

    /* renamed from: i, reason: collision with root package name */
    public String f209060i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f209061j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f209062k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f209063l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f209064m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f209065n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f209066o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f209067p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f209068q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f209069r;

    /* renamed from: s, reason: collision with root package name */
    public final String f209070s;

    /* renamed from: t, reason: collision with root package name */
    public di5.l f209071t;

    /* renamed from: u, reason: collision with root package name */
    public e84.h f209072u;

    /* renamed from: v, reason: collision with root package name */
    public TingTPAudioMixTts f209073v;

    /* renamed from: w, reason: collision with root package name */
    public TingTPHearingAid f209074w;

    /* renamed from: x, reason: collision with root package name */
    public final e f209075x;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f209076y;

    public q(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f209052a = oh5.h.a(p.f209051d);
        int iHashCode = hashCode();
        this.f209054c = iHashCode;
        this.f209057f = 1.0f;
        String str = "MicroMsg.TingTPPlayerCore@" + iHashCode;
        this.f209070s = str;
        n0.c(oa0.s.class);
        ((wv.a) ((w) n0.c(w.class))).getClass();
        m2.j(str, "mainProcHistoryPath:" + c3.Ka().f264944m, null);
        y64.c cVarAa = ((na0.q) ((oa0.q) n0.c(oa0.q.class))).aa(context);
        this.f209053b = cVarAa;
        f0 f0Var = (f0) cVarAa;
        f0Var.setPlayerOptionalParam(new TPOptionalParam().buildBoolean(146, true));
        f0Var.setPlayerOptionalParam(new TPOptionalParam().buildBoolean(161, true));
        int iOptInt = b84.b.f13068b.optInt("errorRetry", 3);
        if (iOptInt >= 0) {
            UR_29AB.UR_FA75(iOptInt);
        }
        int iOptInt2 = b84.b.f13068b.optInt("bufferTimeOutMs", 0);
        if (iOptInt2 > 0) {
            f0Var.setPlayerOptionalParam(new TPOptionalParam().buildLong(107, iOptInt2));
        }
        int iOptInt3 = b84.b.f13068b.optInt("prepareTimeOutMs", 0);
        if (iOptInt3 > 0) {
            f0Var.setPlayerOptionalParam(new TPOptionalParam().buildLong(128, iOptInt3));
        }
        int iOptInt4 = b84.b.f13068b.optInt("preloadDurationMs", 500);
        if (iOptInt4 > 0) {
            f0Var.setPlayerOptionalParam(new TPOptionalParam().buildLong(103, iOptInt4));
        }
        int iOptInt5 = b84.b.f13068b.optInt("minBufferTimeMs", 4000);
        if (iOptInt5 > 0) {
            f0Var.setPlayerOptionalParam(new TPOptionalParam().buildLong(103, iOptInt5));
        }
        int iOptInt6 = b84.b.f13068b.optInt("bufferMinDurationMs", CodecError.FLUSH_ILLEGAL);
        if (iOptInt6 > 0) {
            f0Var.setPlayerOptionalParam(new TPOptionalParam().buildLong(102, iOptInt6));
        }
        int iOptInt7 = b84.b.f13068b.optInt("tcpRetryCount", 0);
        if (iOptInt7 > 0) {
            f0Var.setPlayerOptionalParam(new TPOptionalParam().buildLong(109, iOptInt7));
        }
        int iOptInt8 = b84.b.f13068b.optInt("tcpTimeOutMs", 0);
        if (iOptInt8 > 0) {
            f0Var.setPlayerOptionalParam(new TPOptionalParam().buildLong(108, iOptInt8));
        }
        int iOptInt9 = b84.b.f13068b.optInt("minBufferingTimeMs", 500);
        if (iOptInt9 > 0) {
            f0Var.setPlayerOptionalParam(new TPOptionalParam().buildLong(105, iOptInt9));
        }
        int iOptInt10 = b84.b.f13068b.optInt("maxAnalyzeDurationMs", 1000);
        if (iOptInt10 > 0) {
            f0Var.setPlayerOptionalParam(new TPOptionalParam().buildLong(129, iOptInt10));
        }
        f0Var.setPlayerOptionalParam(new TPOptionalParam().buildLong(502, 0L));
        f0Var.setOnSeekCompleteListener(new a(this));
        f0Var.f432422q = new b(this);
        f0Var.setOnInfoListener(new c(this));
        this.f209075x = new e(this);
        this.f209076y = oh5.h.a(new d(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void e(d84.q r4) {
        /*
            gf5.kb0 r0 = r4.f209056e
            r1 = 0
            if (r0 == 0) goto L61
            boolean r0 = f74.u4.g(r0)
            if (r0 == 0) goto L24
            e84.h r0 = r4.f209072u
            r2 = 0
            if (r0 == 0) goto L22
            r3 = 1
            java.lang.String r0 = r0.f219776c
            if (r0 == 0) goto L1e
            boolean r0 = wk5.n0.K(r0)
            r0 = r0 ^ r3
            if (r0 != r3) goto L1e
            r0 = r3
            goto L1f
        L1e:
            r0 = r2
        L1f:
            if (r0 != r3) goto L22
            r2 = r3
        L22:
            if (r2 == 0) goto L28
        L24:
            boolean r0 = r4.f209067p
            if (r0 == 0) goto L60
        L28:
            e84.h r4 = r4.f209072u
            if (r4 == 0) goto L60
            dm.n r4 = r4.f219791r
            java.lang.String r0 = r4.field_fullpath
            boolean r0 = com.tencent.mm.vfs.w6.k(r0)
            if (r0 == 0) goto L60
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "deleteCachedFile path "
            r0.<init>(r2)
            java.lang.String r2 = r4.field_fullpath
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "MicroMsg.TingTPResourceLoader"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            java.lang.String r0 = r4.field_fullpath
            com.tencent.mm.vfs.w6.h(r0)
            java.lang.String r4 = r4.field_fullpath
            java.lang.String r0 = "field_fullpath"
            kotlin.jvm.internal.o.f(r4, r0)
            java.lang.String r0 = ".finish"
            java.lang.String r4 = r4.concat(r0)
            com.tencent.mm.vfs.w6.h(r4)
        L60:
            return
        L61:
            java.lang.String r4 = "mPlayingItem"
            kotlin.jvm.internal.o.o(r4)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: d84.q.e(d84.q):void");
    }

    public static final void p(q qVar) {
        qVar.getClass();
        n nVar = new n(qVar);
        de5.c cVar = qVar.f209059h;
        if (cVar != null) {
            cVar.cancel(false);
        }
        qVar.f209059h = ((t0) t0.f344539d).d(nVar, 500L, 400L);
    }

    @Override // a84.b
    public void a(di5.l lVar) {
        this.f209071t = lVar;
        if (!this.f209063l || lVar == null) {
            return;
        }
        lVar.invoke(this);
    }

    @Override // a84.c
    public float b() {
        return this.f209057f;
    }

    @Override // a84.b
    public di5.l c() {
        return this.f209071t;
    }

    @Override // a84.c
    public void d(float f16) {
        this.f209057f = f16;
        ((f0) this.f209053b).setPlaySpeedRatio(f16);
    }

    @Override // a84.c
    public void f(boolean z16) {
        String str = this.f209070s;
        m2.j(str, "pause", null);
        if (this.f209065n) {
            m2.j(str, "has call release, no need pause", null);
        } else {
            q(new f(this));
        }
    }

    @Override // a84.c
    public long g() {
        return ((f0) this.f209053b).getDurationMs();
    }

    @Override // a84.c
    public long h() {
        return ((f0) this.f209053b).getCurrentPositionMs();
    }

    @Override // a84.c
    public kb0 i() {
        kb0 kb0Var = this.f209056e;
        if (kb0Var == null) {
            kb0 kb0Var2 = kb0.f241598q;
            kotlin.jvm.internal.o.f(kb0Var2, "getDefaultInstance(...)");
            return kb0Var2;
        }
        if (kb0Var != null) {
            return kb0Var;
        }
        kotlin.jvm.internal.o.o("mPlayingItem");
        throw null;
    }

    @Override // a84.c
    public long j() {
        if (!this.f209063l || this.f209061j || this.f209066o || this.f209065n) {
            return 0L;
        }
        y64.c cVar = this.f209053b;
        long durationMs = ((f0) cVar).getDurationMs();
        if (durationMs == 0) {
            return 0L;
        }
        return (((f0) cVar).getPlayerBufferedDurationMs() * 100) / durationMs;
    }

    @Override // a84.c
    public String k() {
        return "TingTPPlayerCore";
    }

    @Override // a84.c
    public void l(byte[] buffer, boolean z16, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(buffer, "buffer");
        TingTPAudioMixTts tingTPAudioMixTts = this.f209073v;
        if (tingTPAudioMixTts != null) {
            tingTPAudioMixTts.setAudioMixPcmBuffer(buffer, z16, i16, i17, i18, i19);
        }
    }

    @Override // a84.c
    public void m(a84.a aVar) {
        m2.j(this.f209070s, "set callback " + aVar, null);
        this.f209055d = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    @Override // a84.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n(gf5.hc0 r19) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d84.q.n(gf5.hc0):void");
    }

    @Override // a84.c
    public int o() {
        return this.f209054c;
    }

    public final void q(di5.a block) {
        kotlin.jvm.internal.o.g(block, "block");
        try {
            block.invoke();
        } catch (Throwable th6) {
            m2.s(this.f209070s, "safeCall fail:" + th6.getMessage(), null);
        }
    }

    @Override // a84.c
    public void release() {
        String str = this.f209070s;
        m2.j(str, "release", null);
        if (this.f209065n) {
            m2.j(str, "has call release", null);
            return;
        }
        this.f209055d = null;
        this.f209065n = true;
        q(new g(this));
    }

    @Override // a84.c
    public void reset() {
        String str = this.f209070s;
        m2.j(str, "reset", null);
        if (this.f209066o || this.f209065n) {
            m2.j(str, "has call reset, reset: " + this.f209066o + ", release: " + this.f209065n, null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f209067p = false;
        this.f209063l = false;
        this.f209064m = false;
        this.f209061j = false;
        this.f209058g = false;
        this.f209062k = false;
        this.f209066o = true;
        ((f0) this.f209053b).reset();
        TingTPHearingAid tingTPHearingAid = this.f209074w;
        if (tingTPHearingAid != null) {
            tingTPHearingAid.release();
        }
        m2.j(str, "call reset cost " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
    }

    @Override // a84.c
    public void resume() {
        q(new h(this));
    }

    @Override // a84.c
    public void seek(long j16) {
        m2.j(this.f209070s, "seek " + j16, null);
        this.f209069r = true;
        a84.a aVar = this.f209055d;
        if (aVar != null) {
            a84.a.a(aVar, 9, null, 2, null);
        }
        ((f0) this.f209053b).seekTo((int) j16, 3);
    }

    @Override // a84.b
    public void setSurface(Surface surface) {
        ((f0) this.f209053b).setSurface(surface);
    }

    @Override // a84.c
    public void setVolume(float f16) {
        ((f0) this.f209053b).setAudioGainRatio(f16);
    }

    @Override // a84.c
    public void stop() {
        StringBuilder sb6 = new StringBuilder("isPreload: ");
        kb0 kb0Var = this.f209056e;
        if (kb0Var == null) {
            kotlin.jvm.internal.o.o("mPlayingItem");
            throw null;
        }
        sb6.append(kb0Var.c().f238926i);
        sb6.append(", isPrepared: ");
        kb0 kb0Var2 = this.f209056e;
        if (kb0Var2 == null) {
            kotlin.jvm.internal.o.o("mPlayingItem");
            throw null;
        }
        sb6.append(kb0Var2.c().C);
        sb6.append(", title: ");
        kb0 kb0Var3 = this.f209056e;
        if (kb0Var3 == null) {
            kotlin.jvm.internal.o.o("mPlayingItem");
            throw null;
        }
        sb6.append(kb0Var3.d().getTitle());
        String string = sb6.toString();
        String str = this.f209070s;
        m2.j(str, "stop, " + string, null);
        this.f209055d = null;
        if (!this.f209061j && !this.f209065n) {
            this.f209061j = true;
            q(new o(this, string));
            return;
        }
        m2.j(str, "has call stop: " + this.f209061j + ", release: " + this.f209065n + ", " + string, null);
    }

    @Override // a84.b
    public int videoHeight() {
        return ((f0) this.f209053b).getVideoHeight();
    }

    @Override // a84.b
    public int videoWidth() {
        return ((f0) this.f209053b).getVideoWidth();
    }
}
