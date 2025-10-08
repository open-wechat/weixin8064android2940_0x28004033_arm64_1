package rr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class h0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f348781d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o0 f348782e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f348783f;

    public h0(r rVar, o0 o0Var, kotlin.jvm.internal.c0 c0Var) {
        this.f348781d = rVar;
        this.f348782e = o0Var;
        this.f348783f = c0Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        String strOptString;
        String strA;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl$dynamicUpdateDescText$2$1");
        mt3.p pVar = (mt3.p) obj;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl$dynamicUpdateDescText$2$1");
        StringBuilder sb6 = new StringBuilder("observe countTitle is ");
        JSONObject jSONObject = null;
        sb6.append(pVar != null ? pVar.a() : null);
        m2.j("TimelineRandomPickLayoutCtrl", sb6.toString(), null);
        String strA2 = pVar != null ? pVar.a() : null;
        boolean z16 = strA2 == null || strA2.length() == 0;
        kotlin.jvm.internal.c0 c0Var = this.f348783f;
        o0 o0Var = this.f348782e;
        r rVar = this.f348781d;
        if (z16) {
            boolean z17 = c0Var.f292771d;
            rVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getDoneDesc", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            String str = rVar.f348831i;
            SnsMethodCalculate.markEndTimeMs("getDoneDesc", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            o0.a(o0Var, z17, str, rVar.a());
        } else {
            try {
                jSONObject = new JSONObject(strA2);
            } catch (JSONException unused) {
            }
            if (jSONObject == null || (strOptString = jSONObject.optString("collectedCountInfo")) == null) {
                rVar.getClass();
                SnsMethodCalculate.markStartTimeMs("getDoneDesc", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
                strOptString = rVar.f348831i;
                SnsMethodCalculate.markEndTimeMs("getDoneDesc", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            }
            if (jSONObject == null || (strA = jSONObject.optString("involvedCountInfo")) == null) {
                strA = rVar.a();
            }
            o0.a(o0Var, c0Var.f292771d, strOptString, strA);
        }
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl$dynamicUpdateDescText$2$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl$dynamicUpdateDescText$2$1");
        return f0Var;
    }
}
