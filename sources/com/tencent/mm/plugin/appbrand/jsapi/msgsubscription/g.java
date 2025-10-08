package com.tencent.mm.plugin.appbrand.jsapi.msgsubscription;

import android.text.TextUtils;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import java.util.Iterator;
import java.util.Map;
import uw0.o0;

/* loaded from: classes10.dex */
public final class g implements o0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SubscribeMsgRequestResult f77474a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map f77475b;

    public g(SubscribeMsgRequestResult subscribeMsgRequestResult, Map map) {
        this.f77474a = subscribeMsgRequestResult;
        this.f77475b = map;
    }

    @Override // uw0.o0
    public void a(String templateId, boolean z16, int i16) {
        Object next;
        kotlin.jvm.internal.o.g(templateId, "templateId");
        Iterator it = this.f77474a.f67665h.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (TextUtils.equals(((SubscribeMsgTmpItem) next).f67683f, templateId)) {
                    break;
                }
            }
        }
        if (((SubscribeMsgTmpItem) next) != null) {
            Integer numValueOf = Integer.valueOf(i16);
            Integer numValueOf2 = Integer.valueOf(i16);
            Map map = this.f77475b;
            Integer num = (Integer) map.get(numValueOf2);
            map.put(numValueOf, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        }
    }
}
