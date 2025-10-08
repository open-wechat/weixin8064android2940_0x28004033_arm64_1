package a10;

import android.content.Context;
import com.tencent.matrix.lifecycle.owners.OverlayWindowLifecycleOwner;
import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;
import com.tencent.matrix.lifecycle.owners.ProcessUIStartedStateOwner;
import com.tencent.mm.flutter.base.MMFoundationLib;
import com.tencent.mm.repairer.config.flutter.RepairerConfigFlutterNewSnapshot;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import com.tencent.pigeon.mm_foundation.DartServiceCallerApi;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.FlutterShellArgs;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import v55.i1;

@cv4.b
/* loaded from: classes11.dex */
public final class s0 extends bv4.w implements b10.y {

    /* renamed from: t */
    public static final oh5.g f383t;

    /* renamed from: e */
    public bd0.q f385e;

    /* renamed from: f */
    public rq2.o f386f;

    /* renamed from: g */
    public q2 f387g;

    /* renamed from: h */
    public DartServiceCallerApi f388h;

    /* renamed from: i */
    public boolean f389i;

    /* renamed from: m */
    public boolean f390m;

    /* renamed from: n */
    public boolean f391n;

    /* renamed from: o */
    public boolean f392o;

    /* renamed from: d */
    public final kotlinx.coroutines.x0 f384d = kotlinx.coroutines.y0.a(p1.f293216c);

    /* renamed from: p */
    public final c0 f393p = new c0(this);

    /* renamed from: q */
    public final b0 f394q = new b0();

    /* renamed from: r */
    public final r0 f395r = new r0();

    /* renamed from: s */
    public final Object f396s = new Object();

    static {
        new t(null);
        f383t = oh5.h.a(s.f382d);
    }

    public s0() {
        oh5.h.a(h0.f366d);
    }

    public void Ba(boolean z16) {
        String strI = w6.i(q7.b("flutter_mem_cache"), true);
        kotlin.jvm.internal.o.d(strI);
        String strConcat = strI.concat("/memcache.bin");
        FlutterEngine flutterEngine = ma().f14398e;
        if (flutterEngine != null) {
            flutterEngine.swapMemFromFile(strConcat, z16, true);
        }
    }

    public void Ca(boolean z16) {
        String strI = w6.i(q7.b("flutter_mem_cache"), true);
        kotlin.jvm.internal.o.d(strI);
        String strConcat = strI.concat("/memcache.bin");
        FlutterEngine flutterEngine = ma().f14398e;
        if (flutterEngine != null) {
            flutterEngine.swapMemToFile(strConcat, z16, true);
        }
    }

