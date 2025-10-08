package x63;

import android.os.Process;
import android.os.SystemClock;
import com.tencent.mm.plugin.mmsight.segment.MP4MuxerJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class n extends de5.b {

    /* renamed from: e, reason: collision with root package name */
    public volatile int f421114e;

    /* renamed from: f, reason: collision with root package name */
    public int f421115f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f421116g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f421117h = new Object();

    public n(o oVar, m mVar) {
    }

    @Override // de5.g
    public String getKey() {
        return "MediaCodecFFMpegTranscoder_Encoder";
    }

    @Override // java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        if (this.f421115f == -1) {
            this.f421115f = Process.myTid();
            Process.setThreadPriority(Process.myTid(), -2);
            m2.j("MicroMsg.MMSightRemuxX264Encoder", "encodeTid: %s", Integer.valueOf(this.f421115f));
        }
        this.f421114e = 0;
        synchronized (this.f421117h) {
            while (!this.f421116g) {
                boolean z16 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                m2.j("MicroMsg.MMSightRemuxX264Encoder", "try trigger encode", null);
                int iTriggerEncodeForSegmentLock = MP4MuxerJNI.triggerEncodeForSegmentLock(Math.max(0, this.f421114e), false);
                m2.j("MicroMsg.MMSightRemuxX264Encoder", "ing: trigger encode use %dms, Encode index[%d, %d), threadId: %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Integer.valueOf(this.f421114e), Integer.valueOf(iTriggerEncodeForSegmentLock), Long.valueOf(Thread.currentThread().getId()));
                if (iTriggerEncodeForSegmentLock == this.f421114e) {
                    try {
                        Thread.sleep(10L);
                    } catch (Exception unused) {
                        m2.e("MicroMsg.MMSightRemuxX264Encoder", "thread sleep error", null);
                    }
                }
                this.f421114e = iTriggerEncodeForSegmentLock;
            }
            boolean z17 = x8.f182599a;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            this.f421114e = MP4MuxerJNI.triggerEncodeForSegmentLock(this.f421114e, true);
            m2.j("MicroMsg.MMSightRemuxX264Encoder", "end: trigger encode use %dms, curEncode index %d, threadId: %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2), Integer.valueOf(this.f421114e), Long.valueOf(Thread.currentThread().getId()));
        }
    }
}
