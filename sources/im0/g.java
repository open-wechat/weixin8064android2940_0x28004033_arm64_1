package im0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.SystemClock;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Semaphore;
import vn.i1;

/* loaded from: classes13.dex */
public abstract class g {

    /* renamed from: a */
    public final long f270874a;

    /* renamed from: b */
    public final long f270875b;

    /* renamed from: c */
    public final km0.a f270876c;

    /* renamed from: d */
    public Surface f270877d;

    /* renamed from: f */
    public i1 f270879f;

    /* renamed from: g */
    public MediaFormat f270880g;

    /* renamed from: h */
    public di5.r f270881h;

    /* renamed from: i */
    public di5.a f270882i;

    /* renamed from: j */
    public di5.l f270883j;

    /* renamed from: k */
    public di5.a f270884k;

    /* renamed from: l */
    public int f270885l;

    /* renamed from: o */
    public volatile boolean f270888o;

    /* renamed from: p */
    public int f270889p;

    /* renamed from: q */
    public float f270890q;

    /* renamed from: r */
    public final c f270891r;

    /* renamed from: s */
    public boolean f270892s;

    /* renamed from: v */
    public volatile int f270895v;

    /* renamed from: e */
    public final String f270878e = "MicroMsg.IMediaCodecTransDecoder";

    /* renamed from: m */
    public final Semaphore f270886m = new Semaphore(1);

    /* renamed from: n */
    public final Object f270887n = new Object();

    /* renamed from: t */
    public long f270893t = -1;

    /* renamed from: u */
    public long f270894u = -1;

    /* renamed from: w */
    public final ArrayList f270896w = new ArrayList();

    public g(long j16, long j17, km0.a aVar, Surface surface, int i16, boolean z16) {
        this.f270874a = j16;
        this.f270875b = j17;
        this.f270876c = aVar;
        this.f270877d = surface;
        m2.j("MicroMsg.IMediaCodecTransDecoder", "create IMediaCodecTransDecoder, startTimeMs:" + j16 + ", endTimeMs:" + j17, null);
        if (aVar != null) {
            aVar.g();
        }
        if (j16 >= 0 && aVar != null) {
            aVar.e(1000 * j16);
        }
        this.f270891r = new c(aVar != null ? aVar.f291466a : null, i16, j16 * 1000, z16);
        this.f270895v = 0;
    }

    public final void a(long j16, long j17, MediaCodec.BufferInfo bufferInfo) {
        ArrayList arrayList = this.f270896w;
        if (arrayList.contains(Long.valueOf(j16))) {
            di5.r rVar = this.f270881h;
            if (rVar != null) {
                return;
            }
            return;
        }
        arrayList.add(Long.valueOf(j16));
        di5.r rVar2 = this.f270881h;
        if (rVar2 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:204:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0297 A[EDGE_INSN: B:241:0x0297->B:223:0x0297 BREAK  A[LOOP:0: B:193:0x01a7->B:243:0x01a7], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(int r13, android.media.MediaCodec.BufferInfo r14) {
        /*
            Method dump skipped, instructions count: 723
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: im0.g.b(int, android.media.MediaCodec$BufferInfo):void");
    }

    public void c() {
        m2.j(this.f270878e, "releaseDecoder  " + hashCode(), null);
        synchronized (this.f270887n) {
            try {
                this.f270891r.f270848g.clear();
                i1 i1Var = this.f270879f;
                if (i1Var != null) {
                    i1Var.y();
                }
                m2.j(this.f270878e, "decoder?.stop()", null);
                i1 i1Var2 = this.f270879f;
                if (i1Var2 != null) {
                    i1Var2.q();
                }
                m2.j(this.f270878e, "decoder?.release()", null);
                this.f270888o = true;
                Surface surface = this.f270877d;
                if (surface != null) {
                    surface.release();
                }
                m2.j(this.f270878e, "releaseDecoder end", null);
            } catch (Exception unused) {
            }
        }
    }

    public void d(boolean z16) throws InterruptedException {
        boolean z17 = x8.f182599a;
        SystemClock.elapsedRealtime();
        Semaphore semaphore = this.f270886m;
        semaphore.availablePermits();
        Objects.toString(Thread.currentThread());
        if (z16) {
            Objects.toString(Thread.currentThread());
            semaphore.acquire();
        } else {
            Objects.toString(Thread.currentThread());
            semaphore.release();
        }
        semaphore.availablePermits();
        Objects.toString(Thread.currentThread());
    }

    public abstract void e();
}
