package com.tencent.mm.plugin.appbrand.jsapi.msgsubscription;

import android.content.Context;
import android.net.Uri;
import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import ph5.n0;
import uw0.b1;
import uw0.c0;
import uw0.c1;
import uw0.p1;
import uw0.q0;
import wd1.g2;

/* loaded from: classes13.dex */
public final class f implements c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f77467a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.q f77468b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ GetSubscribeMsgListExecutor f77469c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f77470d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f77471e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SubscribeMsgRequestResult f77472f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f77473g;

    public f(boolean z16, di5.q qVar, GetSubscribeMsgListExecutor getSubscribeMsgListExecutor, Map map, List list, SubscribeMsgRequestResult subscribeMsgRequestResult, Context context) {
        this.f77467a = z16;
        this.f77468b = qVar;
        this.f77469c = getSubscribeMsgListExecutor;
        this.f77470d = map;
        this.f77471e = list;
        this.f77472f = subscribeMsgRequestResult;
        this.f77473g = context;
    }

    @Override // uw0.c1
    public void a(b1 b1Var, boolean z16, q0 item, boolean z17) {
        ge.n nVarI0;
        g2 g2VarS;
        ge.n nVarI02;
        g2 g2VarS2;
        kotlin.jvm.internal.o.g(b1Var, "switch");
        kotlin.jvm.internal.o.g(item, "item");
        if (b1Var == b1.f376294d && z16 && z17) {
            GetSubscribeMsgListExecutor getSubscribeMsgListExecutor = this.f77469c;
            p1 p1VarC = getSubscribeMsgListExecutor.c();
            getSubscribeMsgListExecutor.getClass();
            Context context = this.f77473g;
            if (context == null) {
                return;
            }
            c0 c0Var = new c0(context);
            if (r4.G().getBoolean("appbrand_subscribe_msg_force_notify_template_show_guide", false)) {
                return;
            }
            e eVar = getSubscribeMsgListExecutor.f77442i;
            if (eVar != null) {
                l lVar = new l(getSubscribeMsgListExecutor, c0Var);
                JsApiRequestSubscribeMessage$SubscribeMsgTask jsApiRequestSubscribeMessage$SubscribeMsgTask = ((q) eVar).f77494a;
                x xVar = jsApiRequestSubscribeMessage$SubscribeMsgTask.f77448h;
                if (xVar != null && (nVarI02 = xVar.I0()) != null && (g2VarS2 = nVarI02.S()) != null) {
                    ((wd1.c0) g2VarS2).d(new p(jsApiRequestSubscribeMessage$SubscribeMsgTask, lVar));
                }
                x xVar2 = jsApiRequestSubscribeMessage$SubscribeMsgTask.f77448h;
                if (xVar2 != null && (nVarI0 = xVar2.I0()) != null && (g2VarS = nVarI0.S()) != null) {
                    ((wd1.c0) g2VarS).c(p1VarC);
                }
            }
            c0Var.f376300g = new m(getSubscribeMsgListExecutor, p1VarC);
            r4.G().putBoolean("appbrand_subscribe_msg_force_notify_template_show_guide", true);
        }
    }

    @Override // uw0.c1
    public void b(int i16, List resultData) {
        kotlin.jvm.internal.o.g(resultData, "resultData");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(resultData);
        GetSubscribeMsgListExecutor getSubscribeMsgListExecutor = this.f77469c;
        int i17 = 3;
        if (i16 == 1 || i16 == 2 || i16 == 3) {
            boolean z16 = this.f77467a;
            di5.q qVar = this.f77468b;
            if (z16) {
                qVar.invoke(Integer.valueOf(i16 == 2 ? 3 : i16), arrayList, Boolean.valueOf(getSubscribeMsgListExecutor.c().A.isChecked()));
            } else {
                qVar.invoke(Integer.valueOf(i16), arrayList, Boolean.valueOf(getSubscribeMsgListExecutor.c().A.isChecked()));
            }
        }
        Map map = this.f77470d;
        List listQ0 = n0.Q0(map.keySet());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listQ0.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) map.get(Integer.valueOf(((Number) it.next()).intValue()));
            if (num != null) {
                arrayList2.add(Integer.valueOf(num.intValue()));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(this.f77472f.f67665h);
        getSubscribeMsgListExecutor.getClass();
        k kVar = new k(this.f77471e);
        ArrayList arrayList4 = new ArrayList();
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            SubscribeMsgTmpItem subscribeMsgTmpItem = (SubscribeMsgTmpItem) it5.next();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("templateType", String.valueOf(subscribeMsgTmpItem.f67684g));
            linkedHashMap.put("selected", String.valueOf(((Boolean) kVar.invoke(subscribeMsgTmpItem)).booleanValue()));
            linkedHashMap.put("templateID", subscribeMsgTmpItem.f67683f);
            arrayList4.add(linkedHashMap);
        }
        boolean zIsChecked = getSubscribeMsgListExecutor.c().A.isChecked();
        if (i16 == 1) {
            i17 = 1;
        } else if (i16 == 2) {
            i17 = 2;
        } else if (i16 != 3) {
            i17 = 0;
        }
        String strE0 = n0.e0(listQ0, "#", null, null, 0, null, null, 62, null);
        String strE02 = n0.e0(arrayList2, "#", null, null, 0, null, null, 62, null);
        com.tencent.mm.plugin.appbrand.profile.c cVar = (com.tencent.mm.plugin.appbrand.profile.c) uc.f.d(com.tencent.mm.plugin.appbrand.profile.c.class, true);
        if (cVar != null) {
            ((q91.d) cVar).c(17524, -1, Uri.encode(new JSONArray((Collection) arrayList4).toString()), Integer.valueOf(i17), Integer.valueOf(zIsChecked ? 1 : 0), -1, -1, getSubscribeMsgListExecutor.f77437d, "", strE0, strE02, 1, "", getSubscribeMsgListExecutor.f77439f, Integer.valueOf(getSubscribeMsgListExecutor.f77440g + 1000));
        }
    }
}
