package com.tencent.mm.libmmwebrtc;

import android.content.Context;
import gl.d4;
import ih0.a;
import ih0.b;
import java.util.Arrays;
import jh0.c;
import jh0.f;
import jh0.i;
import jh0.l;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.webrtc.ContextUtils;
import org.webrtc.Logging;
import org.webrtc.PerformanceStatistics;
import org.webrtc.VideoSink;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 62\u00020\u0001:\u000278B\u000f\u0012\u0006\u00103\u001a\u000202\u00a2\u0006\u0004\b4\u00105J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0011\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0083 J\u0011\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0006H\u0083 J\u0011\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0006H\u0083 J\u0011\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0006H\u0083 J\u0011\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0006H\u0083 J!\u0010\u0012\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0083 J!\u0010\u0014\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0010H\u0083 J\u0019\u0010\u0017\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0083 J\u001e\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006J\u0006\u0010\u001c\u001a\u00020\tJ\u0006\u0010\u001d\u001a\u00020\tJ\u0006\u0010\u001e\u001a\u00020\tJ\u0006\u0010\u001f\u001a\u00020\tJ\u0016\u0010 \u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0010J\u0016\u0010!\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0010J\u000e\u0010\"\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015J\u0006\u0010#\u001a\u00020\u0002J \u0010'\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u0010H\u0017J\u001a\u0010)\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u00102\b\u0010&\u001a\u0004\u0018\u00010(H\u0017J\u001c\u0010+\u001a\u0004\u0018\u00010(2\u0006\u0010%\u001a\u00020(2\b\u0010*\u001a\u0004\u0018\u00010(H\u0017R\"\u0010,\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101\u00a8\u00069"}, d2 = {"Lcom/tencent/mm/libmmwebrtc/MMWebRTCBinding;", "", "", "preCondition", "Lcom/tencent/mm/libmmwebrtc/MMWebRTCBinding$MMWebRTCInitParams;", "params", "", "nativeCreate", "inst", "Loh5/f0;", "nativeOnBackground", "nativeOnSuspend", "nativeOnForeground", "nativeDestroy", "Lorg/webrtc/VideoSink;", "videoSink", "", "videoTrackId", "nativeAddOrUpdateVideoSink", "streamTrackId", "nativeRemoveVideoSink", "Lorg/webrtc/PerformanceStatistics;", "renderStats", "nativeOnRenderStats", "jsEngine", "jsContext", "uvLoop", "create", "enterBackground", "enterForeground", "enterSuspend", "destroy", "addOrUpdateStreamToVideoSink", "removeStreamFromVideoSink", "onRenderStats", "isRunning", d4.COL_ID, "key", "value", "reportIdKey", "", "reportKv", "defaultValue", "getABTest", "mInst", "J", "getMInst", "()J", "setMInst", "(J)V", "Landroid/content/Context;", "ctx", "<init>", "(Landroid/content/Context;)V", "Companion", "ih0/b", "MMWebRTCInitParams", "libmmwebrtc_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes8.dex */
public final class MMWebRTCBinding {
    public static final b Companion = new b(null);
    private static final String TAG = "WR.MMWebRTCBinding";
    private long mInst;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/mm/libmmwebrtc/MMWebRTCBinding$MMWebRTCInitParams;", "", "jsEngine", "", "jsContext", "uvLoop", "(JJJ)V", "getJsContext", "()J", "getJsEngine", "getUvLoop", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libmmwebrtc_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    /* loaded from: classes6.dex */
    public static final /* data */ class MMWebRTCInitParams {
        private final long jsContext;
        private final long jsEngine;
        private final long uvLoop;

        public MMWebRTCInitParams(long j16, long j17, long j18) {
            this.jsEngine = j16;
            this.jsContext = j17;
            this.uvLoop = j18;
        }

        public static /* synthetic */ MMWebRTCInitParams copy$default(MMWebRTCInitParams mMWebRTCInitParams, long j16, long j17, long j18, int i16, Object obj) {
            if ((i16 & 1) != 0) {
                j16 = mMWebRTCInitParams.jsEngine;
            }
            long j19 = j16;
            if ((i16 & 2) != 0) {
                j17 = mMWebRTCInitParams.jsContext;
            }
            long j26 = j17;
            if ((i16 & 4) != 0) {
                j18 = mMWebRTCInitParams.uvLoop;
            }
            return mMWebRTCInitParams.copy(j19, j26, j18);
        }

        /* renamed from: component1, reason: from getter */
        public final long getJsEngine() {
            return this.jsEngine;
        }

        /* renamed from: component2, reason: from getter */
        public final long getJsContext() {
            return this.jsContext;
        }

        /* renamed from: component3, reason: from getter */
        public final long getUvLoop() {
            return this.uvLoop;
        }

        public final MMWebRTCInitParams copy(long jsEngine, long jsContext, long uvLoop) {
            return new MMWebRTCInitParams(jsEngine, jsContext, uvLoop);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MMWebRTCInitParams)) {
                return false;
            }
            MMWebRTCInitParams mMWebRTCInitParams = (MMWebRTCInitParams) other;
            return this.jsEngine == mMWebRTCInitParams.jsEngine && this.jsContext == mMWebRTCInitParams.jsContext && this.uvLoop == mMWebRTCInitParams.uvLoop;
        }

        public final long getJsContext() {
            return this.jsContext;
        }

        public final long getJsEngine() {
            return this.jsEngine;
        }

        public final long getUvLoop() {
            return this.uvLoop;
        }

        public int hashCode() {
            return (((Long.hashCode(this.jsEngine) * 31) + Long.hashCode(this.jsContext)) * 31) + Long.hashCode(this.uvLoop);
        }

        public String toString() {
            return "MMWebRTCInitParams(jsEngine=" + this.jsEngine + ", jsContext=" + this.jsContext + ", uvLoop=" + this.uvLoop + ')';
        }
    }

    public MMWebRTCBinding(Context ctx) {
        o.g(ctx, "ctx");
        ContextUtils.initialize(ctx);
        Logging.injectLoggable(new a(), Logging.Severity.LS_VERBOSE);
        f.f279911a.loadLibrary("mmmedia");
        f.f279911a.loadLibrary("xffmpeg");
        f.f279911a.loadLibrary("mmwebrtc");
    }

    private final native boolean nativeAddOrUpdateVideoSink(long inst, VideoSink videoSink, int videoTrackId);

    private final native long nativeCreate(MMWebRTCInitParams params);

    private final native void nativeDestroy(long j16);

    private final native void nativeOnBackground(long j16);

    private final native void nativeOnForeground(long j16);

    private final native void nativeOnRenderStats(long j16, PerformanceStatistics performanceStatistics);

    private final native void nativeOnSuspend(long j16);

    private final native boolean nativeRemoveVideoSink(long inst, VideoSink videoSink, int streamTrackId);

    private final boolean preCondition() {
        if (this.mInst != 0) {
            return true;
        }
        i.f279912a.i(TAG, "hy: invalid webrtc instance", Arrays.copyOf(new Object[0], 0));
        return false;
    }

    public final boolean addOrUpdateStreamToVideoSink(VideoSink videoSink, int streamTrackId) {
        o.g(videoSink, "videoSink");
        if (preCondition()) {
            return nativeAddOrUpdateVideoSink(this.mInst, videoSink, streamTrackId);
        }
        return false;
    }

    public final void create(long j16, long j17, long j18) {
        long jNativeCreate;
        if (this.mInst == 0) {
            jNativeCreate = nativeCreate(new MMWebRTCInitParams(j16, j17, j18));
        } else {
            Object[] objArr = new Object[0];
            i.f279912a.e(TAG, "hy: already created!!", Arrays.copyOf(objArr, objArr.length));
            jNativeCreate = this.mInst;
        }
        this.mInst = jNativeCreate;
    }

    public final void destroy() {
        if (preCondition()) {
            nativeDestroy(this.mInst);
            this.mInst = 0L;
        }
    }

    public final void enterBackground() {
        if (preCondition()) {
            nativeOnBackground(this.mInst);
        }
    }

    public final void enterForeground() {
        if (preCondition()) {
            nativeOnForeground(this.mInst);
        }
    }

    public final void enterSuspend() {
        if (preCondition()) {
            nativeOnSuspend(this.mInst);
        }
    }

    public String getABTest(String key, String defaultValue) {
        o.g(key, "key");
        return c.f279910a.a(key, defaultValue);
    }

    public final long getMInst() {
        return this.mInst;
    }

    public final boolean isRunning() {
        return this.mInst != 0;
    }

    public final void onRenderStats(PerformanceStatistics renderStats) {
        o.g(renderStats, "renderStats");
        if (preCondition()) {
            nativeOnRenderStats(this.mInst, renderStats);
        }
    }

    public final boolean removeStreamFromVideoSink(VideoSink videoSink, int streamTrackId) {
        o.g(videoSink, "videoSink");
        if (preCondition()) {
            return nativeRemoveVideoSink(this.mInst, videoSink, streamTrackId);
        }
        return false;
    }

    public void reportIdKey(int i16, int i17, int i18) {
        l.f279913a.idKeyReport(i16, i17, i18);
    }

    public void reportKv(int i16, String str) {
        l.f279913a.kvReport(i16, str);
    }

    public final void setMInst(long j16) {
        this.mInst = j16;
    }
}
