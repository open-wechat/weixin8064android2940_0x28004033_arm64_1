package com.tencent.mm.plugin.appbrand.jsapi.biz;

import android.content.Intent;
import com.tencent.mm.app.p7;
import com.tencent.mm.plugin.account.bind.ui.BindMContactUI;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import vr.v1;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007\u00a2\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014J\"\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/biz/r0;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Loh5/f0;", "handleRequest", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "mmOnActivityResult", "<init>", "()V", "d", "com/tencent/mm/plugin/appbrand/jsapi/biz/q0", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class r0 extends com.tencent.mm.plugin.appbrand.ipc.v {

    /* renamed from: d */
    public static final q0 f75496d = new q0(null);

    /* renamed from: e */
    private static final String f75497e = "BindPhoneTask";

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        if (((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.c()) {
            finishProcess(new JsApiStartBindPhone$BindPhoneResult(1, 0));
            return;
        }
        Intent intent = new Intent();
        getActivityContext().mmSetOnActivityResultCallback(this);
        JsApiStartBindPhone$BindPhoneRequest jsApiStartBindPhone$BindPhoneRequest = appBrandProxyUIProcessTask$ProcessRequest instanceof JsApiStartBindPhone$BindPhoneRequest ? (JsApiStartBindPhone$BindPhoneRequest) appBrandProxyUIProcessTask$ProcessRequest : null;
        Integer numValueOf = jsApiStartBindPhone$BindPhoneRequest != null ? Integer.valueOf(jsApiStartBindPhone$BindPhoneRequest.getEnterType()) : null;
        a[] aVarArr = a.f75463d;
        if (numValueOf == null || numValueOf.intValue() != 1) {
            ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.f(intent, getActivityContext(), 1000);
            return;
        }
        intent.putExtra("back_to_status", false);
        p7 p7Var = ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d;
        MMActivity activityContext = getActivityContext();
        p7Var.getClass();
        if (activityContext != null) {
            intent.setClass(activityContext, BindMContactUI.class);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(1000);
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.k(activityContext, arrayList.toArray(), "com/tencent/mm/app/WorkerUICallbackImpl", "startBindMcontactWizard", "(Landroid/content/Context;Landroid/content/Intent;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v, com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 != 1000) {
            return;
        }
        boolean zC = ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.c();
        m2.j(f75497e, "mmOnActivityResult: " + zC, null);
        finishProcess(new JsApiStartBindPhone$BindPhoneResult(0, zC ? 1 : 0));
    }
}
