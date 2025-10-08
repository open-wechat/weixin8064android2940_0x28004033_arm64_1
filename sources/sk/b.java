package sk;

import android.media.AudioTrack;
import com.tencent.mm.sdk.platformtools.m2;
import ok.d;
import rk.j;

/* loaded from: classes13.dex */
public class b extends a {

    /* renamed from: p, reason: collision with root package name */
    public Thread f356928p;

    @Override // sk.a
    public void b() throws IllegalStateException {
        AudioTrack audioTrack = this.f356916a;
        if (audioTrack != null) {
            int state = audioTrack.getState();
            int playState = audioTrack.getPlayState();
            if (state == 1 && playState == 3) {
                try {
                    audioTrack.pause();
                    int playbackHeadPosition = audioTrack.getPlaybackHeadPosition();
                    this.f356925j = playbackHeadPosition;
                    Object[] objArr = {Integer.valueOf(playbackHeadPosition)};
                    int i16 = uk.b.f373543a;
                    m2.j("MicroMsg.Mix.AudioPcmStaticPlayComponent", "pause startPos :%d", objArr);
                    Thread thread = this.f356928p;
                    if (thread != null) {
                        thread.interrupt();
                    }
                } catch (Exception e16) {
                    int i17 = uk.b.f373543a;
                    m2.n("MicroMsg.Mix.AudioPcmStaticPlayComponent", e16, "pause", new Object[0]);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // sk.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(byte[] r15) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sk.b.c(byte[]):void");
    }

    @Override // sk.a
    public void d() throws IllegalStateException, InterruptedException {
        long j16;
        Object[] objArr = {Integer.valueOf(a.f356914n.get()), Integer.valueOf(a.f356913m.get())};
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioPcmStaticPlayComponent", "playFlush play_count:%d, fail_count:%d", objArr);
        if (this.f356916a != null) {
            j jVar = this.f356924i;
            if (jVar != null) {
                ((d) jVar).v();
            }
            AudioTrack audioTrack = this.f356916a;
            if (audioTrack.getState() == 2) {
                byte[] bArr = this.f356917b;
                if (audioTrack.write(bArr, 0, bArr.length) <= 0) {
                    m2.e("MicroMsg.Mix.AudioPcmStaticPlayComponent", "AudioTrack write fail, should write length:%d", Integer.valueOf(this.f356917b.length));
                    ((d) this.f356924i).m(708);
                    return;
                }
            }
            if (audioTrack.getState() == 1) {
                audioTrack.reloadStaticData();
                h(this.f356922g);
                audioTrack.play();
                this.f356928p = Thread.currentThread();
                try {
                    long j17 = this.f356923h.f290808d;
                    if (j17 <= 0) {
                        j16 = 2000;
                    } else {
                        j16 = j17 + (j17 < 1000 ? 240L : 120L);
                    }
                    Thread.sleep(j16);
                } catch (Exception unused) {
                    m2.e("MicroMsg.Mix.AudioPcmStaticPlayComponent", "play Thread.sleep", null);
                }
            }
        }
    }

    @Override // sk.a
    public void f() throws IllegalStateException {
        super.f();
        e();
        this.f356928p = null;
    }

    @Override // sk.a
    public void g() throws IllegalStateException, InterruptedException {
        long j16;
        AudioTrack audioTrack = this.f356916a;
        if (audioTrack == null || audioTrack.getState() != 1) {
            return;
        }
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioPcmStaticPlayComponent", "resume", null);
        j jVar = this.f356924i;
        if (jVar != null) {
            ((d) jVar).v();
        }
        try {
            float f16 = this.f356927l;
            audioTrack.setStereoVolume(f16, f16);
        } catch (IllegalStateException e16) {
            m2.n("MicroMsg.Mix.AudioPcmStaticPlayComponent", e16, "setStereoVolume", new Object[0]);
        }
        m2.j("MicroMsg.Mix.AudioPcmStaticPlayComponent", "play startPos:%d", Integer.valueOf(this.f356925j));
        audioTrack.setPlaybackHeadPosition(this.f356925j);
        audioTrack.play();
        try {
            long j17 = this.f356923h.f290808d;
            if (j17 <= 0) {
                j16 = 2000;
            } else {
                j16 = j17 + (j17 < 1000 ? 240L : 120L);
            }
            Thread.sleep(j16);
        } catch (Exception unused) {
            m2.e("MicroMsg.Mix.AudioPcmStaticPlayComponent", "play Thread.sleep", null);
        }
    }
}
