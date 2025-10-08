package fl0;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.v9;

/* loaded from: classes11.dex */
public final class o4 {

    /* renamed from: a, reason: collision with root package name */
    public final String f231132a;

    /* renamed from: b, reason: collision with root package name */
    public final int f231133b;

    /* renamed from: c, reason: collision with root package name */
    public nh.w0 f231134c;

    public o4(String module, int i16) {
        kotlin.jvm.internal.o.g(module, "module");
        this.f231132a = module;
        this.f231133b = i16;
    }

    public final yg.c1 a() {
        nh.w0 w0Var;
        com.tencent.mm.sdk.platformtools.m2.j("ShellPowerProfiler", "finish: " + this.f231132a, null);
        if (nh.d.e() == null || (w0Var = this.f231134c) == null) {
            return null;
        }
        w0Var.l();
        return w0Var;
    }

    public final void b() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        nh.w0 w0Var = null;
        if (dh.m.x(context)) {
            com.tencent.mm.sdk.platformtools.m2.s("ShellPowerProfiler", "Use `adb shell dumpsys battery unplug` cmd to emulate discharging status before starting profiler", null);
            if (v9.f182561c) {
                throw new IllegalStateException("Use `adb shell dumpsys battery unplug` cmd to emulate discharging status before starting profiler".toString());
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("ShellPowerProfiler", "start: " + this.f231132a, null);
        if (nh.d.e() != null) {
            wg.u uVarE = nh.d.e();
            if (uVarE != null) {
                yg.c1 c1Var = new l4(this, uVarE.f391888h).f311236a;
                kotlin.jvm.internal.o.e(c1Var, "null cannot be cast to non-null type com.tencent.matrix.manager.MMCompositeMonitors");
                w0Var = (nh.w0) c1Var;
            }
            this.f231134c = w0Var;
            if (w0Var != null) {
                w0Var.I();
            }
        }
    }
}
