package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class zu implements com.tencent.mm.ui.widget.picker.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.picker.b0 f161838a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SnsUserUI f161839b;

    public zu(SnsUserUI snsUserUI, com.tencent.mm.ui.widget.picker.b0 b0Var) {
        this.f161839b = snsUserUI;
        this.f161838a = b0Var;
    }

    @Override // com.tencent.mm.ui.widget.picker.z
    public void onResult(boolean z16, Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ui.SnsUserUI$14");
        if ((obj instanceof String) && (obj2 instanceof String)) {
            int i16 = SnsUserUI.U;
            SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            SnsUserUI snsUserUI = this.f161839b;
            pw3.p0 p0Var = snsUserUI.I;
            SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            if (((HashMap) p0Var.f331543c).get(obj) != null) {
                SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
                pw3.p0 p0Var2 = snsUserUI.I;
                SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
                if (((Map) ((HashMap) p0Var2.f331543c).get(obj)).get(obj2) != null) {
                    SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
                    pw3.p0 p0Var3 = snsUserUI.I;
                    SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
                    Long l16 = (Long) ((Map) ((HashMap) p0Var3.f331543c).get(obj)).get(obj2);
                    SnsMethodCalculate.markStartTimeMs("access$1702", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
                    snsUserUI.F = l16;
                    SnsMethodCalculate.markEndTimeMs("access$1702", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
                    SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
                    Long l17 = snsUserUI.F;
                    SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "SnsDatePicker select:[%s, %s, %s]", obj, obj2, l17);
                    com.tencent.mm.sdk.platformtools.q3 q3VarSd = com.tencent.mm.plugin.sns.model.l4.sd();
                    SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
                    Runnable runnable = snsUserUI.L;
                    SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
                    q3VarSd.removeCallbacks(runnable);
                    com.tencent.mm.plugin.sns.model.d6 d6VarR6 = SnsUserUI.R6(snsUserUI);
                    ((lv) SnsUserUI.M6(snsUserUI)).getType();
                    String strL6 = SnsUserUI.L6(snsUserUI);
                    boolean zO6 = SnsUserUI.O6(snsUserUI);
                    SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
                    Long l18 = snsUserUI.F;
                    SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
                    d6VarR6.g(2, strL6, 0, zO6, l18.longValue(), SnsUserUI.Q6(snsUserUI));
                    SnsUserUI.S6(snsUserUI, 0);
                    mm mmVarK6 = SnsUserUI.K6(snsUserUI);
                    mmVarK6.getClass();
                    SnsMethodCalculate.markStartTimeMs("switchSearchMode", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                    mmVarK6.I = true;
                    mmVarK6.f159930J = false;
                    rm rmVar = mmVarK6.G;
                    rmVar.getClass();
                    SnsMethodCalculate.markStartTimeMs("needAddSelf", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
                    rmVar.f160470h = false;
                    SnsMethodCalculate.markEndTimeMs("needAddSelf", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
                    SnsMethodCalculate.markEndTimeMs("switchSearchMode", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                    SnsUserUI.T6(snsUserUI).E(true);
                    SnsUserUI.N6(snsUserUI);
                }
            }
        }
        this.f161838a.d();
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ui.SnsUserUI$14");
    }
}
