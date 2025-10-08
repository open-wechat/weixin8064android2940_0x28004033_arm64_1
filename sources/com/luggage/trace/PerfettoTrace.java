package com.luggage.trace;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import fb.b;
import fb.h;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001J\t\u0010\u0003\u001a\u00020\u0002H\u0082 J\u0011\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 J\u0019\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0082 J\t\u0010\n\u001a\u00020\u0002H\u0082 J\u0019\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0082 J\u0019\u0010\u000f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0082 \u00a8\u0006\u0010"}, d2 = {"Lcom/luggage/trace/PerfettoTrace;", "Lfb/b;", "Loh5/f0;", "nativeStartTrace", "", AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, "nativeStopTrace", "category", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "nativeTraceBegin", "nativeTraceEnd", "nativeTraceInstant", "", "isolatePtr", "contextPtr", "nativeInitTraceBinding", "trace_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes8.dex */
public final class PerfettoTrace implements b {

    /* renamed from: a */
    public boolean f27432a;

    private final native void nativeInitTraceBinding(long j16, long j17);

    private final native void nativeStartTrace();

    private final native void nativeStopTrace(String str);

    private final native void nativeTraceBegin(String str, String str2);

    private final native void nativeTraceEnd();

    private final native void nativeTraceInstant(String str, String str2);

    @Override // fb.b
    public void a(long j16, long j17, double d16) {
    }

    @Override // fb.b
    public void b(String data, double d16) {
        o.g(data, "data");
    }

    @Override // fb.b
    public void c(String category, String name) {
        o.g(category, "category");
        o.g(name, "name");
        if (this.f27432a) {
            nativeTraceBegin(category, name);
        }
    }

    @Override // fb.b
    public void d(long j16, long j17) {
        nativeInitTraceBinding(j16, j17);
    }

    @Override // fb.b
    public void e(String filePath) {
        o.g(filePath, "filePath");
        this.f27432a = false;
        nativeStopTrace(filePath);
    }

    @Override // fb.b
    public void f(String category, String name, double d16, double d17) {
        o.g(category, "category");
        o.g(name, "name");
    }

    @Override // fb.b
    public void g() {
        if (this.f27432a) {
            nativeTraceEnd();
        }
    }

    @Override // fb.b
    public ProfileInfo h() {
        return null;
    }

    @Override // fb.b
    public void i() {
        this.f27432a = true;
        nativeStartTrace();
    }

    @Override // fb.b
    public void init() {
        h.f227659a.load("luggage_trace");
    }

    @Override // fb.b
    /* renamed from: isTracing, reason: from getter */
    public boolean getF27432a() {
        return this.f27432a;
    }

    @Override // fb.b
    public void j(int i16) {
    }

    @Override // fb.b
    public int k(String category, String name) {
        o.g(category, "category");
        o.g(name, "name");
        return -1;
    }

    @Override // fb.b
    public void release() {
    }
}
