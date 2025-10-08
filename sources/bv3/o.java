package bv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f18325d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(kotlin.jvm.internal.c0 c0Var) {
        super(1);
        this.f18325d = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.utils.AdExprUtilKt$enableAdTextClickableByTemplate$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.utils.AdExprUtilKt$enableAdTextClickableByTemplate$1");
        if (obj instanceof JSONObject) {
            int iOptInt = ((JSONObject) obj).optInt("area-type");
            SnsMethodCalculate.markStartTimeMs("getAREA_TYPE_TEXT", "com.tencent.mm.plugin.sns.ad.utils.AdClickableAreas");
            SnsMethodCalculate.markEndTimeMs("getAREA_TYPE_TEXT", "com.tencent.mm.plugin.sns.ad.utils.AdClickableAreas");
            if (iOptInt == 1) {
                this.f18325d.f292771d = true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.utils.AdExprUtilKt$enableAdTextClickableByTemplate$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.utils.AdExprUtilKt$enableAdTextClickableByTemplate$1");
        return f0Var;
    }
}
