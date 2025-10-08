package gm0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public int f254315a;

    /* renamed from: b, reason: collision with root package name */
    public final int f254316b;

    /* renamed from: c, reason: collision with root package name */
    public final int f254317c;

    /* renamed from: d, reason: collision with root package name */
    public final di5.q f254318d;

    /* renamed from: e, reason: collision with root package name */
    public im0.f f254319e;

    /* renamed from: f, reason: collision with root package name */
    public im0.f f254320f;

    /* renamed from: g, reason: collision with root package name */
    public jm0.a f254321g;

    /* renamed from: h, reason: collision with root package name */
    public mm0.c f254322h;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f254323i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f254324j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f254325k;

    /* renamed from: l, reason: collision with root package name */
    public final HandlerThread f254326l;

    /* renamed from: m, reason: collision with root package name */
    public q3 f254327m;

    /* renamed from: n, reason: collision with root package name */
    public di5.a f254328n;

    /* renamed from: o, reason: collision with root package name */
    public int f254329o;

    /* renamed from: p, reason: collision with root package name */
    public int f254330p;

    /* renamed from: q, reason: collision with root package name */
    public int f254331q;

    /* renamed from: r, reason: collision with root package name */
    public final Runnable f254332r;

    /* renamed from: s, reason: collision with root package name */
    public final Runnable f254333s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f254334t;

    /* renamed from: u, reason: collision with root package name */
    public long f254335u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f254336v;

    /* renamed from: w, reason: collision with root package name */
    public int f254337w;

    public d0(int i16, int i17, int i18, di5.q qVar) {
        this.f254315a = i16;
        this.f254316b = i17;
        this.f254317c = i18;
        this.f254318d = qVar;
        int i19 = wd5.i.f391268b;
        this.f254326l = wd5.f.a("MediaCodecAACCodec_EncodeThread", 5);
        vj0.b.D();
        this.f254332r = new z(this);
        this.f254333s = new a0(this);
        m2.j("MicroMsg.MediaCodecAACCodec", "init MediaCodecAACCodec, sampleRate:" + i17 + ", channelCount:" + i18, null);
        this.f254322h = new mm0.c(i17, i18, ph5.c0.i(3, 1).contains(Integer.valueOf(this.f254315a)), ph5.c0.i(2, 3).contains(Integer.valueOf(this.f254315a)), new a(this), new b(this));
    }

    public static final void a(d0 d0Var, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, MediaFormat mediaFormat) {
        d0Var.getClass();
        StringBuilder sb6 = new StringBuilder("encode end ,data size is ");
        sb6.append(byteBuffer);
        sb6.append(' ');
        int i16 = d0Var.f254329o;
        d0Var.f254329o = i16 + 1;
        sb6.append(i16);
        sb6.append(", pts:");
        sb6.append(bufferInfo.presentationTimeUs);
        m2.j("MicroMsg.MediaCodecAACCodec", sb6.toString(), null);
        di5.q qVar = d0Var.f254318d;
        if (qVar != null) {
            qVar.invoke(byteBuffer, bufferInfo, mediaFormat);
        }
    }

    public static final void b(d0 d0Var) {
        HashMap map;
        HashMap map2;
        HashMap map3;
        nk.k kVar;
        m2.j("MicroMsg.MediaCodecAACCodec", "onFrameEncodeEnd, mixCount:" + d0Var.f254337w, null);
        mm0.c cVar = d0Var.f254322h;
        if (cVar != null) {
            m2.j(cVar.f305867l, "stopMix", null);
            List pcmDataList = cVar.f305863h;
            kotlin.jvm.internal.o.f(pcmDataList, "pcmDataList");
            synchronized (pcmDataList) {
                cVar.f305863h.clear();
            }
            synchronized (cVar.f305868m) {
                cVar.f305866k = true;
                try {
                    cVar.f305868m.notifyAll();
                } catch (Exception unused) {
                }
            }
            m2.j(cVar.f305867l, "isMixingFinish1 " + cVar.f305864i, null);
            if (!cVar.f305864i) {
                synchronized (cVar.f305869n) {
                    try {
                        if (!cVar.f305864i) {
                            m2.j(cVar.f305867l, "isMixingFinish2 " + cVar.f305864i, null);
                            cVar.f305869n.wait();
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
            qk.d dVar = cVar.f305860e;
            dVar.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator it = dVar.f337732e.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                HashMap map4 = dVar.f337734g;
                if (map4.containsKey(str)) {
                    byte[] bArr = (byte[]) map4.get(str);
                    HashMap map5 = dVar.f337735h;
                    int iIntValue = ((Integer) map5.get(str)).intValue();
                    kk.e eVar = new kk.e();
                    int i16 = dVar.f337731d;
                    byte[] bArr2 = new byte[i16];
                    if (iIntValue > 0 && iIntValue <= i16) {
                        System.arraycopy(bArr, 0, bArr2, 0, iIntValue);
                    } else if (bArr != null) {
                        System.arraycopy(bArr, 0, bArr2, 0, i16);
                    }
                    eVar.f290825f = bArr2;
                    arrayList.add(eVar);
                    map5.put(str, 0);
                    Arrays.fill(bArr, 0, qk.d.f337727j, (byte) 0);
                    map4.put(str, bArr);
                }
            }
            byte[] bArrB = dVar.b(arrayList);
            qk.d dVar2 = cVar.f305860e;
            ArrayList arrayList2 = dVar2.f337732e;
            Object[] objArr = {Integer.valueOf(arrayList2.size())};
            int i17 = uk.b.f373543a;
            m2.j("MicroMsg.Mix.AudioSyncMixController", "release, ids size:%d", objArr);
            Iterator it5 = arrayList2.iterator();
            while (true) {
                boolean zHasNext = it5.hasNext();
                map = dVar2.f337735h;
                map2 = dVar2.f337734g;
                map3 = dVar2.f337733f;
                if (!zHasNext) {
                    break;
                }
                String str2 = (String) it5.next();
                if (map3.containsKey(str2) && (kVar = (nk.k) map3.remove(str2)) != null) {
                    kVar.release();
                }
                map2.remove(str2);
                map.remove(str2);
            }
            map3.clear();
            map2.clear();
            map.clear();
            arrayList2.clear();
            if (dVar2.f337736i != null) {
                dVar2.f337736i = null;
            }
            String str3 = cVar.f305867l;
            StringBuilder sb6 = new StringBuilder("stopMix, final dstAudio:");
            sb6.append(bArrB != null ? bArrB.length : 0);
            m2.j(str3, sb6.toString(), null);
            if (bArrB != null) {
                cVar.f305859d.invoke(bArrB, 0L);
            } else {
                cVar.f305859d.invoke(new byte[0], 0L);
            }
            m2.j(cVar.f305867l, "stopMix finish", null);
        }
        jm0.a aVar = d0Var.f254321g;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("mAudioEncoder");
            throw null;
        }
        aVar.b();
        jm0.a aVar2 = d0Var.f254321g;
        if (aVar2 == null) {
            kotlin.jvm.internal.o.o("mAudioEncoder");
            throw null;
        }
        aVar2.b();
        di5.a aVar3 = d0Var.f254328n;
        if (aVar3 != null) {
            aVar3.invoke();
        }
    }

    public static final void c(d0 d0Var) {
        d0Var.getClass();
        m2.j("MicroMsg.MediaCodecAACCodec", "on background decode end", null);
        mm0.c cVar = d0Var.f254322h;
        if (cVar != null) {
            cVar.d("background");
        }
        d0Var.l(true);
    }

    public static final void d(d0 d0Var, byte[] bArr, long j16) {
        mm0.c cVar;
        m2.j("MicroMsg.MediaCodecAACCodec", "on background frame decode, isDecodeEnd:" + d0Var.f254323i, null);
        if (d0Var.f254323i) {
            return;
        }
        d0Var.f254330p++;
        if (bArr != null) {
            m2.j("MicroMsg.MediaCodecAACCodec", "input background data", null);
            im0.f fVar = d0Var.f254320f;
            if (fVar == null || (cVar = d0Var.f254322h) == null) {
                return;
            }
            cVar.c(bArr, "background", j16, fVar.b(), fVar.a());
        }
    }

    public static final void e(d0 d0Var, byte[] bArr, long j16) {
        d0Var.f254337w++;
        m2.j("MicroMsg.MediaCodecAACCodec", "onFrameMixEnd, mixCount:" + d0Var.f254337w + ", decodeMusicFrameCount:" + d0Var.f254331q + ", decodeBackgroundFrameCount:" + d0Var.f254330p + ", mixType:" + d0Var.f254315a + ", data:" + bArr.length + ", pts:" + j16, null);
        if (d0Var.f254315a == 3) {
            d0Var.h(bArr, j16, d0Var.f254323i && d0Var.f254337w == d0Var.f254330p);
            return;
        }
        if (!d0Var.f254323i) {
            d0Var.h(bArr, j16, false);
        } else if (d0Var.f254315a == 2) {
            d0Var.h(bArr, j16, d0Var.f254323i && d0Var.f254337w == d0Var.f254331q);
        } else {
            d0Var.h(bArr, j16, d0Var.f254323i && d0Var.f254337w == d0Var.f254330p);
        }
    }

    public static final void f(d0 d0Var) {
        d0Var.getClass();
        m2.j("MicroMsg.MediaCodecAACCodec", "on music decode end", null);
        mm0.c cVar = d0Var.f254322h;
        if (cVar != null) {
            cVar.d("music");
        }
        d0Var.l(false);
    }

    public static final void g(d0 d0Var, byte[] bArr, long j16) {
        mm0.c cVar;
        m2.j("MicroMsg.MediaCodecAACCodec", "on music frame decode, isDecodeEnd:" + d0Var.f254323i, null);
        if (d0Var.f254323i && d0Var.f254331q == d0Var.f254330p) {
            return;
        }
        d0Var.f254331q++;
        if (bArr != null) {
            im0.f fVar = d0Var.f254319e;
            if (fVar != null && (cVar = d0Var.f254322h) != null) {
                cVar.c(bArr, "music", j16, fVar.b(), fVar.a());
            }
            m2.j("MicroMsg.MediaCodecAACCodec", "input music data", null);
        }
    }

    public final void h(byte[] bArr, long j16, boolean z16) {
        if (this.f254327m == null) {
            HandlerThread handlerThread = this.f254326l;
            handlerThread.start();
            this.f254327m = new q3(handlerThread.getLooper(), new d(this));
        }
        if (z16) {
            this.f254336v = true;
        }
        q3 q3Var = this.f254327m;
        Message messageObtainMessage = q3Var != null ? q3Var.obtainMessage() : null;
        if (messageObtainMessage != null) {
            messageObtainMessage.what = 1024;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.o.f(bArrCopyOf, "copyOf(...)");
        c cVar = new c(bArrCopyOf, j16, z16);
        if (messageObtainMessage != null) {
            messageObtainMessage.obj = cVar;
        }
        q3 q3Var2 = this.f254327m;
        if (q3Var2 != null) {
            q3Var2.sendMessage(messageObtainMessage);
        }
        m2.j("MicroMsg.MediaCodecAACCodec", "checkPostEncoder, " + cVar.f254310a.length + ", pts:" + cVar.f254311b + ", isLast: " + cVar.f254312c, null);
    }

    public final void i() {
        long j16 = this.f254331q * 5;
        q3 q3Var = this.f254327m;
        if (q3Var != null) {
            q3Var.postDelayed(new e(this), j16);
        }
        m2.j("MicroMsg.MediaCodecAACCodec", "set check post encode end delay:" + j16, null);
    }

    public final void j(km0.a aVar, km0.a aVar2, long j16, long j17) throws Exception {
        MediaFormat mediaFormat;
        boolean z16;
        im0.f lVar;
        im0.f lVar2;
        m2.j("MicroMsg.MediaCodecAACCodec", "init decoder background " + aVar + "music is " + aVar2, null);
        if (aVar != null) {
            try {
                mediaFormat = aVar.f291471f;
            } catch (Exception e16) {
                m2.n("MicroMsg.MediaCodecAACCodec", e16, "", new Object[0]);
                m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxAACDecoderInitFailed", null);
                g0.INSTANCE.B(986L, 22L, 1L);
                throw e16;
            }
        } else {
            mediaFormat = null;
        }
        if (mediaFormat == null && this.f254315a == 3) {
            this.f254315a = 2;
            m2.s("MicroMsg.MediaCodecAACCodec", "background AudioFormat is null, recreate AudioMixCodec, sampleRate:" + this.f254316b + ", channelCount:" + this.f254317c, null);
            this.f254322h = new mm0.c(this.f254316b, this.f254317c, ph5.c0.i(3, 1).contains(Integer.valueOf(this.f254315a)), ph5.c0.i(2, 3).contains(Integer.valueOf(this.f254315a)), new g(this), new h(this));
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxBackgroundNoAudioTrack", null);
            g0.INSTANCE.B(986L, 25L, 1L);
        }
        if (this.f254315a != 3 || aVar == null) {
            z16 = true;
        } else {
            if (eo.h.a(23)) {
                z16 = true;
                lVar2 = new im0.h(aVar, "background", j16, j17, new i(this), new j(this));
            } else {
                z16 = true;
                this.f254334t = true;
                lVar2 = new im0.l(aVar, "background", j16, j17, new k(this), new l(this));
            }
            this.f254320f = lVar2;
        }
        if (aVar2 != null) {
            if (eo.h.a(23)) {
                lVar = new im0.h(aVar2, "music", 0L, j17 - j16, new m(this), new n(this));
            } else {
                this.f254334t = z16;
                lVar = new im0.l(aVar2, "music", 0L, j17 - j16, new o(this), new f(this));
            }
            this.f254319e = lVar;
        }
    }

    public final void k(MediaFormat mediaFormat) {
        jm0.a hVar;
        kotlin.jvm.internal.o.g(mediaFormat, "mediaFormat");
        try {
            if (eo.h.a(23)) {
                hVar = new jm0.c(mediaFormat, new p(this), new q(this));
            } else {
                this.f254334t = true;
                hVar = new jm0.h(mediaFormat, new r(this), new s(this));
            }
            this.f254321g = hVar;
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaCodecAACCodec", e16, "", new Object[0]);
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxAACEncoderInitFailed", null);
            g0.INSTANCE.B(986L, 23L, 1L);
        }
    }

    public final synchronized void l(boolean z16) {
        m2.o("MicroMsg.MediaCodecAACCodec", "onDecodeEnd, isDecodeEnd:" + this.f254323i + ", isBackground:" + z16 + ", mixCount:" + this.f254337w + ", decodeMusicFrameCount:" + this.f254331q + ", decodeBackgroundFrameCount:" + this.f254330p, new Object[0]);
        if (z16) {
            this.f254325k = true;
        } else {
            this.f254324j = true;
        }
        int i16 = this.f254315a;
        if (i16 == 3 && this.f254324j && this.f254325k) {
            if (!this.f254323i) {
                this.f254323i = true;
                im0.f fVar = this.f254319e;
                if (fVar != null) {
                    fVar.e();
                }
                im0.f fVar2 = this.f254320f;
                if (fVar2 != null) {
                    fVar2.e();
                }
                i();
            }
        } else if (i16 == 2 && this.f254324j) {
            if (!this.f254323i) {
                this.f254323i = true;
                im0.f fVar3 = this.f254319e;
                if (fVar3 != null) {
                    fVar3.e();
                }
                i();
            }
        } else if (i16 == 1 && this.f254325k && !this.f254323i) {
            this.f254323i = true;
            im0.f fVar4 = this.f254320f;
            if (fVar4 != null) {
                fVar4.e();
            }
        }
    }

    public boolean m(di5.a aVar) {
        mm0.c cVar = this.f254322h;
        if (cVar != null) {
            m2.j(cVar.f305867l, "startMix", null);
            cVar.f305865j = true;
            ah0.v.m("AudioMixCodec_MixAudio", true, new mm0.b(cVar));
        }
        int i16 = this.f254315a;
        if (i16 == 3 || i16 == 1) {
            ah0.v.m("BackgroundDecoder", true, new b0(this));
        }
        if (this.f254319e != null) {
            ah0.v.m("MusicDecoder", true, new c0(this));
        }
        m2.j("MicroMsg.MediaCodecAACCodec", "startCodec", null);
        this.f254328n = aVar;
        boolean z16 = x8.f182599a;
        this.f254335u = SystemClock.elapsedRealtime();
        return true;
    }

    public boolean n() {
        m2.j("MicroMsg.MediaCodecAACCodec", "stopCodec, isPostDecodeEnd:" + this.f254336v, null);
        im0.f fVar = this.f254320f;
        if (fVar != null) {
            fVar.e();
        }
        im0.f fVar2 = this.f254319e;
        if (fVar2 != null) {
            fVar2.e();
        }
        jm0.a aVar = this.f254321g;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("mAudioEncoder");
            throw null;
        }
        aVar.b();
        this.f254326l.quitSafely();
        long j16 = this.f254335u;
        if (j16 <= 0) {
            return true;
        }
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        if (this.f254334t) {
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxAACAsyncMix", null);
            g0 g0Var = g0.INSTANCE;
            g0Var.B(986L, 26L, 1L);
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxAACAsyncMixTime: " + jElapsedRealtime, null);
            g0Var.B(986L, 27L, jElapsedRealtime);
            return true;
        }
        m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxAACSyncMix", null);
        g0 g0Var2 = g0.INSTANCE;
        g0Var2.B(986L, 30L, 1L);
        m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxAACSyncMixTime: " + jElapsedRealtime, null);
        g0Var2.B(986L, 31L, jElapsedRealtime);
        return true;
    }
}
