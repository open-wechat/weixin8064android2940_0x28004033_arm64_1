package org.webrtc;

import android.os.SystemClock;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0006\u0010\b\u001a\u00020\u0004J\u0006\u0010\t\u001a\u00020\u0004J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0016\u0010\u0011R\u0016\u0010\u0017\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0018\u0010\u000fR\u0014\u0010\u0019\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0019\u0010\u000f\u00a8\u0006\u001d"}, d2 = {"Lorg/webrtc/PerformanceInspector;", "", "", "resetAll", "Loh5/f0;", "reset", "", "currentTicks", "notifyAnimationFrameStart", "onBackground", "Lorg/webrtc/PerformanceStatistics;", "performance", "flush", "Ljava/util/concurrent/atomic/AtomicInteger;", "frameCounter", "Ljava/util/concurrent/atomic/AtomicInteger;", "lastFrameTick", "J", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "frameTimeRecords", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "lastNFrameTimeTotal", "frameTimeTotal", "jankFrameTimeTotal", "jank", "bigJank", "<init>", "()V", "Companion", "libmmwebrtc_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes13.dex */
public final class PerformanceInspector {
    public static final double BigJankFrameCheckTime = 125.0d;
    public static final int JankCheckFrameCount = 3;
    public static final double JankFrameCheckTime = 83.33333333333333d;
    public static final String TAG = "WebRTC.PerformanceInspector";
    private long frameTimeTotal;
    private long jankFrameTimeTotal;
    private long lastFrameTick;
    private long lastNFrameTimeTotal;
    private final AtomicInteger frameCounter = new AtomicInteger(-1);
    private final ConcurrentLinkedQueue<Long> frameTimeRecords = new ConcurrentLinkedQueue<>();
    private final AtomicInteger jank = new AtomicInteger(0);
    private final AtomicInteger bigJank = new AtomicInteger(0);

    private final long currentTicks() {
        return SystemClock.elapsedRealtime();
    }

    private final void reset(boolean z16) {
        this.frameTimeTotal = 0L;
        this.jankFrameTimeTotal = 0L;
        this.jank.set(0);
        this.bigJank.set(0);
        if (z16) {
            this.frameCounter.set(-1);
            this.lastNFrameTimeTotal = 0L;
            this.lastFrameTick = 0L;
            this.frameTimeRecords.clear();
        }
    }

    public final void flush(PerformanceStatistics performance) {
        o.g(performance, "performance");
        performance.jank = this.jank.get();
        performance.bigJank = this.bigJank.get();
        long j16 = this.frameTimeTotal;
        performance.stutter = j16 > 0 ? this.jankFrameTimeTotal / j16 : 0.0d;
        reset(false);
    }

    public final void notifyAnimationFrameStart() {
        long jCurrentTicks = currentTicks();
        if (this.frameCounter.incrementAndGet() == 0) {
            this.lastFrameTick = jCurrentTicks;
            return;
        }
        long j16 = jCurrentTicks - this.lastFrameTick;
        this.frameTimeTotal += j16;
        if (this.frameTimeRecords.size() < 3) {
            this.frameTimeRecords.add(Long.valueOf(j16));
            this.lastNFrameTimeTotal += j16;
        } else {
            if (3 * j16 > 2 * this.lastNFrameTimeTotal) {
                double d16 = j16;
                if (d16 > 83.33333333333333d) {
                    this.jank.getAndIncrement();
                    this.jankFrameTimeTotal += j16;
                }
                if (d16 > 125.0d) {
                    this.bigJank.getAndIncrement();
                }
            }
            Long front = this.frameTimeRecords.remove();
            this.frameTimeRecords.add(Long.valueOf(j16));
            long j17 = this.lastNFrameTimeTotal;
            o.f(front, "front");
            this.lastNFrameTimeTotal = j17 + (j16 - front.longValue());
        }
        this.lastFrameTick = jCurrentTicks;
    }

    public final void onBackground() {
        reset(true);
    }
}
