package tk0;

import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.magicbrush.plugin.scl.reporter.MagicSclBrandReporter$PreloadScene;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$PerformanceScene;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class l0 {

    /* renamed from: a */
    public static final l0 f365117a = new l0();

    /* renamed from: b */
    public static final HashMap f365118b = new HashMap();

    /* renamed from: c */
    public static final HashSet f365119c = new HashSet();

    /* renamed from: d */
    public static final oh5.g f365120d = oh5.h.a(k0.f365116d);

    /* renamed from: e */
    public static final HashSet f365121e = new HashSet();

    public final j0 a(String str) {
        HashMap map = f365118b;
        j0 j0Var = (j0) map.get(str);
        if (j0Var != null) {
            return j0Var;
        }
        j0 j0Var2 = new j0(0L, 0L, 0L, false, 15, null);
        map.put(str, j0Var2);
        return j0Var2;
    }

    public final synchronized void b(nk0.x frameSet, String bizName) {
        Integer numValueOf;
        kotlin.jvm.internal.o.g(frameSet, "frameSet");
        kotlin.jvm.internal.o.g(bizName, "bizName");
        j0 j0VarA = a(frameSet.f312495b);
        ok0.r rVar = (ok0.r) n0.c(ok0.r.class);
        String id6 = frameSet.f312495b;
        nk0.z zVar = (nk0.z) rVar;
        zVar.getClass();
        kotlin.jvm.internal.o.g(id6, "id");
        r4 r4Var = zVar.f312511d;
        long j16 = r4Var != null ? r4Var.getLong(id6, 0L) : 0L;
        if (j16 <= 0) {
            numValueOf = null;
        } else {
            r4 r4Var2 = zVar.f312511d;
            if (r4Var2 != null) {
                r4Var2.remove(id6);
            }
            numValueOf = Integer.valueOf((int) (System.currentTimeMillis() - j16));
        }
        if (numValueOf != null) {
            f365117a.c(frameSet.f312495b, numValueOf.intValue());
        }
        j0VarA.f365112b = System.currentTimeMillis();
        m2.j("MicroMsg.MagicSclBrandReporter", "markRenderStartTime " + frameSet.f312495b + ' ' + j0VarA.f365112b, null);
        y33.i iVar = (y33.i) n0.c(y33.i.class);
        String str = frameSet.f312495b;
        String str2 = frameSet.f312494a;
        IMagicBrushMonitor$PerformanceScene iMagicBrushMonitor$PerformanceScene = IMagicBrushMonitor$PerformanceScene.Start;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appStatus", AppUIForegroundOwner.INSTANCE.isForeground() ? 1 : 2);
        pk0.f0 f0Var = frameSet.f312496c;
        jSONObject.put(ConstantsKinda.INTENT_LITEAPP_PATH, f0Var != null ? f0Var.f327874c : null);
        iVar.o9(str, bizName, str2, iMagicBrushMonitor$PerformanceScene, 0L, null, jSONObject);
    }

    public final void c(String str, int i16) {
        m2.j("MicroMsg.MagicSclBrandReporter", "reportGapTimeFromPreloadDoneToActualUse " + str + ' ' + i16, null);
        bv4.m mVarC = n0.c(y33.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        y33.i.J7((y33.i) mVarC, "MagicBrandPreloadToUseGap", i16, str, 0.0f, 8, null);
    }

    public final synchronized void d(nk0.x frameSet, String bizName, boolean z16) {
        kotlin.jvm.internal.o.g(frameSet, "frameSet");
        kotlin.jvm.internal.o.g(bizName, "bizName");
        if (frameSet.f312504k == MagicSclBrandReporter$PreloadScene.OutBox) {
            ok0.r rVar = (ok0.r) n0.c(ok0.r.class);
            String id6 = frameSet.f312495b;
            nk0.z zVar = (nk0.z) rVar;
            zVar.getClass();
            kotlin.jvm.internal.o.g(id6, "id");
            r4 r4Var = zVar.f312511d;
            if (r4Var != null) {
                r4Var.putLong(id6, System.currentTimeMillis());
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        j0 j0Var = (j0) f365118b.get(frameSet.f312495b);
        if (j0Var != null && j0Var.f365111a > 0) {
            m2.j("MicroMsg.MagicSclBrandReporter", "reportPreloadFinish " + frameSet.f312495b + ' ' + jCurrentTimeMillis + ' ' + (jCurrentTimeMillis - j0Var.f365111a) + ' ' + frameSet.f312504k, null);
            int i16 = 1;
            j0Var.f365114d = true;
            y33.i iVar = (y33.i) n0.c(y33.i.class);
            String str = frameSet.f312495b;
            String str2 = frameSet.f312494a;
            IMagicBrushMonitor$PerformanceScene iMagicBrushMonitor$PerformanceScene = IMagicBrushMonitor$PerformanceScene.PreloadDone;
            long j16 = jCurrentTimeMillis - j0Var.f365111a;
            String[] strArr = new String[2];
            strArr[0] = String.valueOf(frameSet.f312504k.getValue());
            strArr[1] = z16 ? "1" : "0";
            List listI = ph5.c0.i(strArr);
            JSONObject jSONObject = new JSONObject();
            if (!AppUIForegroundOwner.INSTANCE.isForeground()) {
                i16 = 2;
            }
            jSONObject.put("appStatus", i16);
            pk0.f0 f0Var = frameSet.f312496c;
            jSONObject.put(ConstantsKinda.INTENT_LITEAPP_PATH, f0Var != null ? f0Var.f327874c : null);
            iVar.o9(str, bizName, str2, iMagicBrushMonitor$PerformanceScene, j16, listI, jSONObject);
        }
    }

    public final synchronized void e(nk0.x frameSet, String bizName, boolean z16, int i16, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(frameSet, "frameSet");
        kotlin.jvm.internal.o.g(bizName, "bizName");
        long jCurrentTimeMillis = System.currentTimeMillis();
        j0 j0Var = (j0) f365118b.get(frameSet.f312495b);
        if (j0Var != null) {
            boolean z17 = j0Var.f365114d;
            long j16 = j0Var.f365113c;
            long j17 = j16 > 0 ? jCurrentTimeMillis - j16 : -1L;
            if (j0Var.f365112b > 0) {
                m2.j("MicroMsg.MagicSclBrandReporter", "reportRenderFinish " + frameSet.f312495b + ' ' + jCurrentTimeMillis + ' ' + (jCurrentTimeMillis - j0Var.f365112b) + " preloadDone:" + z17 + " expose:" + j17 + ", scene: " + frameSet.f312504k, null);
                y33.i iVar = (y33.i) n0.c(y33.i.class);
                String str = frameSet.f312495b;
                String str2 = frameSet.f312494a;
                IMagicBrushMonitor$PerformanceScene iMagicBrushMonitor$PerformanceScene = IMagicBrushMonitor$PerformanceScene.FirstFrameFromStart;
                long j18 = jCurrentTimeMillis - j0Var.f365112b;
                String[] strArr = new String[4];
                strArr[0] = String.valueOf(frameSet.f312504k.getValue());
                int i17 = 1;
                strArr[1] = z17 ? "1" : "0";
                strArr[2] = String.valueOf(j17);
                strArr[3] = z16 ? "1" : "0";
                List listI = ph5.c0.i(strArr);
                JSONObject jSONObject2 = jSONObject == null ? new JSONObject() : jSONObject;
                if (!AppUIForegroundOwner.INSTANCE.isForeground()) {
                    i17 = 2;
                }
                jSONObject2.put("appStatus", i17);
                jSONObject2.put("zidl", i16);
                pk0.f0 f0Var = frameSet.f312496c;
                jSONObject2.put(ConstantsKinda.INTENT_LITEAPP_PATH, f0Var != null ? f0Var.f327874c : null);
                jSONObject2.put("hasCover", ((wk0.m) ((wk0.i) n0.c(wk0.i.class))).da(bizName, frameSet.f312495b));
                iVar.o9(str, bizName, str2, iMagicBrushMonitor$PerformanceScene, j18, listI, jSONObject2);
            }
        }
    }
}
