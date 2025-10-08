package ee;

import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage;
import com.tencent.mm.plugin.appbrand.task.ipc.AppBrandFinishMessage;
import com.tencent.mm.plugin.appbrand.tipsmsg.AppBrandOnGetTipsMsg;
import com.tencent.mm.plugin.appbrand.tipsmsg.TipsMsgInfo;
import com.tencent.mm.sdk.platformtools.m2;
import ge.n;
import ic1.m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.o;
import ph5.n0;
import ym5.l;

/* loaded from: classes8.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f220579a = new g();

    /* renamed from: b, reason: collision with root package name */
    public static final c f220580b = new d();

    /* renamed from: c, reason: collision with root package name */
    public static final Set f220581c = Collections.synchronizedSet(new t0.d(0));

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(LuggageClientProcessMessage message) {
        Object next;
        TipsMsgInfo tipsMsgInfo;
        o.g(message, "message");
        Set runtimeList = f220581c;
        o.f(runtimeList, "runtimeList");
        Iterator it = runtimeList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (o.b(((n) next).f70470m, message.getF84015e())) {
                    break;
                }
            }
        }
        n nVar = (n) next;
        boolean z16 = true;
        if (nVar != null) {
            if (message instanceof a) {
                AppBrandFinishMessage appBrandFinishMessage = (AppBrandFinishMessage) ((a) message);
                String str = appBrandFinishMessage.f83839f;
                if ((str == null || str.length() == 0) == false) {
                    String str2 = appBrandFinishMessage.f83839f;
                    AppBrandInitConfigLU appBrandInitConfigLUA0 = nVar.a0();
                    if (!l.c(str2, appBrandInitConfigLUA0 != null ? appBrandInitConfigLUA0.f28808w : null)) {
                        z16 = false;
                    }
                }
            }
            if (z16) {
                message.b(nVar);
                return;
            }
            return;
        }
        m2.s("Luggage.LuggageClientProcessMessageDispatcher", "dispatch: dispatch message[%s]appId[%s] fail", message.getClass().getSimpleName(), message.getF84015e());
        if (message instanceof h) {
            ArrayList arrayList = ((AppBrandOnGetTipsMsg) ((h) message)).f84016f;
            ArrayList arrayList2 = true ^ arrayList.isEmpty() ? arrayList : null;
            if (arrayList2 != null && (tipsMsgInfo = (TipsMsgInfo) n0.V(arrayList2)) != null) {
                m.c(tipsMsgInfo);
            }
        }
        if (message instanceof a) {
            c cVar = f220580b;
            b bVar = new b(message.getF84015e(), ((AppBrandFinishMessage) ((a) message)).f83839f);
            d dVar = (d) cVar;
            dVar.getClass();
            dVar.f220576a.add(bVar);
        }
    }
}
