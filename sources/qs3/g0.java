package qs3;

import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public static final g0 f339551a = new g0();

    public final void a(String eventName, JSONObject jSONObject) {
        Object objM311constructorimpl;
        i40.g0 g0Var;
        Long l16;
        SnsMethodCalculate.markStartTimeMs("publishVangoghPageEvent", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageEventPublisher");
        kotlin.jvm.internal.o.g(eventName, "eventName");
        try {
            Result.Companion companion = Result.INSTANCE;
            g0Var = (i40.g0) n0.c(i40.g0.class);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (g0Var == null) {
            SnsMethodCalculate.markEndTimeMs("publishVangoghPageEvent", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageEventPublisher");
            return;
        }
        Iterator it = ((com.tencent.mm.feature.lite.i) g0Var).sb("wxalite0c45e912005759856ea55eb382e8c509").iterator();
        while (true) {
            if (!it.hasNext()) {
                l16 = null;
                break;
            } else {
                l16 = (Long) it.next();
                if (l16 != null) {
                    break;
                }
            }
        }
        if (l16 == null) {
            SnsMethodCalculate.markEndTimeMs("publishVangoghPageEvent", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageEventPublisher");
            return;
        }
        long jLongValue = l16.longValue();
        SnsMethodCalculate.markStartTimeMs("onEvent", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppEventSender");
        try {
            ((com.tencent.mm.feature.lite.i) ((i40.g0) n0.c(i40.g0.class))).Ad(jLongValue, eventName, jSONObject);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onEvent", "com.tencent.mm.plugin.sns.ad.liteapp.jsapi.LiteAppEventSender");
        m2.j("SnsAd.VangoghPageEventPublisher", "the event name is " + eventName + ", params is " + jSONObject, null);
        objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            pw3.p.c("catching_tag", Result.m314exceptionOrNullimpl(objM311constructorimpl));
        }
        Result.m317isFailureimpl(objM311constructorimpl);
        SnsMethodCalculate.markEndTimeMs("publishVangoghPageEvent", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageEventPublisher");
    }
}
