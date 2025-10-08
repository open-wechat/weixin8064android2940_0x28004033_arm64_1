package ms3;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import bv3.b0;
import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import iw1.d0;
import iw1.e0;
import org.json.JSONObject;
import ph5.c1;

/* loaded from: classes4.dex */
public final class f implements ls3.h {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f306512a = {"weixin.qq.com", "wxs.qq.com", "h5.gdt.qq.com", "xj.gdt.qq.com", "test-xj.gdt.qq.com", "bricks.e.qq.com", "test.bricks.e.qq.com"};

    @Override // ls3.h
    public void a(ls3.d jsApiContext, JSONObject data) {
        boolean z16;
        String host;
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiGetDeviceInfo");
        kotlin.jvm.internal.o.g(jsApiContext, "jsApiContext");
        kotlin.jvm.internal.o.g(data, "data");
        Context contextC = jsApiContext.c();
        if (contextC == null) {
            contextC = a3.f181960a;
        }
        SnsMethodCalculate.markStartTimeMs("getUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormJsApiContext");
        SnsMethodCalculate.markEndTimeMs("getUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormJsApiContext");
        SnsMethodCalculate.markStartTimeMs("getUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormJsApiContext");
        SnsMethodCalculate.markEndTimeMs("getUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormJsApiContext");
        SnsMethodCalculate.markStartTimeMs("checkDeviceInfoUrlPermission", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiGetDeviceInfo");
        if (((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_ad_landing_page_form_device_id, 1) != 0) {
            String str = jsApiContext.f300271d;
            if (!TextUtils.isEmpty(str) && (host = Uri.parse(str).getHost()) != null) {
                String[] strArr = f306512a;
                if (b0.g(strArr)) {
                    for (int i16 = 0; i16 < 7; i16++) {
                        if (wk5.n0.y(host, strArr[i16], false)) {
                            SnsMethodCalculate.markEndTimeMs("checkDeviceInfoUrlPermission", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiGetDeviceInfo");
                            z16 = true;
                            break;
                        }
                    }
                }
            }
            SnsMethodCalculate.markEndTimeMs("checkDeviceInfoUrlPermission", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiGetDeviceInfo");
            z16 = false;
        } else {
            SnsMethodCalculate.markEndTimeMs("checkDeviceInfoUrlPermission", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiGetDeviceInfo");
            z16 = false;
        }
        if (!z16) {
            jsApiContext.a("url permission denied", c1.k(new oh5.l("ret", -2), new oh5.l(TPDownloadProxyEnum.USER_DEVICE_ID, "")));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiGetDeviceInfo");
            return;
        }
        kotlin.jvm.internal.o.d(contextC);
        SnsMethodCalculate.markStartTimeMs("hasReadPhoneState", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiGetDeviceInfo");
        boolean zH = ((h70.j) n0.c(h70.j.class)) != null ? pp4.u.h(contextC, "android.permission.READ_PHONE_STATE") : false;
        SnsMethodCalculate.markEndTimeMs("hasReadPhoneState", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiGetDeviceInfo");
        if (!zH) {
            jsApiContext.a("system permission denied", c1.k(new oh5.l("ret", -3), new oh5.l(TPDownloadProxyEnum.USER_DEVICE_ID, "")));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiGetDeviceInfo");
            return;
        }
        xq3.b.c();
        if ("".length() == 0) {
            jsApiContext.a("id is empty", c1.k(new oh5.l("ret", -1), new oh5.l(TPDownloadProxyEnum.USER_DEVICE_ID, "")));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiGetDeviceInfo");
        } else {
            char[] cArr = z2.f182641a;
            jsApiContext.a("ok", c1.k(new oh5.l("ret", 0), new oh5.l(TPDownloadProxyEnum.USER_DEVICE_ID, z2.b("".getBytes()))));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiGetDeviceInfo");
        }
    }
}
