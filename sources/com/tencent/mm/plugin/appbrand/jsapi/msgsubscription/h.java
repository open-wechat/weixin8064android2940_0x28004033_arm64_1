package com.tencent.mm.plugin.appbrand.jsapi.msgsubscription;

import com.tencent.mm.msgsubscription.SubscribeMsgRequestDialogUiData;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import java.util.List;
import oh5.f0;

/* loaded from: classes13.dex */
public final class h extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GetSubscribeMsgListExecutor f77476d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SubscribeMsgRequestResult f77477e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(GetSubscribeMsgListExecutor getSubscribeMsgListExecutor, SubscribeMsgRequestResult subscribeMsgRequestResult) {
        super(3);
        this.f77476d = getSubscribeMsgListExecutor;
        this.f77477e = subscribeMsgRequestResult;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        List items = (List) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        kotlin.jvm.internal.o.g(items, "items");
        SubscribeMsgRequestDialogUiData subscribeMsgRequestDialogUiDataA = SubscribeMsgRequestDialogUiData.f67653g.a(iIntValue, items, zBooleanValue);
        GetSubscribeMsgListExecutor getSubscribeMsgListExecutor = this.f77476d;
        e eVar = getSubscribeMsgListExecutor.f77442i;
        if (eVar != null) {
            ((q) eVar).a(getSubscribeMsgListExecutor.f77437d, this.f77477e.f67665h, subscribeMsgRequestDialogUiDataA);
        }
        return f0.f319900a;
    }
}
