package ls3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.Map;
import ms3.a0;
import ms3.k;
import ms3.m;
import ms3.o;
import ms3.q;
import ms3.s;
import ms3.x;
import ms3.z;
import oh5.l;
import org.json.JSONObject;
import ph5.c1;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f300274a = new e();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f300275b = c1.k(new l("opEndQRScan", x.class), new l("opGetLocation", ms3.h.class), new l("opGetDeviceInfo", ms3.f.class), new l("requestBindPhoneNumber", s.class), new l("openWheelPicker", m.class), new l("getCanAutoFillData", ms3.e.class), new l("setCanAutoFillData", z.class), new l("opOpenFinderProfile", k.class), new l("opFinderFollow", ms3.c.class), new l("opQueryFinderFollowState", o.class), new l("opUpdateContentHeight", a0.class), new l("controlFloatComponent", ms3.a.class), new l("requestAppointment", q.class), new l("performAction", ms3.i.class));

    public final void a(d context, String method, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormJsApiSet");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(method, "method");
        kotlin.jvm.internal.o.g(data, "data");
        if (method.length() == 0) {
            m2.e("SnsAd.FormJsApi", "the form js api name is empty!!!", null);
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormJsApiSet");
            return;
        }
        Class cls = (Class) ((LinkedHashMap) f300275b).get(method);
        if (cls != null) {
            try {
                ((h) cls.newInstance()).a(context, data);
            } catch (Throwable th6) {
                m2.e("SnsAd.FormJsApi", "the exception is " + th6.getMessage(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormJsApiSet");
    }
}
