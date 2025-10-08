package cs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;
import pp2.g5;
import pp2.ua;

/* loaded from: classes4.dex */
public final class u1 implements g5 {

    /* renamed from: a */
    public final /* synthetic */ JSONObject f205853a;

    /* renamed from: b */
    public final /* synthetic */ di5.l f205854b;

    public u1(JSONObject jSONObject, di5.l lVar) {
        this.f205853a = jSONObject;
        this.f205854b = lVar;
    }

    @Override // pp2.g5
    public final void a(ua uaVar) {
        SnsMethodCalculate.markStartTimeMs("onDone", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderUserInfo$queryFinderContact$1");
        JSONObject jSONObject = this.f205853a;
        if (uaVar != null) {
            try {
                jSONObject.put("followType", 1);
                jSONObject.put("followFlag", ((b32.s1) uaVar).field_follow_Flag);
                jSONObject.put("friendFollowCount", ((b32.s1) uaVar).field_friendFollowCount);
                jSONObject.put("feedCount", ((b32.s1) uaVar).field_feedCount);
                jSONObject.put("errCode", ((b32.s1) uaVar).f11637x2 ? 0 : 1);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.FinderUser", "queryFinderContact, exp is " + th6, null);
            }
        }
        this.f205854b.invoke(jSONObject);
        SnsMethodCalculate.markEndTimeMs("onDone", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderUserInfo$queryFinderContact$1");
    }
}
