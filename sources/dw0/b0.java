package dw0;

import android.media.AudioTrack;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import com.tencent.mm.modelvoice.MediaRecorder;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.Future;
import yy0.o1;

/* loaded from: classes13.dex */
public class b0 extends de5.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f216559e;

    public b0(e0 e0Var, y yVar) {
        this.f216559e = e0Var;
    }

    @Override // de5.g
    public String getKey() {
        return "SilkPlayer_play_" + this.f216559e.f216590m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() throws IllegalStateException, InterruptedException, SecurityException, IllegalArgumentException {
        AudioTrack audioTrack;
        int notificationMarkerPosition;
        int minBufferSize;
        e0 e0Var;
        int i16;
        int iWrite;
        int i17 = 3;
        try {
            Process.setThreadPriority(-16);
            int minBufferSize2 = AudioTrack.getMinBufferSize(this.f216559e.f216585h, 2, 2) * 2;
            byte[] bArr = new byte[minBufferSize2];
            int i18 = (short) ((this.f216559e.f216585h * 20) / 1000);
            short[] sArr = new short[i18];
            m2.j("MicroMsg.SilkPlayer", "Thread start", null);
            while (true) {
                if (this.f216559e.f216587j != 1 && this.f216559e.f216587j != 2) {
                    break;
                }
                synchronized (e0.I) {
                    try {
                        int i19 = e0.K;
                        int i26 = this.f216559e.f216590m;
                        if (i19 != i26) {
                            m2.j("MicroMsg.SilkPlayer", "[%d] diff id, useDeocder: %d", Integer.valueOf(i26), Integer.valueOf(e0.K));
                            e0.j(this.f216559e);
                            if (this.f216559e.f216588k > i17) {
                                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(161L, 17L, 1L, false);
                            }
                            e0 e0Var2 = this.f216559e;
                            e0Var2.D(e0Var2.f216586i);
                        }
                    } finally {
                    }
                }
                while (this.f216559e.f216589l) {
                    Thread.sleep(20L);
                }
                e0 e0Var3 = this.f216559e;
                if (e0Var3.f216597t != null) {
                    yk.a aVar = e0Var3.f216593p;
                    if (aVar != null) {
                        aVar.a(i18, bArr);
                    }
                    int iSilkDoDec = 0;
                    while (true) {
                        long j16 = this.f216559e.f216600w;
                        e0Var = this.f216559e;
                        if (j16 < e0Var.f216591n || iSilkDoDec < 0 || e0Var.f216602y) {
                            break;
                        }
                        iSilkDoDec = MediaRecorder.SilkDoDec(bArr, i18, e0Var.f216597t.f216731a);
                        if (iSilkDoDec > 0) {
                            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(minBufferSize2);
                            byteBufferAllocate.put(bArr);
                            byteBufferAllocate.position(0);
                            e0.m(this.f216559e);
                            ((ArrayList) this.f216559e.f216603z).add(byteBufferAllocate);
                        } else if (iSilkDoDec == 0) {
                            this.f216559e.f216602y = true;
                        }
                    }
                    long j17 = e0Var.f216600w;
                    e0 e0Var4 = this.f216559e;
                    if (j17 >= e0Var4.f216591n || iSilkDoDec < 0 || ((ArrayList) e0Var4.f216603z).size() <= this.f216559e.f216600w) {
                        i16 = iSilkDoDec;
                    } else {
                        ByteBuffer byteBuffer = (ByteBuffer) ((ArrayList) this.f216559e.f216603z).get((int) this.f216559e.f216600w);
                        byteBuffer.position(0);
                        byteBuffer.get(bArr);
                        i16 = 1;
                    }
                    if (i16 < 0) {
                        this.f216559e.f216587j = 0;
                        e0 e0Var5 = this.f216559e;
                        if (e0Var5.D != null) {
                            e0Var5.D.d();
                            if (this.f216559e.D.h() > 0) {
                                int iWrite2 = this.f216559e.f216578a.write(sArr, 0, this.f216559e.D.g(sArr, i18));
                                if (iWrite2 <= 0) {
                                    m2.s("MicroMsg.SilkPlayer", "playing done: write ret %d", Integer.valueOf(iWrite2));
                                } else {
                                    this.f216559e.H += iWrite2 * 2;
                                }
                            }
                        }
                        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                        g0Var.idkeyStat(161L, 0L, 1L, false);
                        g0Var.idkeyStat(161L, 4L, 1L, false);
                        m2.e("MicroMsg.SilkPlayer", "[%d] SilkDoDec failed: %d", Integer.valueOf(this.f216559e.f216590m), Integer.valueOf(i16));
                        if (this.f216559e.f216592o != null && o1.H) {
                            this.f216559e.f216592o.a();
                        }
                    } else {
                        if (o1.H) {
                            e0 e0Var6 = this.f216559e;
                            if (e0Var6.f216592o != null) {
                                e0Var6.f216592o.b(bArr, i18 * 2);
                            }
                        }
                        try {
                            if (this.f216559e.f216601x) {
                                this.f216559e.f216578a.pause();
                                this.f216559e.f216578a.flush();
                                this.f216559e.f216578a.play();
                                m2.i("MicroMsg.SilkPlayer", "seek flush audioTrack");
                            }
                            if (this.f216559e.D != null) {
                                this.f216559e.D.i(bArr, i18 * 2);
                                iWrite = this.f216559e.f216578a.write(sArr, 0, this.f216559e.D.g(sArr, i18)) * 2;
                            } else {
                                iWrite = this.f216559e.f216578a.write(bArr, 0, i18 * 2);
                            }
                            if (iWrite <= 0) {
                                m2.s("MicroMsg.SilkPlayer", "playing: write ret %d", Integer.valueOf(iWrite));
                            } else {
                                this.f216559e.H += iWrite;
                            }
                            if (this.f216559e.f216598u != null && !this.f216559e.f216601x) {
                                ((vk.b) this.f216559e.f216598u).a(this.f216559e.f216600w * 20);
                            }
                            e0.x(this.f216559e);
                            synchronized (this.f216559e.f216599v) {
                                e0.l(this.f216559e);
                                this.f216559e.f216601x = false;
                            }
                        } catch (Exception e16) {
                            m2.e("MicroMsg.SilkPlayer", "write audio track failed: %s", e16.getMessage());
                            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                            g0Var2.idkeyStat(161L, 0L, 1L, false);
                            g0Var2.idkeyStat(161L, 5L, 1L, false);
                        }
                        if (i16 == 0) {
                            this.f216559e.f216587j = 4;
                            m2.j("MicroMsg.SilkPlayer", "[%d] play completed", Integer.valueOf(this.f216559e.f216590m));
                            if (this.f216559e.f216592o != null && o1.H) {
                                this.f216559e.f216592o.a();
                                x3.h(new c0(this));
                            }
                        } else if (this.f216559e.f216587j == 2) {
                            this.f216559e.getClass();
                            synchronized ("") {
                                try {
                                    m2.i("MicroMsg.SilkPlayer", "before mOk.notify");
                                    this.f216559e.getClass();
                                    "".notifyAll();
                                    m2.i("MicroMsg.SilkPlayer", "after mOk.notify");
                                } catch (Exception e17) {
                                    m2.e("MicroMsg.SilkPlayer", "exception:%s", x8.M1(e17));
                                }
                            }
                            this.f216559e.getClass();
                            synchronized ("") {
                                try {
                                    m2.i("MicroMsg.SilkPlayer", "before mpause.wait");
                                    this.f216559e.getClass();
                                    "".wait();
                                    m2.i("MicroMsg.SilkPlayer", "after mpause.wait");
                                } catch (Exception e18) {
                                    m2.e("MicroMsg.SilkPlayer", "exception:%s", x8.M1(e18));
                                }
                            }
                        } else {
                            this.f216559e.getClass();
                            synchronized ("") {
                                try {
                                    this.f216559e.getClass();
                                    "".notifyAll();
                                } catch (Exception e19) {
                                    m2.e("MicroMsg.SilkPlayer", "exception:%s", x8.M1(e19));
                                }
                            }
                        }
                    }
                } else {
                    e0Var3.f216587j = 0;
                    m2.e("MicroMsg.SilkPlayer", "[%d] SilkDoDec failed. data == null ", Integer.valueOf(this.f216559e.f216590m));
                    bl.c cVar = this.f216559e.f216592o;
                    if (cVar != null && o1.H) {
                        cVar.a();
                    }
                }
                i17 = 3;
            }
        } catch (Exception e26) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(161L, 0L, 1L, false);
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.SilkPlayer", "exception:%s", c4.c(e26));
            MediaPlayer.OnErrorListener onErrorListener = this.f216559e.F;
            if (onErrorListener != null) {
                ((z) onErrorListener).onError(null, 0, 0);
            }
            this.f216559e.f216587j = 0;
            Runnable runnable = new Runnable() { // from class: dw0.b0$$a
                @Override // java.lang.Runnable
                public final void run() {
                    v vVar;
                    b0 b0Var = this.f216560d;
                    b0Var.getClass();
                    synchronized (e0.I) {
                        try {
                            int i27 = e0.K;
                            e0 e0Var7 = b0Var.f216559e;
                            if (i27 == e0Var7.f216590m && (vVar = e0Var7.f216597t) != null) {
                                MediaRecorder.SilkDecUnInit(vVar.f216731a);
                                m2.j("MicroMsg.SilkPlayer", "[%d] SilkDecUnInit", Integer.valueOf(b0Var.f216559e.f216590m));
                                e0.K = -1;
                                b0Var.f216559e.f216588k = 0;
                            }
                        } catch (Throwable th6) {
                            throw th6;
                        }
                    }
                    if (b0Var.f216559e.f216587j != 3) {
                        wk.e eVar = b0Var.f216559e.f216582e;
                        if (eVar != null) {
                            eVar.onCompletion();
                        }
                        MediaPlayer.OnCompletionListener onCompletionListener = b0Var.f216559e.E;
                        if (onCompletionListener != null) {
                            ((y) onCompletionListener).onCompletion(null);
                            return;
                        }
                        return;
                    }
                    if (b0Var.f216559e.f216578a != null) {
                        m2.j("MicroMsg.SilkPlayer", "mAudioTrack.stop()", null);
                        try {
                            b0Var.f216559e.I();
                        } catch (Exception e27) {
                            m2.e("MicroMsg.SilkPlayer", "mAudioTrack.stop() error: %s", e27.getMessage());
                        }
                    }
                }
            };
            e0 e0Var7 = this.f216559e;
            if (!e0Var7.A || e0Var7.f216587j == 3 || (audioTrack = this.f216559e.f216578a) == null || audioTrack.getPlayState() != 3) {
                m2.j("MicroMsg.SilkPlayer", "complete", null);
                runnable.run();
                return;
            }
            m2.j("MicroMsg.SilkPlayer", "delay complete", null);
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_silk_player_use_sleep, 0) == 1) {
                m2.j("MicroMsg.SilkPlayer", "stop use old sleep 1000", null);
                Future future = this.f216559e.G;
                if (future != null && !future.isDone()) {
                    m2.e("MicroMsg.SilkPlayer", "has uncomplete task", null);
                }
                this.f216559e.G = ((rd5.t0) rd5.t0.f344539d).j(runnable, 1000L);
                return;
            }
            if (this.f216559e.f216578a.getPlaybackHeadPosition() >= this.f216559e.H / 2) {
                m2.j("MicroMsg.SilkPlayer", "audioTrackHeadPosition %d writtenBytes %d, just invoke oncomp", Integer.valueOf(this.f216559e.f216578a.getPlaybackHeadPosition()), Integer.valueOf(this.f216559e.H));
                Future future2 = this.f216559e.G;
                if (future2 != null && !future2.isDone()) {
                    m2.e("MicroMsg.SilkPlayer", "has uncomplete task", null);
                }
                e0 e0Var8 = this.f216559e;
                rd5.t0 t0Var = (rd5.t0) rd5.t0.f344539d;
                t0Var.getClass();
                e0Var8.G = t0Var.j(runnable, 0L);
                return;
            }
            m2.j("MicroMsg.SilkPlayer", "set setNotificationMarkerPosition %d", Integer.valueOf(this.f216559e.H / 2));
            try {
                e0 e0Var9 = this.f216559e;
                notificationMarkerPosition = e0Var9.f216578a.setNotificationMarkerPosition(e0Var9.H / 2);
            } catch (Exception e27) {
                m2.e("MicroMsg.SilkPlayer", "run: setNotificationMarkerPosition error", e27);
                notificationMarkerPosition = -1;
            }
            if (notificationMarkerPosition < 0) {
                m2.e("MicroMsg.SilkPlayer", "run: setNotificationMarkerPosition error %d", Integer.valueOf(notificationMarkerPosition));
                Future future3 = this.f216559e.G;
                if (future3 != null && !future3.isDone()) {
                    m2.e("MicroMsg.SilkPlayer", "has uncompleted task", null);
                }
                e0 e0Var10 = this.f216559e;
                rd5.t0 t0Var2 = (rd5.t0) rd5.t0.f344539d;
                t0Var2.getClass();
                e0Var10.G = t0Var2.j(runnable, 0L);
                return;
            }
            this.f216559e.B = true;
            this.f216559e.C = runnable;
            try {
                this.f216559e.f216578a.setPlaybackPositionUpdateListener(new d0(this, ((rd5.t0) rd5.t0.f344539d).j(runnable, 5000L), runnable), new Handler(Looper.getMainLooper()));
            } catch (Exception e28) {
                m2.e("MicroMsg.SilkPlayer", "run: setPlaybackPositionUpdateListener error", e28);
            }
            try {
                minBufferSize = this.f216559e.f216578a.getBufferSizeInFrames() * 2;
            } catch (IllegalStateException e29) {
                m2.n("MicroMsg.SilkPlayer", e29, "get buffer size error", new Object[0]);
                e0 e0Var11 = this.f216559e;
                minBufferSize = AudioTrack.getMinBufferSize(e0Var11.f216585h, 2, 2) * e0Var11.f216594q;
            }
            int i27 = this.f216559e.H % minBufferSize;
            if (i27 == 0 || i27 >= minBufferSize) {
                return;
            }
            m2.s("MicroMsg.SilkPlayer", "run: need write empty data %d, %d", Integer.valueOf(i27), Integer.valueOf(minBufferSize));
            try {
                int i28 = minBufferSize - i27;
                m2.j("MicroMsg.SilkPlayer", "run: write ret %d", Integer.valueOf(this.f216559e.f216578a.write(new byte[i28], 0, i28)));
            } catch (Exception e36) {
                m2.e("MicroMsg.SilkPlayer", "run: write error", e36);
            }
        }
    }
}
