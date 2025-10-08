package wk;

import android.media.MediaRecorder;
import android.os.Looper;
import com.tencent.mm.autogen.events.SceneVoiceRcdDataEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

/* loaded from: classes13.dex */
public class n implements v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f392588a;

    public n(t tVar) {
        this.f392588a = tVar;
    }

    @Override // wk.c
    public void a(int i16, int i17) throws IllegalStateException {
        m2.e("MicroMsg.MMAudioRecorder", "onRecError state = %s detailState = %s", Integer.valueOf(i16), Integer.valueOf(i17));
        sn.c cVar = sn.c.AMR;
        t tVar = this.f392588a;
        if (tVar.f392662q == cVar) {
            MediaRecorder mediaRecorder = tVar.f392660o;
            if (mediaRecorder != null) {
                mediaRecorder.reset();
            }
        } else if (tVar.f392663r != s.ERROR) {
            tVar.d();
            tVar.b();
        }
        if (tVar.f392650e != null) {
            new q3(Looper.getMainLooper()).post(new m(this));
        }
    }

    @Override // wk.c
    public void b(byte[] data, int i16) {
        boolean z16;
        boolean z17;
        sn.c cVar;
        m2.j("MicroMsg.MMAudioRecorder", "onRecPcmDataReady, markStop: %s", Boolean.valueOf(this.f392588a.f392656k));
        t tVar = this.f392588a;
        if (tVar.f392663r == s.STOPPED && !tVar.f392656k) {
            m2.s("MicroMsg.MMAudioRecorder", "recorder has been stopped", null);
            return;
        }
        Integer[] numArr = zk.a.f445361a;
        kotlin.jvm.internal.o.g(data, "data");
        int i17 = zk.a.f445363c + 1;
        zk.a.f445363c = i17;
        if (i17 % 200 == 0 && i16 != 0) {
            int i18 = i16 / 2;
            short[] sArr = new short[i18];
            for (int i19 = 0; i19 < i18; i19++) {
                int i26 = i19 * 2;
                sArr[i19] = (short) (((data[i26 + 1] & 255) << 8) | (data[i26] & 255));
            }
            double d16 = 0.0d;
            for (int i27 = 0; i27 < i18; i27++) {
                short s16 = sArr[i27];
                d16 += s16 * s16;
            }
            double dSqrt = Math.sqrt(d16 / i18);
            if (dSqrt < 50.0d) {
                Integer[] numArr2 = zk.a.f445361a;
                numArr2[0] = Integer.valueOf(numArr2[0].intValue() + 1);
            } else if (dSqrt < 300.0d) {
                Integer[] numArr3 = zk.a.f445361a;
                numArr3[1] = Integer.valueOf(numArr3[1].intValue() + 1);
            } else if (dSqrt < 2000.0d) {
                Integer[] numArr4 = zk.a.f445361a;
                numArr4[2] = Integer.valueOf(numArr4[2].intValue() + 1);
            } else {
                Integer[] numArr5 = zk.a.f445361a;
                numArr5[3] = Integer.valueOf(numArr5[3].intValue() + 1);
            }
            zk.a.f445362b++;
        }
        Object obj = t.f392645y;
        synchronized (obj) {
            z16 = this.f392588a.f392656k;
        }
        if (z16) {
            synchronized (t.f392644x) {
                if (this.f392588a.f392661p != null) {
                    m2.j("MicroMsg.MMAudioRecorder", "do stop pcm recorder, last frame data: %s, read: %s", data, Integer.valueOf(i16));
                    this.f392588a.f392661p.l();
                    t tVar2 = this.f392588a;
                    tVar2.f392661p.f392697y = null;
                    tVar2.f392661p = null;
                    z17 = true;
                } else {
                    m2.j("MicroMsg.MMAudioRecorder", "stop now, but recorder is null", null);
                    z17 = false;
                }
            }
            synchronized (obj) {
                this.f392588a.f392656k = false;
                m2.j("MicroMsg.MMAudioRecorder", "stop finish notify", null);
                try {
                    obj.notifyAll();
                } catch (Exception e16) {
                    m2.n("MicroMsg.MMAudioRecorder", e16, "", new Object[0]);
                }
            }
        } else {
            z17 = false;
        }
        long j16 = this.f392588a.f392654i;
        boolean z18 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis() - j16;
        long j17 = this.f392588a.f392653h;
        if (j17 > 0 && jCurrentTimeMillis > j17) {
            m2.s("MicroMsg.MMAudioRecorder", "Stop now ! expire duration ms:" + jCurrentTimeMillis, null);
            new q3(Looper.getMainLooper()).post(new k(this));
            return;
        }
        m2.j("MicroMsg.MMAudioRecorder", "read :" + i16 + " time: " + this.f392588a.f392666u.a() + " dataReadedCnt: " + this.f392588a.f392655j, null);
        if (i16 < 0) {
            if (this.f392588a.f392663r == s.STOPPED) {
                m2.s("MicroMsg.MMAudioRecorder", "recorder has been stopped", null);
                return;
            } else {
                new q3(Looper.getMainLooper()).post(new l(this));
                return;
            }
        }
        m2.j("MicroMsg.MMAudioRecorder", "publish SceneVoiceRcdDataEvent, buf.len %d, len: %d.", Integer.valueOf(data.length), Integer.valueOf(i16));
        SceneVoiceRcdDataEvent sceneVoiceRcdDataEvent = new SceneVoiceRcdDataEvent();
        sceneVoiceRcdDataEvent.f52086g.f212655a = Arrays.copyOf(data, data.length);
        sceneVoiceRcdDataEvent.f52086g.f212656b = i16;
        sceneVoiceRcdDataEvent.e();
        t tVar3 = this.f392588a;
        tVar3.f392655j += i16;
        synchronized (tVar3.f392648c) {
            t tVar4 = this.f392588a;
            if (tVar4.f392651f == null && (((cVar = tVar4.f392662q) == sn.c.PCM || cVar == sn.c.SILK) && tVar4.f392652g != null && tVar4.f392659n)) {
                tVar4.f392651f = new uv0.f();
                t tVar5 = this.f392588a;
                tVar5.f392651f.c(tVar5.f392657l, 1, 16);
            }
            uv0.f fVar = this.f392588a.f392651f;
            if (fVar != null) {
                BlockingQueue blockingQueue = fVar.f376202e;
                ((ArrayBlockingQueue) blockingQueue).size();
                if (data.length > 0) {
                    ((ArrayBlockingQueue) blockingQueue).add(new h0(data, data.length));
                }
            }
            t tVar6 = this.f392588a;
            if (tVar6.f392662q == sn.c.SILK) {
                if (tVar6.f392649d == null) {
                    tVar6.f392649d = new bl.f(tVar6.f392657l, tVar6.f392658m);
                    t tVar7 = this.f392588a;
                    tVar7.f392649d.b(tVar7.f392647b);
                }
                c(data, i16);
                this.f392588a.f392649d.g(data, i16, z17);
                return;
            }
            if (tVar6.f392657l == 16000) {
                int i28 = i16 % 4;
                if (i28 != 0) {
                    i16 -= i28;
                }
                if (i16 <= 0) {
                    data = null;
                } else {
                    int i29 = i16 / 2;
                    byte[] bArr = new byte[i29];
                    for (int i36 = 0; i36 < i29; i36 += 2) {
                        int i37 = i36 * 2;
                        bArr[i36] = data[i37];
                        bArr[i36 + 1] = data[i37 + 1];
                    }
                    data = bArr;
                }
                i16 = data.length;
            }
            c(data, i16);
        }
    }

    public final void c(byte[] bArr, int i16) {
        for (int i17 = 0; i17 < i16 / 2; i17++) {
            int i18 = i17 * 2;
            short s16 = (short) ((bArr[i18 + 1] << 8) | (bArr[i18] & 255));
            t tVar = this.f392588a;
            if (s16 > tVar.f392646a) {
                tVar.f392646a = s16;
            }
        }
    }
}
