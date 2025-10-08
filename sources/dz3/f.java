package dz3;

import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final f f217593d = new f();

    public f() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntrance$finderEntranceData$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntrance$finderEntranceData$2");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        String strFa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_clip_page_finder_promotion_entrance, "", true);
        i iVar = new i(0, 0, 0, 0, 15, null);
        if (!x8.K0(strFa)) {
            try {
                JSONObject jSONObject = new JSONObject(strFa);
                int i16 = jSONObject.getInt("enable");
                SnsMethodCalculate.markStartTimeMs("setFinderEntranceEnableType", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntranceData");
                iVar.f217603a = i16;
                SnsMethodCalculate.markEndTimeMs("setFinderEntranceEnableType", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntranceData");
                int i17 = jSONObject.getInt("max_count_no_user");
                SnsMethodCalculate.markStartTimeMs("setFinderEntranceMaxCountNoUser", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntranceData");
                iVar.f217604b = i17;
                SnsMethodCalculate.markEndTimeMs("setFinderEntranceMaxCountNoUser", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntranceData");
                int i18 = jSONObject.getInt("max_count_no_feed");
                SnsMethodCalculate.markStartTimeMs("setFinderEntranceMaxCountNoFeed", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntranceData");
                iVar.f217605c = i18;
                SnsMethodCalculate.markEndTimeMs("setFinderEntranceMaxCountNoFeed", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntranceData");
                int i19 = jSONObject.getInt("max_count_normal");
                SnsMethodCalculate.markStartTimeMs("setFinderEntranceMaxCountNormal", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntranceData");
                iVar.f217606d = i19;
                SnsMethodCalculate.markEndTimeMs("setFinderEntranceMaxCountNormal", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntranceData");
            } catch (Exception e16) {
                m2.s("MicroMsg.Improve.ToolBarUIC", "parse SnsFinderEntranceConfig fail. %s", e16.getMessage());
            }
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntrance$finderEntranceData$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntrance$finderEntranceData$2");
        return iVar;
    }
}
