package com.tencent.mm.plugin.appbrand.jsapi.msgsubscription;

import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestDialogUiData;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import java.util.ArrayList;
import java.util.List;
import ph5.n0;
import uw0.p1;
import wd1.b2;
import wd1.c0;
import wd1.g2;

/* loaded from: classes13.dex */
public final class q implements e {

    /* renamed from: a */
    public final /* synthetic */ JsApiRequestSubscribeMessage$SubscribeMsgTask f77494a;

    public q(JsApiRequestSubscribeMessage$SubscribeMsgTask jsApiRequestSubscribeMessage$SubscribeMsgTask) {
        this.f77494a = jsApiRequestSubscribeMessage$SubscribeMsgTask;
    }

    public void a(String username, List items, SubscribeMsgRequestDialogUiData subscribeMsgRequestDialogUiData) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(items, "items");
        JsApiRequestSubscribeMessage$SubscribeMsgTask jsApiRequestSubscribeMessage$SubscribeMsgTask = this.f77494a;
        SubscribeMsgExecutor subscribeMsgExecutor = jsApiRequestSubscribeMessage$SubscribeMsgTask.f77452o;
        if (subscribeMsgExecutor != null) {
            List listT0 = n0.T0(items);
            ArrayList arrayList = (ArrayList) subscribeMsgExecutor.f77458h;
            arrayList.clear();
            arrayList.addAll(listT0);
        }
        SubscribeMsgExecutor subscribeMsgExecutor2 = jsApiRequestSubscribeMessage$SubscribeMsgTask.f77452o;
        if (subscribeMsgExecutor2 != null) {
            SubscribeMsgRequestResult subscribeMsgRequestResult = jsApiRequestSubscribeMessage$SubscribeMsgTask.f77447g;
            subscribeMsgExecutor2.f77457g = subscribeMsgRequestResult != null ? subscribeMsgRequestResult.f67672r : null;
        }
        if (subscribeMsgExecutor2 != null) {
            subscribeMsgExecutor2.f77455e = subscribeMsgRequestDialogUiData;
        }
        jsApiRequestSubscribeMessage$SubscribeMsgTask.f77446f = 1;
        jsApiRequestSubscribeMessage$SubscribeMsgTask.b();
    }

    public void b(b2 dialog) {
        ge.n runtime;
        g2 g2VarS;
        nb1.g gVar;
        kotlin.jvm.internal.o.g(dialog, "dialog");
        JsApiRequestSubscribeMessage$SubscribeMsgTask jsApiRequestSubscribeMessage$SubscribeMsgTask = this.f77494a;
        x xVar = jsApiRequestSubscribeMessage$SubscribeMsgTask.f77448h;
        boolean z16 = false;
        if (xVar != null && (gVar = xVar.C) != null && gVar.isLargeScreenWindow()) {
            z16 = true;
        }
        if (z16) {
            p1 p1Var = dialog instanceof p1 ? (p1) dialog : null;
            if (p1Var != null) {
                p1Var.j(1);
            }
        }
        x xVar2 = jsApiRequestSubscribeMessage$SubscribeMsgTask.f77448h;
        if (xVar2 == null || (runtime = xVar2.getRuntime()) == null || (g2VarS = runtime.S()) == null) {
            return;
        }
        ((c0) g2VarS).b(dialog);
    }
}
