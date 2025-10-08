package rq2;

import com.tencent.matrix.util.PssInfo;
import com.tencent.mm.autogen.mmdata.rpt.FlutterEngineGroupMemInfoStruct;
import rd5.t0;

/* loaded from: classes11.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public final FlutterEngineGroupMemInfoStruct f348566a = new FlutterEngineGroupMemInfoStruct();

    /* renamed from: b, reason: collision with root package name */
    public long f348567b;

    /* renamed from: c, reason: collision with root package name */
    public int f348568c;

    public static final long a(f0 f0Var) {
        f0Var.getClass();
        return PssInfo.f34526s.b().f34527d * 1024;
    }

    public final void b(Runnable runnable) {
        ((t0) t0.f344539d).h(runnable, "EngineGroupMemReporter_serial");
    }
}
