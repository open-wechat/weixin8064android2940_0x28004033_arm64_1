package com.tencent.mm.modelvideoh265toh264;

import android.os.Process;
import android.os.SystemClock;
import com.tencent.mm.plugin.mmsight.segment.MP4MuxerJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class q extends de5.b {

    /* renamed from: e */
    public volatile int f67602e;

    /* renamed from: f */
    public int f67603f;

    /* renamed from: g */
    public boolean f67604g;

    /* renamed from: h */
    public final Object f67605h = new Object();

    public q(r rVar, n nVar) {
    }

    @Override // de5.g
    public String getKey() {
        return "MediaCodecFFMpegTranscoder_Encoder";
    }

    @Override // java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        if (this.f67603f == -1) {
            this.f67603f = Process.myTid();
            Process.setThreadPriority(Process.myTid(), -2);
            m2.j("MicroMsg.VideoTranscoder", "encodeTid: %s", Integer.valueOf(this.f67603f));
        }
        this.f67602e = 0;
        synchronized (this.f67605h) {
            while (!this.f67604g) {
                boolean z16 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                m2.j("MicroMsg.VideoTranscoder", "try trigger encode", null);
                int iTriggerEncodeForSegmentLock = MP4MuxerJNI.triggerEncodeForSegmentLock(Math.max(0, this.f67602e), false);
                m2.j("MicroMsg.VideoTranscoder", "ing: trigger encode use %dms, Encode index[%d, %d), threadId: %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Integer.valueOf(this.f67602e), Integer.valueOf(iTriggerEncodeForSegmentLock), Long.valueOf(Thread.currentThread().getId()));
                if (iTriggerEncodeForSegmentLock == this.f67602e) {
                    try {
                        Thread.sleep(5L);
                    } catch (Exception unused) {
                        m2.e("MicroMsg.VideoTranscoder", "thread sleep error", null);
                    }
                }
                this.f67602e = iTriggerEncodeForSegmentLock;
            }
            boolean z17 = x8.f182599a;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            this.f67602e = MP4MuxerJNI.triggerEncodeForSegmentLock(this.f67602e, true);
            m2.j("MicroMsg.VideoTranscoder", "end: trigger encode use %dms, curEncode index %d, threadId: %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2), Integer.valueOf(this.f67602e), Long.valueOf(Thread.currentThread().getId()));
        }
    }
}