    public String[] aa() {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_flutter_bind_cpu_cores, true);
        String[] strArr = new String[2];
        strArr[0] = FlutterShellArgs.ARG_VERBOSE_LOGGING;
        strArr[1] = zNa ? FlutterShellArgs.ARG_BIND_CPU_CORES : null;
        return (String[]) ph5.z.G(strArr).toArray(new String[0]);
    }

    public int da() {
        String str;
        boolean z16;
        boolean z17 = false;
        if (ProcessExplicitBackgroundOwner.INSTANCE.isBackground()) {
            return 0;
        }
        bd0.q qVar = this.f385e;
        if (qVar == null) {
            return 2;
        }
        md0.q qVar2 = md0.t.f303922f;
        if (qVar == null || (str = qVar.f14402i) == null) {
            str = "";
        }
        md0.t tVarA = qVar2.a(str);
        if (tVarA != null) {
            synchronized (tVarA.f303924a) {
                ArrayList arrayList = tVarA.f303924a;
                if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        md0.r rVar = (md0.r) it.next();
                        if (rVar.f303920e && !rVar.f303919d) {
                            z16 = true;
                            break;
                        }
                    }
                }
                z16 = false;
            }
            if (z16) {
                z17 = true;
            }
        }
        return z17 ? 1 : 2;
    }

    public List fa() {
        int iH;
        rq2.o oVar = this.f386f;
        if (oVar == null) {
            return ph5.p0.f327427d;
        }
        LinkedList linkedList = oVar.f348582a.f14400g;
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            String strSubstring = ((bd0.z0) it.next()).f14457e;
            if (strSubstring != null && (iH = wk5.n0.H(strSubstring, '/', 0, false, 6, null)) > 0) {
                strSubstring = strSubstring.substring(0, iH);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            }
            if (strSubstring != null) {
                arrayList.add(strSubstring);
            }
        }
        return ph5.n0.B0(arrayList);
    }

    public int ga() {
        bd0.q qVar = this.f385e;
        if (qVar != null) {
            return qVar.f();
        }
        return 0;
    }

    public bd0.q ma() {
        ya();
        bd0.q qVar = this.f385e;
        kotlin.jvm.internal.o.d(qVar);
        return qVar;
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        eo.d0.n("aff_biz");
        eo.d0.n("flutter");
        bd0.r.f14421b = new qq2.m();
        bd0.r.f14422c = j0.f370d;
        bv4.n0.c(y20.i.class);
        HashMap map = b10.u.f10891a;
        b10.w wVar = b10.w.f10894a;
        HashMap map2 = b10.u.f10891a;
        map2.put("engine_kv", wVar);
        map2.put("engine_params", b10.v.f10892a);
        com.tencent.wechat.aff.mm_foundation.f.f202960c = k0.f371a;
        com.tencent.wechat.aff.mm_foundation.f.f202958a = l0.f373a;
        com.tencent.wechat.aff.mm_foundation.f.f202959b = m0.f374a;
        com.tencent.wechat.aff.mm_foundation.f.f202961d = n0.f377a;
        MMFoundationLib.Companion companion = MMFoundationLib.INSTANCE;
        o0 o0Var = new o0();
        companion.getClass();
        MMFoundationLib.exceptionReporter = o0Var;
        qq2.g.f339052b = new p0();
        this.f392o = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_flutter_engine_recreate_foreground, false);
        iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
        iw1.c0 c0Var = iw1.c0.clicfg_flutter_engine_swap_mem_on_start;
        int i16 = com.tencent.mm.sdk.platformtools.z.f182623h;
        boolean zNa = ((oy1.e) e0Var).Na(c0Var, (i16 == 788529167 || i16 == 788529166) || vs4.c.a());
        this.f389i = zNa;
        if (zNa) {
            this.f391n = false;
            this.f390m = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_flutter_engine_sync_to_file_in_background, false);
        } else {
            this.f391n = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_flutter_engine_swap_mem_in_background, false);
            this.f390m = false;
        }
        if (this.f392o) {
            ProcessExplicitBackgroundOwner.INSTANCE.addLifecycleCallback(this.f393p);
        }
        ProcessUIStartedStateOwner processUIStartedStateOwner = ProcessUIStartedStateOwner.INSTANCE;
        processUIStartedStateOwner.addLifecycleCallback(this.f394q);
        OverlayWindowLifecycleOwner overlayWindowLifecycleOwner = OverlayWindowLifecycleOwner.INSTANCE;
        overlayWindowLifecycleOwner.observeForever(this.f395r);
        if (processUIStartedStateOwner.isForeground()) {
            FlutterJNI.updateAppForegroundState(FlutterJNI.AppForegroundState.FOREGROUND);
        } else if (overlayWindowLifecycleOwner.hasOverlayWindow()) {
            FlutterJNI.updateAppForegroundState(FlutterJNI.AppForegroundState.FLOAT_WINDOW_FOREGROUND);
        } else {
            FlutterJNI.updateAppForegroundState(FlutterJNI.AppForegroundState.BACKGROUND);
        }
        iw1.e0 e0Var2 = (iw1.e0) bv4.n0.c(iw1.e0.class);
        iw1.c0 c0Var2 = iw1.c0.clicfg_flutter_engine_create_on_start;
        int i17 = com.tencent.mm.sdk.platformtools.z.f182623h;
        if (((oy1.e) e0Var2).Na(c0Var2, (i17 == 788529167 || i17 == 788529166) || vs4.c.a())) {
            m2.j("MicroMsg.FlutterEngineService", "onCreate: createOnStart", null);
            rd5.u0 u0Var = rd5.t0.f344539d;
            q0 q0Var = new q0(this);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(q0Var, 5000L, false);
        }
        bd0.e0 e0Var3 = bd0.j0.f14305e;
        bd0.j0.f14307g = qy1.d.g().c(new RepairerConfigFlutterNewSnapshot()) == 1;
        m2.j("MicroMsg.FlutterEngineService", "enableNewSnapshot:" + bd0.j0.f14307g, null);
    }

    public boolean sa() {
        return this.f385e != null;
    }

    public final void ya() {
        i1.a("launchInitEngineGroup", new i0(this));
    }
}
