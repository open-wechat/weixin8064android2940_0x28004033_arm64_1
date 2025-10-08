package k61;

import com.tencent.mm.plugin.appbrand.AppBrandRuntimeWCAccessible;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashSet;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public long f286592b;

    /* renamed from: c, reason: collision with root package name */
    public long f286593c;

    /* renamed from: a, reason: collision with root package name */
    public String f286591a = "";

    /* renamed from: d, reason: collision with root package name */
    public final JSONObject f286594d = new JSONObject();

    public final void a(t8 receiver) {
        Boolean boolValueOf;
        boolean zContains;
        o.g(receiver, "receiver");
        if (AppBrandRuntimeWCAccessible.isGame(receiver.getRuntime())) {
            m2.j("MicroMsg.AppBrand.EventOnNewPerformanceMetric", "game not need to trigger the callback", null);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        ICommLibReader iCommLibReaderZ = receiver.z();
        if (!x8.y(iCommLibReaderZ != null ? iCommLibReaderZ.Uc("supportListenNewPerformanceMetric") : null, false)) {
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, this.f286591a);
            jSONObject.put("startTime", this.f286592b);
            jSONObject.put("endTime", this.f286593c);
            jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, this.f286594d);
            m2.j("MicroMsg.AppBrand.EventOnNewPerformanceMetric", "dispatch " + jSONObject, null);
            receiver.e("onNewPerformanceMetric", jSONObject.toString(), 0);
            return;
        }
        if (receiver.m(i.class) == null) {
            synchronized (receiver) {
                if (receiver.m(i.class) == null) {
                    receiver.o(new i());
                    m2.j("MicroMsg.AppBrand.EventOnNewPerformanceMetric", "support listen NewPerformanceMetric", null);
                }
            }
        }
        i iVar = (i) receiver.m(i.class);
        if (iVar != null) {
            String str = this.f286591a;
            m2.j("MicroMsg.AppBrand.NewPerformanceMetricStateManager", "checkIsListeningProvidedName: " + str, null);
            HashSet hashSet = iVar.f286595d;
            if (hashSet == null) {
                m2.j("MicroMsg.AppBrand.NewPerformanceMetricStateManager", "false", null);
                zContains = false;
            } else {
                zContains = hashSet.contains(str);
            }
            boolValueOf = Boolean.valueOf(zContains);
        } else {
            boolValueOf = null;
        }
        if (iVar != null) {
            String str2 = this.f286591a;
            long j16 = this.f286592b;
            long j17 = this.f286593c;
            JSONObject jSONObject2 = this.f286594d;
            try {
                m2.j("MicroMsg.AppBrand.NewPerformanceMetricStateManager", "updateCachedData:" + str2, null);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str2);
                jSONObject3.put("startTime", j16);
                jSONObject3.put("endTime", j17);
                jSONObject3.put(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, jSONObject2);
                iVar.f286596e.put(jSONObject3);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrand.NewPerformanceMetricStateManager", e16.getMessage(), null);
            }
        }
        m2.j("MicroMsg.AppBrand.EventOnNewPerformanceMetric", "canUseProvidedName:" + boolValueOf, null);
        if (boolValueOf == null || !boolValueOf.booleanValue()) {
            return;
        }
        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, this.f286591a);
        jSONObject.put("startTime", this.f286592b);
        jSONObject.put("endTime", this.f286593c);
        jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, this.f286594d);
        m2.j("MicroMsg.AppBrand.EventOnNewPerformanceMetric", "dispatch after Listened " + jSONObject, null);
        receiver.e("onNewPerformanceMetric", jSONObject.toString(), 0);
    }

    public final void b(String name, Object value) {
        o.g(name, "name");
        o.g(value, "value");
        this.f286594d.put(name, value);
    }
}
