package sk;

import android.media.AudioTrack;
import android.media.PlaybackParams;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import kk.d;
import rk.j;
import x61.x0;

/* loaded from: classes13.dex */
public abstract class a {

    /* renamed from: m, reason: collision with root package name */
    public static volatile AtomicInteger f356913m = new AtomicInteger(0);

    /* renamed from: n, reason: collision with root package name */
    public static volatile AtomicInteger f356914n = new AtomicInteger(0);

    /* renamed from: o, reason: collision with root package name */
    public static volatile AtomicInteger f356915o = new AtomicInteger(0);

    /* renamed from: a, reason: collision with root package name */
    public volatile AudioTrack f356916a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f356917b;

    /* renamed from: e, reason: collision with root package name */
    public final int f356920e;

    /* renamed from: f, reason: collision with root package name */
    public final int f356921f;

    /* renamed from: h, reason: collision with root package name */
    public d f356923h;

    /* renamed from: i, reason: collision with root package name */
    public j f356924i;

    /* renamed from: c, reason: collision with root package name */
    public int f356918c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f356919d = 0;

    /* renamed from: g, reason: collision with root package name */
    public double f356922g = 0.0d;

    /* renamed from: j, reason: collision with root package name */
    public int f356925j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f356926k = -1;

    /* renamed from: l, reason: collision with root package name */
    public float f356927l = 1.0f;

    public a(int i16, int i17, d dVar, j jVar) {
        this.f356920e = 0;
        this.f356921f = 0;
        this.f356920e = i16;
        this.f356921f = i17;
        this.f356923h = dVar;
        this.f356924i = jVar;
    }

    public long a() {
        long jRound = -1;
        try {
            if (this.f356916a == null || this.f356916a.getState() == 0) {
                jRound = this.f356926k;
            } else {
                jRound = Math.round((this.f356916a.getPlaybackHeadPosition() / this.f356916a.getSampleRate()) * 1000.0d);
                this.f356926k = jRound;
            }
        } catch (Exception e16) {
            int i16 = uk.b.f373543a;
            m2.n("MicroMsg.Mix.AudioPcmBasePlayComponent", e16, "getCurrentPosition", new Object[0]);
        }
        return jRound;
    }

    public void b() {
    }

    public abstract void c(byte[] bArr);

    public abstract void d();

    public void e() throws IllegalStateException {
        try {
            if (this.f356916a != null) {
                f356915o.decrementAndGet();
            }
            if (this.f356916a != null && this.f356916a.getState() != 0) {
                this.f356916a.stop();
                this.f356916a.flush();
            }
            if (this.f356916a != null) {
                this.f356916a.release();
                this.f356916a = null;
            }
        } catch (Exception e16) {
            int i16 = uk.b.f373543a;
            m2.n("MicroMsg.Mix.AudioPcmBasePlayComponent", e16, "releaseAudioTrack", new Object[0]);
        }
    }

    public void f() {
        this.f356918c = 0;
        this.f356919d = 0;
        byte[] bArr = this.f356917b;
        if (bArr != null) {
            Arrays.fill(bArr, 0, bArr.length, (byte) 0);
        }
    }

    public void g() {
    }

    public void h(double d16) {
        Object[] objArr = {Double.valueOf(d16)};
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioPcmBasePlayComponent", "setPlaybackRate:%f", objArr);
        try {
            if (this.f356916a != null) {
                if (this.f356916a.getState() == 1 || this.f356916a.getState() == 2) {
                    PlaybackParams playbackParams = this.f356916a.getPlaybackParams();
                    playbackParams.setSpeed((float) d16);
                    this.f356916a.setPlaybackParams(playbackParams);
                }
            }
        } catch (IllegalStateException e16) {
            m2.n("MicroMsg.Mix.AudioPcmBasePlayComponent", e16, "setPlaybackRate", new Object[0]);
        } catch (Exception e17) {
            m2.n("MicroMsg.Mix.AudioPcmBasePlayComponent", e17, "setPlaybackRate", new Object[0]);
        }
    }

    public void i(float f16, float f17) {
        try {
            if (this.f356916a != null && (this.f356916a.getState() == 1 || this.f356916a.getState() == 2)) {
                this.f356916a.setStereoVolume(f16, f17);
            }
        } catch (IllegalStateException e16) {
            int i16 = uk.b.f373543a;
            m2.n("MicroMsg.Mix.AudioPcmBasePlayComponent", e16, x0.NAME, new Object[0]);
        } catch (Exception e17) {
            int i17 = uk.b.f373543a;
            m2.n("MicroMsg.Mix.AudioPcmBasePlayComponent", e17, x0.NAME, new Object[0]);
        }
        this.f356927l = f16;
    }
}
