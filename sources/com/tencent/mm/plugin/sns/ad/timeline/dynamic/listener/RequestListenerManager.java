package com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener;

import android.app.Activity;
import android.util.ArrayMap;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import ku3.b;

/* loaded from: classes4.dex */
public class RequestListenerManager implements x {

    /* renamed from: e, reason: collision with root package name */
    public static final Map f153466e = new ArrayMap();

    /* renamed from: d, reason: collision with root package name */
    public final b f153467d = new b();

    private RequestListenerManager() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RequestListenerManager a(Activity activity) {
        SnsMethodCalculate.markStartTimeMs("getInstance", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.RequestListenerManager");
        if (!(activity instanceof y)) {
            SnsMethodCalculate.markEndTimeMs("getInstance", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.RequestListenerManager");
            return null;
        }
        Map map = f153466e;
        RequestListenerManager requestListenerManager = (RequestListenerManager) ((ArrayMap) map).get(Integer.valueOf(activity.hashCode()));
        if (requestListenerManager == null) {
            SnsMethodCalculate.markStartTimeMs("newInstance", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.RequestListenerManager");
            if (activity instanceof y) {
                RequestListenerManager requestListenerManagerB = b((y) activity);
                SnsMethodCalculate.markEndTimeMs("newInstance", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.RequestListenerManager");
                requestListenerManager = requestListenerManagerB;
            } else {
                SnsMethodCalculate.markEndTimeMs("newInstance", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.RequestListenerManager");
                requestListenerManager = null;
            }
            if (requestListenerManager != null) {
                m2.j("RequestListenerManager", "new one RequestListenerManager instance!!!", null);
                ((ArrayMap) map).put(Integer.valueOf(activity.hashCode()), requestListenerManager);
            }
        }
        SnsMethodCalculate.markEndTimeMs("getInstance", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.RequestListenerManager");
        return requestListenerManager;
    }

    public static RequestListenerManager b(y yVar) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("newInstanceInner", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.RequestListenerManager");
        try {
            if (yVar == null) {
                m2.s("RequestListenerManager", "the input life cycle owner is null!", null);
                SnsMethodCalculate.markEndTimeMs("newInstanceInner", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.RequestListenerManager");
                return null;
            }
            RequestListenerManager requestListenerManager = new RequestListenerManager();
            SnsMethodCalculate.markStartTimeMs("attachToOwner", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.RequestListenerManager");
            try {
                yVar.getLifecycle().a(requestListenerManager);
                SnsMethodCalculate.markEndTimeMs("attachToOwner", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.RequestListenerManager");
                z16 = true;
            } catch (Throwable unused) {
                m2.e("RequestListenerManager", "RequestListenerManager attachToOwner failed!", null);
                SnsMethodCalculate.markEndTimeMs("attachToOwner", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.RequestListenerManager");
                z16 = false;
            }
            if (z16) {
                SnsMethodCalculate.markEndTimeMs("newInstanceInner", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.RequestListenerManager");
                return requestListenerManager;
            }
            SnsMethodCalculate.markEndTimeMs("newInstanceInner", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.RequestListenerManager");
            return null;
        } catch (Throwable unused2) {
            m2.e("RequestListenerManager", "new one instance of RequestListenerManager failed!", null);
            SnsMethodCalculate.markEndTimeMs("newInstanceInner", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.RequestListenerManager");
            return null;
        }
    }

    @l0(m.ON_DESTROY)
    public final void doDestroy(y yVar) {
        SnsMethodCalculate.markStartTimeMs("doDestroy", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.RequestListenerManager");
        try {
            SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.RequestListenerManager");
            b bVar = this.f153467d;
            if (bVar != null) {
                SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.ResultWeakListenerCache");
                ((HashMap) bVar.f294169a).clear();
                SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.ResultWeakListenerCache");
            }
            SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.RequestListenerManager");
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("doDestroy", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.listener.RequestListenerManager");
    }
}
