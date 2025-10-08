package ms3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import ph5.c1;

/* loaded from: classes4.dex */
public final class k implements ls3.h {
    @Override // ls3.h
    public void a(ls3.d jsApiContext, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiOpenFinderProfile");
        kotlin.jvm.internal.o.g(jsApiContext, "jsApiContext");
        kotlin.jvm.internal.o.g(data, "data");
        String strB = jsApiContext.b();
        Context contextC = jsApiContext.c();
        qs3.l lVarE = jsApiContext.e();
        if (lVarE == null) {
            lVarE = new qs3.l();
        }
        if (contextC == null) {
            m2.e("SnsAdForm.OpenFinderProfile", "the context is null!!", null);
            jsApiContext.a("context is null!!!", c1.k(new oh5.l("ret", -2), new oh5.l("err_msg", "context is null")));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiOpenFinderProfile");
        } else {
            m2.j("SnsAdForm.OpenFinderProfile", "the open finder profile called!!", null);
            gs3.e.d(contextC, strB, data, new j(jsApiContext), lVarE);
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiOpenFinderProfile");
        }
    }
}
