package ms3;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;
import ph5.c1;

/* loaded from: classes4.dex */
public final class m implements ls3.h {
    @Override // ls3.h
    public void a(ls3.d jsApiContext, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiOpenWheelPicker");
        kotlin.jvm.internal.o.g(jsApiContext, "jsApiContext");
        kotlin.jvm.internal.o.g(data, "data");
        Context contextC = jsApiContext.c();
        String strB = jsApiContext.b();
        if (contextC instanceof Activity) {
            sx3.e.a(contextC, strB, data, new l(jsApiContext));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiOpenWheelPicker");
        } else {
            jsApiContext.a("the context is invalid!", c1.k(new oh5.l("ret", -1)));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiOpenWheelPicker");
        }
    }
}
