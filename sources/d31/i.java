package d31;

import android.app.ActivityManager;
import android.content.Context;
import com.tencent.mm.app.z;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import iw1.d0;
import wk5.i0;

/* loaded from: classes8.dex */
public final class i extends v {

    /* renamed from: c, reason: collision with root package name */
    public static final i f207716c = new i();

    /* renamed from: d, reason: collision with root package name */
    public static final String f207717d;

    /* renamed from: e, reason: collision with root package name */
    public static Float f207718e;

    /* renamed from: f, reason: collision with root package name */
    public static final oh5.g f207719f;

    /* renamed from: g, reason: collision with root package name */
    public static final oh5.g f207720g;

    /* renamed from: h, reason: collision with root package name */
    public static final oh5.g f207721h;

    /* renamed from: i, reason: collision with root package name */
    public static ActivityManager.MemoryInfo f207722i;

    static {
        String str = z.f51272c;
        kotlin.jvm.internal.o.f(str, "getProcessName(...)");
        String str2 = a3.f181961b;
        kotlin.jvm.internal.o.f(str2, "getPackageName(...)");
        f207717d = "MicroMsg.WAGameGcFactor".concat(i0.r(str, str2, "", false));
        f207719f = oh5.h.a(g.f207714d);
        f207720g = oh5.h.a(f.f207713d);
        f207721h = oh5.h.a(h.f207715d);
    }

    @Override // d31.v
    public d0 b() {
        return d0.clicfg_magicbrush_gcfactor;
    }

    @Override // d31.v
    public String d() {
        return "gcfactor";
    }

    @Override // d31.v
    public Object f() {
        return Float.valueOf(0.0f);
    }

    @Override // d31.v
    public Object g(String str) {
        return Float.valueOf(0.0f);
    }

    public final float i(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        Float f16 = f207718e;
        if (f16 != null) {
            kotlin.jvm.internal.o.d(f16);
            return f16.floatValue();
        }
        float fFloatValue = ((Number) e()).floatValue();
        boolean z16 = fFloatValue == -1.0f;
        String str = f207717d;
        if (!z16) {
            m2.j(str, "rawConfig == [" + fFloatValue + "] != -1, just return", null);
            f207718e = Float.valueOf(fFloatValue);
            return fFloatValue;
        }
        float f17 = context.getResources().getDisplayMetrics().density;
        float f18 = (context.getResources().getDisplayMetrics().widthPixels / f17) * (context.getResources().getDisplayMetrics().heightPixels / f17) * 4 * 2;
        if (f207722i == null) {
            Object systemService = context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            f207722i = memoryInfo;
            ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
            StringBuilder sb6 = new StringBuilder("getAvailableMemory avail = [");
            ActivityManager.MemoryInfo memoryInfo2 = f207722i;
            kotlin.jvm.internal.o.d(memoryInfo2);
            sb6.append(memoryInfo2.availMem);
            sb6.append("] total = [");
            ActivityManager.MemoryInfo memoryInfo3 = f207722i;
            kotlin.jvm.internal.o.d(memoryInfo3);
            sb6.append(memoryInfo3.totalMem);
            sb6.append(']');
            m2.j(str, sb6.toString(), null);
        }
        kotlin.jvm.internal.o.d(f207722i);
        long jFloatValue = (long) (r12.totalMem * ((Number) ((oh5.n) f207721h).getValue()).floatValue());
        float f19 = jFloatValue / f18;
        float fMin = Math.min(((Number) ((oh5.n) f207720g).getValue()).floatValue(), Math.max(((Number) ((oh5.n) f207719f).getValue()).floatValue(), f19));
        float f26 = 67108864 / (fMin * f18);
        m2.j(str, "calculate gc_factor automatically unit = [" + (f18 / 1024.0f) + "]kb limit = [65536]kb system = [" + (jFloatValue / 1024) + "]kb raw = [" + fMin + ':' + f19 + "] actually = [" + f26 + ']', null);
        Float fValueOf = Float.valueOf(f26);
        f207718e = fValueOf;
        kotlin.jvm.internal.o.d(fValueOf);
        return fValueOf.floatValue();
    }
}
