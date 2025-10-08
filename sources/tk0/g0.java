package tk0;

import android.os.SystemClock;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$PerformanceScene;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f365104d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nk0.x f365105e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(i0 i0Var, nk0.x xVar) {
        super(0);
        this.f365104d = i0Var;
        this.f365105e = xVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        boolean z16 = x8.f182599a;
        List listK = ph5.c0.k(Long.valueOf(SystemClock.elapsedRealtime()));
        HashMap map = this.f365104d.f365109a;
        nk0.x xVar = this.f365105e;
        map.put(xVar.f312495b, listK);
        y33.i iVar = (y33.i) n0.c(y33.i.class);
        String str = xVar.f312495b;
        String str2 = xVar.f312497d;
        String str3 = xVar.f312494a;
        IMagicBrushMonitor$PerformanceScene iMagicBrushMonitor$PerformanceScene = IMagicBrushMonitor$PerformanceScene.Start;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appStatus", AppUIForegroundOwner.INSTANCE.isForeground() ? 1 : 2);
        pk0.f0 f0Var = xVar.f312496c;
        jSONObject.put(ConstantsKinda.INTENT_LITEAPP_PATH, f0Var != null ? f0Var.f327874c : null);
        iVar.o9(str, str2, str3, iMagicBrushMonitor$PerformanceScene, 0L, null, jSONObject);
        Objects.toString(IMagicBrushMonitor$PerformanceScene.FirstFrameFromStart);
        return oh5.f0.f319900a;
    }
}
