package com.luggage.trace;

import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import fb.h;
import gl.d4;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0001\u0018\u0000 -2\u00020\u0001:\u0001-B\u0007\u00a2\u0006\u0004\b+\u0010,J\t\u0010\u0003\u001a\u00020\u0002H\u0082 J\u0011\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0082 J1\u0010\r\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0082 J!\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0082 J!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0082 J!\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0082 J)\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0082 J\u0011\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0082 J\u0019\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u000fH\u0082 J\u0011\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0082 J\u0011\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\u0002H\u0082 J!\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H\u0082 J\u0011\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0082 J\u0006\u0010\u001d\u001a\u00020\u0005J\u0006\u0010\u001e\u001a\u00020\u0005J&\u0010\u001f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nJ\u0016\u0010 \u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007J\u0016\u0010!\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007J\u0016\u0010\"\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007J\u001e\u0010#\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010$\u001a\u00020\u0005J\u000e\u0010%\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u000fJ\u0006\u0010&\u001a\u00020\u0005J\u0006\u0010'\u001a\u00020\u0017J\u0016\u0010(\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002J\u0006\u0010)\u001a\u00020\u0002R\u0016\u0010\u0004\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0004\u0010*\u00a8\u0006."}, d2 = {"Lcom/luggage/trace/TracerJni;", "", "", "nativeInit", "tracerJniPtr", "Loh5/f0;", "nativeRelease", "", "category", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "", "startTime", "endTime", "nativeTraceFrame", "nativeTraceBegin", "", "nativeTraceBegin2", "nativeTraceInstant", "nativeTraceInstantEvent", "nativeTraceEnd", d4.COL_ID, "nativeTraceEnd2", "nativeProfileStart", "Lcom/luggage/trace/ProfileInfo;", "nativeProfileStop", "isolatePtr", "contextPtr", "nativeInitTraceBinding", "nativeGetJsHeapSizeUsed", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "release", "traceFrame", "traceBegin", "traceBegin2", "traceInstant", "traceInstantEvent", "traceEnd", "traceEnd2", "profileStart", "profileStop", "initTraceBinding", "getJsHeapSizeUsed", "J", "<init>", "()V", "Companion", "trace_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes8.dex */
public final class TracerJni {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private long tracerJniPtr;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001J\t\u0010\u0003\u001a\u00020\u0002H\u0086 \u00a8\u0006\u0004"}, d2 = {"Lcom/luggage/trace/TracerJni$Companion;", "", "", "nativeCurrentMicroseconds", "trace_release"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
        public Companion(i iVar) {
        }

        public final native double nativeCurrentMicroseconds();
    }

    static {
        h.f227659a.load("luggage_trace");
    }

    private final native long nativeGetJsHeapSizeUsed(long tracerJniPtr);

    private final native long nativeInit();

    private final native void nativeInitTraceBinding(long j16, long j17, long j18);

    private final native void nativeProfileStart(long j16);

    private final native ProfileInfo nativeProfileStop(long tracerJniPtr);

    private final native void nativeRelease(long j16);

    private final native void nativeTraceBegin(long j16, String str, String str2);

    private final native int nativeTraceBegin2(long tracerJniPtr, String category, String str);

    private final native void nativeTraceEnd(long j16);

    private final native void nativeTraceEnd2(long j16, int i16);

    private final native void nativeTraceFrame(long j16, String str, String str2, double d16, double d17);

    private final native void nativeTraceInstant(long j16, String str, String str2);

    private final native void nativeTraceInstantEvent(long j16, String str, String str2, double d16);

    public final long getJsHeapSizeUsed() {
        return nativeGetJsHeapSizeUsed(this.tracerJniPtr);
    }

    public final void init() {
        this.tracerJniPtr = nativeInit();
    }

    public final void initTraceBinding(long j16, long j17) {
        nativeInitTraceBinding(this.tracerJniPtr, j16, j17);
    }

    public final void profileStart() {
        nativeProfileStart(this.tracerJniPtr);
    }

    public final ProfileInfo profileStop() {
        return nativeProfileStop(this.tracerJniPtr);
    }

    public final void release() {
        nativeRelease(this.tracerJniPtr);
        this.tracerJniPtr = 0L;
    }

    public final void traceBegin(String category, String name) {
        o.g(category, "category");
        o.g(name, "name");
        nativeTraceBegin(this.tracerJniPtr, category, name);
    }

    public final int traceBegin2(String category, String str) {
        o.g(category, "category");
        o.g(str, "name");
        return nativeTraceBegin2(this.tracerJniPtr, category, str);
    }

    public final void traceEnd() {
        nativeTraceEnd(this.tracerJniPtr);
    }

    public final void traceEnd2(int i16) {
        nativeTraceEnd2(this.tracerJniPtr, i16);
    }

    public final void traceFrame(String category, String name, double d16, double d17) {
        o.g(category, "category");
        o.g(name, "name");
        nativeTraceFrame(this.tracerJniPtr, category, name, d16, d17);
    }

    public final void traceInstant(String category, String name) {
        o.g(category, "category");
        o.g(name, "name");
        nativeTraceInstant(this.tracerJniPtr, category, name);
    }

    public final void traceInstantEvent(String category, String name, double d16) {
        o.g(category, "category");
        o.g(name, "name");
        nativeTraceInstantEvent(this.tracerJniPtr, category, name, d16);
    }
}
