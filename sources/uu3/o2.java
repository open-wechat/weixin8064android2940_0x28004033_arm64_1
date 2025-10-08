package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class o2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f375961d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(kotlin.jvm.internal.c0 c0Var) {
        super(1);
        this.f375961d = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$checkAnimations$1$1");
        JSONObject anim = (JSONObject) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$checkAnimations$1$1");
        kotlin.jvm.internal.o.g(anim, "anim");
        v2 v2Var = v2.f376047a;
        SnsMethodCalculate.markStartTimeMs("access$getValidAnimations$p", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
        List list = v2.f376049c;
        SnsMethodCalculate.markEndTimeMs("access$getValidAnimations$p", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
        if (!list.contains(anim.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME))) {
            this.f375961d.f292771d = false;
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$checkAnimations$1$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$checkAnimations$1$1");
        return f0Var;
    }
}
