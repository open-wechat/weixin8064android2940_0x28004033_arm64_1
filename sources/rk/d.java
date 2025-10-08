package rk;

import android.media.AudioTrack;
import android.os.Process;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayDeque;
import java.util.Arrays;

/* loaded from: classes13.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f346683d;

    public d(h hVar) {
        this.f346683d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalStateException, SecurityException, IllegalArgumentException {
        AudioTrack audioTrack;
        kk.b bVar;
        int iWrite;
        Process.setThreadPriority(-19);
        if (this.f346683d.f346692d.get()) {
            int i16 = uk.b.f373543a;
            m2.e("MicroMsg.Mix.AudioMixPlayerImpl", "stop and exit", null);
            return;
        }
        h hVar = this.f346683d;
        if (hVar.f346689a == null) {
            h.a(hVar);
        }
        int i17 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioMixPlayerImpl", "playback start", null);
        while (true) {
            if (this.f346683d.f346692d.get()) {
                break;
            }
            h hVar2 = this.f346683d;
            synchronized (hVar2.f346694f) {
                while (hVar2.f346691c.get() && !hVar2.f346692d.get()) {
                    int i18 = uk.b.f373543a;
                    m2.j("MicroMsg.Mix.AudioMixPlayerImpl", "waitPlay", null);
                    try {
                        hVar2.f346694f.wait();
                    } catch (Exception e16) {
                        m2.n("MicroMsg.Mix.AudioMixPlayerImpl", e16, "waitPlay", new Object[0]);
                    }
                }
            }
            if (this.f346683d.f346692d.get()) {
                m2.e("MicroMsg.Mix.AudioMixPlayerImpl", "playback break", null);
                break;
            }
            h hVar3 = this.f346683d;
            synchronized (hVar3.f346694f) {
                while (true) {
                    if ((((ArrayDeque) hVar3.f346693e).size() != 0 && !hVar3.f346691c.get()) || hVar3.f346692d.get()) {
                        break;
                    }
                    try {
                        int i19 = uk.b.f373543a;
                        m2.j("MicroMsg.Mix.AudioMixPlayerImpl", "wait play", null);
                        hVar3.o(0.0f, 0.0f);
                        AudioTrack audioTrack2 = hVar3.f346689a;
                        if (audioTrack2 != null && audioTrack2.getPlayState() == 3) {
                            hVar3.f346689a.stop();
                        }
                        hVar3.f346694f.wait();
                        hVar3.f346712x = 0;
                    } catch (InterruptedException e17) {
                        int i26 = uk.b.f373543a;
                        m2.n("MicroMsg.Mix.AudioMixPlayerImpl", e17, "waitPlay", new Object[0]);
                    }
                }
                bVar = (kk.b) ((ArrayDeque) hVar3.f346693e).poll();
                hVar3.f346694f.notifyAll();
            }
            if (bVar != null) {
                byte[] bArr = bVar.f290803c;
                h hVar4 = this.f346683d;
                if (hVar4.f346689a == null) {
                    h.a(hVar4);
                }
                if (bArr != null && bArr.length > 0) {
                    AudioTrack audioTrack3 = this.f346683d.f346689a;
                    if (audioTrack3 != null && (audioTrack3.getPlayState() == 1 || this.f346683d.f346689a.getPlayState() == 2)) {
                        this.f346683d.f346689a.play();
                    }
                    h.b(this.f346683d, bVar);
                    h hVar5 = this.f346683d;
                    hVar5.f346712x++;
                    hVar5.k(bVar);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    h hVar6 = this.f346683d;
                    if (hVar6.f346689a != null) {
                        if (hVar6.f346697i.f337706e.get()) {
                            m2.j("MicroMsg.Mix.AudioMixPlayerImpl", "isMute", null);
                            this.f346683d.f346689a.setStereoVolume(0.0f, 0.0f);
                        } else {
                            this.f346683d.f346689a.setStereoVolume(1.0f, 1.0f);
                        }
                        iWrite = this.f346683d.f346689a.write(bArr, 0, bArr.length);
                    } else {
                        iWrite = 0;
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (jCurrentTimeMillis2 > 100) {
                        m2.e("MicroMsg.Mix.AudioMixPlayerImpl", "write audio track after writeSize:%d, time:%d, writeCount:%d", Integer.valueOf(iWrite), Long.valueOf(jCurrentTimeMillis2), Integer.valueOf(this.f346683d.f346712x));
                    }
                    if (iWrite < 0) {
                        m2.e("MicroMsg.Mix.AudioMixPlayerImpl", "write audio track buffer failed, Size:%d", Integer.valueOf(iWrite));
                    }
                    if (((ArrayDeque) this.f346683d.f346693e).size() == 0) {
                        byte[] bArr2 = this.f346683d.f346709u;
                        bArr2[0] = bArr[bArr.length - 2];
                        bArr2[1] = bArr[bArr.length - 1];
                    }
                }
                if (lk.f.f298507b == null) {
                    synchronized (lk.f.class) {
                        if (lk.f.f298507b == null) {
                            lk.f.f298507b = new lk.f();
                        }
                    }
                }
                lk.f fVar = lk.f.f298507b;
                synchronized (fVar) {
                    if (bVar.f290803c != null) {
                        bVar.f290802b = 0;
                        bVar.f290801a = 0;
                        bVar.f290804d.clear();
                        byte[] bArr3 = bVar.f290803c;
                        Arrays.fill(bArr3, 0, bArr3.length, (byte) 0);
                        fVar.f298508a.add(0, bVar);
                    }
                }
            }
        }
        h hVar7 = this.f346683d;
        synchronized (hVar7) {
            try {
                audioTrack = hVar7.f346689a;
            } catch (Exception e18) {
                int i27 = uk.b.f373543a;
                m2.n("MicroMsg.Mix.AudioMixPlayerImpl", e18, "releaseAudioTrack", new Object[0]);
            }
            if (audioTrack != null) {
                audioTrack.flush();
                hVar7.f346689a.stop();
                hVar7.f346689a.release();
                hVar7.f346689a = null;
            }
        }
        m2.j("MicroMsg.Mix.AudioMixPlayerImpl", "release AudioTrack and exit playback thread id:%d", Long.valueOf(Thread.currentThread().getId()));
    }
}
