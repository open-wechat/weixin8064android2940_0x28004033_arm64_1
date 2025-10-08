package ju3;

import android.app.Activity;
import android.text.TextUtils;
import bv3.b0;
import com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.RequestListenerManager;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import iu3.f;
import iu3.h;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import lu3.b;
import lu3.c;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ot3.r;
import pw3.x0;
import wq4.v2;

/* loaded from: classes4.dex */
public class a implements f, h {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f284317a;

    public a(Activity activity) {
        this.f284317a = new WeakReference(activity);
    }

    @Override // iu3.h
    public void a(int i16, String str, List list) {
        SnsMethodCalculate.markStartTimeMs("onResponse", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.action.TopicCardRequestAction");
        if (i16 == 0) {
            if (!TextUtils.isEmpty(str) && !b0.b(list)) {
                c(str, list);
                SnsMethodCalculate.markEndTimeMs("onResponse", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.action.TopicCardRequestAction");
                return;
            }
        }
        m2.s("SnsAd.TopicCardRequestAction", "the data is empty, or request failed!!! Do nothing!!", null);
        SnsMethodCalculate.markEndTimeMs("onResponse", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.action.TopicCardRequestAction");
    }

    public void b(int i16, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("doRequestAction", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.action.TopicCardRequestAction");
        if (snsInfo != null && snsInfo.getAdXml() != null) {
            try {
                String strT0 = x0.t0(snsInfo.field_snsId);
                ADInfo adInfo = snsInfo.getAdInfo(i16);
                String uxinfo = (adInfo == null || !TextUtils.isEmpty(adInfo.uxInfo)) ? snsInfo.getUxinfo() : adInfo.uxInfo;
                snsInfo.getAdXml();
                SnsMethodCalculate.markStartTimeMs("makeRequestParam", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.action.TopicCardRequestAction");
                v2 v2Var = new v2();
                SnsMethodCalculate.markStartTimeMs("acquireActionType", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.action.TopicCardRequestAction");
                SnsMethodCalculate.markEndTimeMs("acquireActionType", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.action.TopicCardRequestAction");
                v2Var.f412163d = 3;
                v2Var.f412164e = "";
                v2[] v2VarArr = {v2Var};
                SnsMethodCalculate.markEndTimeMs("makeRequestParam", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.action.TopicCardRequestAction");
                SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.action.TopicCardRequestAction");
                if (TextUtils.isEmpty(strT0) || TextUtils.isEmpty(uxinfo)) {
                    m2.s("SnsAd.TopicCardRequestAction", "are you sure input param is valid???", null);
                    SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.action.TopicCardRequestAction");
                } else {
                    new r(strT0, uxinfo, v2VarArr).N(this);
                    SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.action.TopicCardRequestAction");
                }
            } catch (Throwable unused) {
            }
        }
        SnsMethodCalculate.markEndTimeMs("doRequestAction", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.action.TopicCardRequestAction");
    }

    public final void c(String str, List list) {
        c cVar;
        WeakReference weakReference;
        WeakReference weakReference2;
        ku3.a aVar;
        SnsMethodCalculate.markStartTimeMs("onResponseSuccess", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.action.TopicCardRequestAction");
        v2 v2Var = (v2) list.get(0);
        if (v2Var != null) {
            int i16 = v2Var.f412163d;
            SnsMethodCalculate.markStartTimeMs("acquireActionType", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.action.TopicCardRequestAction");
            SnsMethodCalculate.markEndTimeMs("acquireActionType", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.action.TopicCardRequestAction");
            if (i16 == 3 && !TextUtils.isEmpty(v2Var.f412164e)) {
                String str2 = v2Var.f412164e;
                SnsMethodCalculate.markStartTimeMs("parseResult", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.action.TopicCardRequestAction");
                try {
                    System.currentTimeMillis();
                    cVar = new c();
                    JSONObject jSONObject = new JSONObject(str2);
                    if (jSONObject.has("relationText")) {
                        cVar.f300754a = jSONObject.getString("relationText");
                    }
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("finderTopicResList");
                    if (jSONArrayOptJSONArray != null) {
                        int length = jSONArrayOptJSONArray.length();
                        for (int i17 = 0; i17 < length; i17++) {
                            b bVar = new b();
                            JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i17);
                            bVar.f300747a = jSONObject2.optString("avatar");
                            bVar.f300748b = jSONObject2.optString("nickname");
                            bVar.f300749c = jSONObject2.optString("tag");
                            bVar.f300750d = jSONObject2.optString("desc");
                            bVar.f300751e = jSONObject2.optString("barBgColor");
                            bVar.f300752f = jSONObject2.optString("duration");
                            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("imageInfo");
                            if (jSONObjectOptJSONObject != null) {
                                lu3.a aVar2 = new lu3.a();
                                bVar.f300753g = aVar2;
                                aVar2.f300741a = jSONObjectOptJSONObject.optString("mid", "");
                                bVar.f300753g.f300742b = jSONObjectOptJSONObject.optString("url", "");
                                bVar.f300753g.f300743c = jSONObjectOptJSONObject.optString("thumb");
                                bVar.f300753g.f300744d = jSONObjectOptJSONObject.optInt("width", 0);
                                bVar.f300753g.f300745e = jSONObjectOptJSONObject.optInt("height", 0);
                                bVar.f300753g.f300746f = jSONObjectOptJSONObject.optInt("totalSize", 0);
                            }
                            ((ArrayList) cVar.f300755b).add(bVar);
                        }
                    }
                    System.currentTimeMillis();
                    SnsMethodCalculate.markEndTimeMs("parseResult", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.action.TopicCardRequestAction");
                } catch (JSONException unused) {
                    SnsMethodCalculate.markEndTimeMs("parseResult", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.action.TopicCardRequestAction");
                    cVar = null;
                }
                if (cVar != null && (weakReference = this.f284317a) != null) {
                    cVar.toString();
                    RequestListenerManager requestListenerManagerA = RequestListenerManager.a((Activity) weakReference.get());
                    if (requestListenerManagerA != null) {
                        SnsMethodCalculate.markStartTimeMs("notify", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.RequestListenerManager");
                        ku3.b bVar2 = requestListenerManagerA.f153467d;
                        if (bVar2 != null) {
                            SnsMethodCalculate.markStartTimeMs("notify", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.ResultWeakListenerCache");
                            if (!TextUtils.isEmpty(str) && (weakReference2 = (WeakReference) ((HashMap) bVar2.f294169a).get(str)) != null && (aVar = (ku3.a) weakReference2.get()) != null) {
                                xu3.c cVar2 = (xu3.c) aVar;
                                SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardDynamicRequestHelper");
                                try {
                                    cVar2.c(str, cVar);
                                } catch (Throwable unused2) {
                                    m2.e("SnsAd.TopicCardDynamic", "the on result failed!", null);
                                }
                                SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardDynamicRequestHelper");
                            }
                            SnsMethodCalculate.markEndTimeMs("notify", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.ResultWeakListenerCache");
                        }
                        SnsMethodCalculate.markEndTimeMs("notify", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.RequestListenerManager");
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onResponseSuccess", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.action.TopicCardRequestAction");
    }
}
