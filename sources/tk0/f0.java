package tk0;

import android.os.SystemClock;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$PerformanceScene;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import ph5.n0;

/* loaded from: classes8.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f365100d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nk0.x f365101e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f365102f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(i0 i0Var, nk0.x xVar, String str) {
        super(0);
        this.f365100d = i0Var;
        this.f365101e = xVar;
        this.f365102f = str;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        i0 i0Var = this.f365100d;
        HashMap map = i0Var.f365109a;
        nk0.x xVar = this.f365101e;
        List list = (List) map.get(xVar.f312495b);
        if (list == null || list.isEmpty()) {
            m2.s(i0Var.f365110b, "reportFirstFrame but start time not found " + xVar, null);
        } else {
            long jLongValue = ((Number) n0.V(list)).longValue();
            HashMap map2 = i0Var.f365109a;
            String str = xVar.f312495b;
            map2.remove(str);
            y33.i iVar = (y33.i) bv4.n0.c(y33.i.class);
            String str2 = xVar.f312495b;
            String str3 = xVar.f312497d;
            String str4 = xVar.f312494a;
            IMagicBrushMonitor$PerformanceScene iMagicBrushMonitor$PerformanceScene = IMagicBrushMonitor$PerformanceScene.FirstFrameFromStart;
            long j16 = jElapsedRealtime - jLongValue;
            List listC = ph5.b0.c(String.valueOf(xVar.f312504k.getValue()));
            lf0.g gVar = new lf0.g();
            gVar.o("appStatus", AppUIForegroundOwner.INSTANCE.isForeground() ? 1 : 2);
            pk0.f0 f0Var = xVar.f312496c;
            gVar.h(ConstantsKinda.INTENT_LITEAPP_PATH, f0Var != null ? f0Var.f327874c : null);
            gVar.r("hasCover", ((wk0.m) ((wk0.i) bv4.n0.c(wk0.i.class))).da(this.f365102f, str));
            iVar.o9(str2, str3, str4, iMagicBrushMonitor$PerformanceScene, j16, listC, gVar);
            Objects.toString(iMagicBrushMonitor$PerformanceScene);
        }
        return oh5.f0.f319900a;
    }
}
