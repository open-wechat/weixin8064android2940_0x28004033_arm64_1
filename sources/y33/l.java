package y33;

import bv4.n0;
import bv4.w;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.autogen.mmdata.rpt.MagicBootsPkgRecordStruct;
import com.tencent.mm.autogen.mmdata.rpt.MagicBrushCardPerformanceReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.MagicBrushClickFunnelReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.MagicBrushMonitorStruct;
import com.tencent.mm.autogen.mmdata.rpt.MagicBrushReportRuntimeStruct;
import com.tencent.mm.autogen.mmdata.rpt.MagicBrushReportTimeCostStruct;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushClickEnumExt$ActionType;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushClickEnumExt$EventType;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushClickEnumExt$RoleType;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$MagicPkgScene;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$PerformanceScene;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$TimeCostScene;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import java.util.List;
import nt0.kc;
import org.json.JSONObject;
import wk5.i0;

@cv4.b
/* loaded from: classes14.dex */
public final class l extends w implements i {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f429390d = oh5.h.a(k.f429389d);

    @Override // y33.i
    public boolean Da() {
        return ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_mb_performance_report_use_scl_base_biz, false);
    }

    @Override // y33.i
    public void N5(String sessionId, String bizName, IMagicBrushMonitor$TimeCostScene scene, long j16, String extras, float f16) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(extras, "extras");
        if (ah(f16)) {
            long j17 = AppUIForegroundOwner.INSTANCE.isForeground() ? 1L : 2L;
            MagicBrushReportTimeCostStruct magicBrushReportTimeCostStruct = new MagicBrushReportTimeCostStruct();
            magicBrushReportTimeCostStruct.f56198d = magicBrushReportTimeCostStruct.b("SessionID", sessionId, true);
            magicBrushReportTimeCostStruct.f56199e = magicBrushReportTimeCostStruct.b("BizName", bizName, true);
            magicBrushReportTimeCostStruct.f56200f = scene.getValue();
            magicBrushReportTimeCostStruct.f56201g = j16;
            magicBrushReportTimeCostStruct.f56202h = magicBrushReportTimeCostStruct.b("Extras", extras, false);
            magicBrushReportTimeCostStruct.f56203i = j17;
            magicBrushReportTimeCostStruct.k();
        }
    }

    @Override // y33.i
    public boolean ah(float f16) {
        return ((f16 > 1.0f ? 1 : (f16 == 1.0f ? 0 : -1)) == 0) || f16 > ((hi5.e) ((oh5.n) this.f429390d).getValue()).b();
    }

    @Override // y33.i
    public boolean l7() {
        return ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_mb_scl_click_report_android, false);
    }

    @Override // y33.i
    public void m5(String bizName, String type, String content, String extras, float f16) {
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(content, "content");
        kotlin.jvm.internal.o.g(extras, "extras");
        if (ah(f16)) {
            MagicBrushReportRuntimeStruct magicBrushReportRuntimeStruct = new MagicBrushReportRuntimeStruct();
            magicBrushReportRuntimeStruct.f56194d = magicBrushReportRuntimeStruct.b("BizName", bizName, true);
            magicBrushReportRuntimeStruct.f56195e = magicBrushReportRuntimeStruct.b("Type", type, true);
            magicBrushReportRuntimeStruct.f56196f = magicBrushReportRuntimeStruct.b("Content", i0.r(content, ",", " ", false), false);
            magicBrushReportRuntimeStruct.f56197g = magicBrushReportRuntimeStruct.b("Extras", i0.r(extras, ",", " ", false), false);
            magicBrushReportRuntimeStruct.k();
        }
    }

    @Override // y33.i
    public void o9(String sessionId, String bizName, String cardName, IMagicBrushMonitor$PerformanceScene scene, long j16, List list, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(cardName, "cardName");
        kotlin.jvm.internal.o.g(scene, "scene");
        MagicBrushCardPerformanceReportStruct magicBrushCardPerformanceReportStruct = new MagicBrushCardPerformanceReportStruct();
        magicBrushCardPerformanceReportStruct.f56166d = magicBrushCardPerformanceReportStruct.b("SessionID", sessionId, true);
        magicBrushCardPerformanceReportStruct.f56167e = magicBrushCardPerformanceReportStruct.b("CardName", cardName, true);
        magicBrushCardPerformanceReportStruct.f56168f = scene.getValue();
        magicBrushCardPerformanceReportStruct.f56169g = j16;
        magicBrushCardPerformanceReportStruct.f56177o = magicBrushCardPerformanceReportStruct.b("BizName", wk5.n0.o0(bizName, "-", bizName), true);
        if (list != null) {
            int size = list.size();
            for (int i16 = 0; i16 < size; i16++) {
                if (i16 == 0) {
                    magicBrushCardPerformanceReportStruct.f56170h = magicBrushCardPerformanceReportStruct.b("Extra0", (String) list.get(i16), true);
                } else if (i16 == 1) {
                    magicBrushCardPerformanceReportStruct.f56171i = magicBrushCardPerformanceReportStruct.b("Extra1", (String) list.get(i16), true);
                } else if (i16 == 2) {
                    magicBrushCardPerformanceReportStruct.f56172j = magicBrushCardPerformanceReportStruct.b("Extra2", (String) list.get(i16), true);
                } else if (i16 == 3) {
                    magicBrushCardPerformanceReportStruct.f56173k = magicBrushCardPerformanceReportStruct.b("Extra3", (String) list.get(i16), true);
                } else if (i16 == 4) {
                    magicBrushCardPerformanceReportStruct.f56174l = magicBrushCardPerformanceReportStruct.b("Extra4", (String) list.get(i16), true);
                }
            }
        }
        if (jSONObject != null) {
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            magicBrushCardPerformanceReportStruct.f56175m = magicBrushCardPerformanceReportStruct.b("Extra5", i0.s(string, ',', ';', false, 4, null), true);
        }
        magicBrushCardPerformanceReportStruct.k();
    }

    @Override // y33.i
    public void oa(String bizName, int i16, long j16, String clickId, IMagicBrushClickEnumExt$RoleType role, IMagicBrushClickEnumExt$EventType eventType, IMagicBrushClickEnumExt$ActionType action, int i17, int i18, String extraInfo, String cardName) {
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(clickId, "clickId");
        kotlin.jvm.internal.o.g(role, "role");
        kotlin.jvm.internal.o.g(eventType, "eventType");
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(extraInfo, "extraInfo");
        kotlin.jvm.internal.o.g(cardName, "cardName");
        MagicBrushClickFunnelReportStruct magicBrushClickFunnelReportStruct = new MagicBrushClickFunnelReportStruct();
        magicBrushClickFunnelReportStruct.f56178d = magicBrushClickFunnelReportStruct.b("BizName", bizName, true);
        magicBrushClickFunnelReportStruct.f56179e = i16;
        magicBrushClickFunnelReportStruct.f56180f = 0L;
        magicBrushClickFunnelReportStruct.f56181g = magicBrushClickFunnelReportStruct.b("ClickId", clickId, true);
        magicBrushClickFunnelReportStruct.f56182h = role.getValue();
        magicBrushClickFunnelReportStruct.f56183i = eventType.getValue();
        magicBrushClickFunnelReportStruct.f56184j = action.getValue();
        magicBrushClickFunnelReportStruct.f56185k = i17;
        magicBrushClickFunnelReportStruct.f56186l = i18;
        magicBrushClickFunnelReportStruct.f56187m = magicBrushClickFunnelReportStruct.b("ExtraInfo", extraInfo, true);
        magicBrushClickFunnelReportStruct.f56188n = j16;
        magicBrushClickFunnelReportStruct.f56189o = magicBrushClickFunnelReportStruct.b("CardName", cardName, true);
        magicBrushClickFunnelReportStruct.k();
    }

    @Override // y33.i
    public void pf(String str, String str2, String str3, String str4, int i16, IMagicBrushMonitor$MagicPkgScene scene, int i17, int i18) {
        kotlin.jvm.internal.o.g(scene, "scene");
        MagicBootsPkgRecordStruct magicBootsPkgRecordStruct = new MagicBootsPkgRecordStruct();
        magicBootsPkgRecordStruct.f56158d = magicBootsPkgRecordStruct.b("PkgId", str, true);
        magicBootsPkgRecordStruct.f56159e = magicBootsPkgRecordStruct.b("BaseId", str2, true);
        magicBootsPkgRecordStruct.f56160f = magicBootsPkgRecordStruct.b("Version", str3, true);
        magicBootsPkgRecordStruct.f56161g = magicBootsPkgRecordStruct.b("Md5", str4, true);
        magicBootsPkgRecordStruct.f56162h = i16;
        magicBootsPkgRecordStruct.f56163i = scene.getValue();
        magicBootsPkgRecordStruct.f56164j = i17;
        magicBootsPkgRecordStruct.f56165k = i18;
        magicBootsPkgRecordStruct.k();
    }

    @Override // y33.i
    public void xb(String key, int i16, String str, float f16) {
        kotlin.jvm.internal.o.g(key, "key");
        if (ah(f16)) {
            long jA = kc.a();
            if (jA <= 0) {
                jA = System.currentTimeMillis();
            }
            m2.j("MicroMsg.MagicBrushMonitor", "MagicBrushMonitor kvReport key[" + key + "] value[" + i16 + "] extra[" + str + "] time[" + jA + ']', null);
            MagicBrushMonitorStruct magicBrushMonitorStruct = new MagicBrushMonitorStruct();
            magicBrushMonitorStruct.f56190d = magicBrushMonitorStruct.b("key", key, true);
            magicBrushMonitorStruct.f56191e = i16;
            magicBrushMonitorStruct.f56192f = magicBrushMonitorStruct.b("extra", str != null ? i0.s(str, ',', ';', false, 4, null) : null, true);
            magicBrushMonitorStruct.f56193g = jA;
            magicBrushMonitorStruct.k();
        }
    }
}
