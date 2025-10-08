package xu3;

import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.RequestListenerManager;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import pw3.x0;

/* loaded from: classes4.dex */
public class c implements ku3.a {

    /* renamed from: a */
    public final WeakReference f427703a;

    /* renamed from: b */
    public final TextView f427704b;

    /* renamed from: c */
    public final RecyclerView f427705c;

    /* renamed from: d */
    public SnsInfo f427706d;

    /* renamed from: e */
    public final iu3.f f427707e;

    public c(Activity activity, TextView textView, RecyclerView recyclerView) {
        if (activity != null) {
            this.f427703a = new WeakReference(activity);
            this.f427707e = new ju3.a(activity);
        }
        this.f427704b = textView;
        this.f427705c = recyclerView;
    }

    public void a(SnsInfo snsInfo, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("doDynamicRequest", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardDynamicRequestHelper");
        try {
            b(snsInfo, z16);
        } catch (Throwable unused) {
            m2.e("SnsAd.TopicCardDynamic", "doDynamicRequest failed!!!", null);
        }
        SnsMethodCalculate.markEndTimeMs("doDynamicRequest", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardDynamicRequestHelper");
    }

    public final void b(SnsInfo snsInfo, boolean z16) {
        Activity activity;
        String strV;
        String str;
        SnsMethodCalculate.markStartTimeMs("doDynamicRequestInternal", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardDynamicRequestHelper");
        if (snsInfo == null) {
            m2.s("SnsAd.TopicCardDynamic", "Are you OK??? The input sns info or listener is null!!", null);
            SnsMethodCalculate.markEndTimeMs("doDynamicRequestInternal", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardDynamicRequestHelper");
            return;
        }
        iu3.f fVar = this.f427707e;
        if (fVar == null) {
            m2.s("SnsAd.TopicCardDynamic", "Are you OK??? I think the activity is null, which is input in constructor!!!!", null);
            SnsMethodCalculate.markEndTimeMs("doDynamicRequestInternal", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardDynamicRequestHelper");
            return;
        }
        String strV2 = x0.V(snsInfo);
        if (TextUtils.isEmpty(strV2) || "0".equals(strV2)) {
            m2.s("SnsAd.TopicCardDynamic", "the sns id is empty!! Are you sure?", null);
            SnsMethodCalculate.markEndTimeMs("doDynamicRequestInternal", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardDynamicRequestHelper");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("getActivity", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardDynamicRequestHelper");
        WeakReference weakReference = this.f427703a;
        if (weakReference == null) {
            SnsMethodCalculate.markEndTimeMs("getActivity", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardDynamicRequestHelper");
            activity = null;
        } else {
            activity = (Activity) weakReference.get();
            SnsMethodCalculate.markEndTimeMs("getActivity", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardDynamicRequestHelper");
        }
        if (activity == null) {
            m2.s("SnsAd.TopicCardDynamic", "the context is null! Is activity destroyed?", null);
            SnsMethodCalculate.markEndTimeMs("doDynamicRequestInternal", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardDynamicRequestHelper");
            return;
        }
        RequestListenerManager requestListenerManagerA = RequestListenerManager.a(activity);
        if (requestListenerManagerA == null) {
            m2.s("SnsAd.TopicCardDynamic", "OK, i fu le you!!! the activity is not life cycle owner!", null);
            SnsMethodCalculate.markEndTimeMs("doDynamicRequestInternal", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardDynamicRequestHelper");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("register", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.RequestListenerManager");
        ku3.b bVar = requestListenerManagerA.f153467d;
        if (bVar != null) {
            SnsMethodCalculate.markStartTimeMs("register", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.ResultWeakListenerCache");
            if (TextUtils.isEmpty(strV2)) {
                SnsMethodCalculate.markEndTimeMs("register", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.ResultWeakListenerCache");
            } else {
                HashMap map = (HashMap) bVar.f294169a;
                WeakReference weakReference2 = (WeakReference) map.get(strV2);
                if (weakReference2 == null || weakReference2.get() != this) {
                    SnsMethodCalculate.markStartTimeMs("valueToKey", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.ResultWeakListenerCache");
                    Iterator it = map.entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            SnsMethodCalculate.markEndTimeMs("valueToKey", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.ResultWeakListenerCache");
                            str = null;
                            break;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry != null && entry.getValue() == this) {
                            str = (String) entry.getKey();
                            SnsMethodCalculate.markEndTimeMs("valueToKey", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.ResultWeakListenerCache");
                            break;
                        }
                    }
                    if (!TextUtils.isEmpty(str) && !str.equals(strV2)) {
                        map.remove(str);
                    }
                    map.put(strV2, new WeakReference(this));
                    SnsMethodCalculate.markEndTimeMs("register", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.ResultWeakListenerCache");
                } else {
                    SnsMethodCalculate.markEndTimeMs("register", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.ResultWeakListenerCache");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("register", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.RequestListenerManager");
        iu3.g gVarE = iu3.g.e();
        if (gVarE == null) {
            m2.s("SnsAd.TopicCardDynamic", "OK, i fule you!!! the request manager is null. Isn't the RequestManager singleton?", null);
            SnsMethodCalculate.markEndTimeMs("doDynamicRequestInternal", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardDynamicRequestHelper");
            return;
        }
        this.f427706d = snsInfo;
        SnsMethodCalculate.markStartTimeMs("doDynamicRequestAction", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
        if (snsInfo.getAdXml() == null) {
            m2.s("SnsAd.DynamicUpdate", "the sns info or request action is null, please check it !!!", null);
            SnsMethodCalculate.markEndTimeMs("doDynamicRequestAction", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
        } else {
            try {
                strV = x0.V(snsInfo);
            } catch (Throwable unused) {
            }
            if (TextUtils.isEmpty(strV) || "0".equals(strV)) {
                m2.s("SnsAd.DynamicUpdate", "the sns id is empty, is it right?", null);
                SnsMethodCalculate.markEndTimeMs("doDynamicRequestAction", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
            } else {
                ADXml adXml = snsInfo.getAdXml();
                ju3.a aVar = (ju3.a) fVar;
                SnsMethodCalculate.markStartTimeMs("acquireActionType", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.action.TopicCardRequestAction");
                SnsMethodCalculate.markEndTimeMs("acquireActionType", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.action.TopicCardRequestAction");
                if (gVarE.f(strV, 3, adXml.adDynamicUpdateInfo, z16)) {
                    aVar.b(0, snsInfo);
                    SnsMethodCalculate.markEndTimeMs("doDynamicRequestAction", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
                } else {
                    m2.j("SnsAd.DynamicUpdate", "the request is too frequently, snsId is " + strV, null);
                    SnsMethodCalculate.markEndTimeMs("doDynamicRequestAction", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("doDynamicRequestInternal", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardDynamicRequestHelper");
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(java.lang.String r17, java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xu3.c.c(java.lang.String, java.lang.Object):void");
    }
}
