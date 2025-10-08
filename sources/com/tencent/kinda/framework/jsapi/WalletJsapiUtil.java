package com.tencent.kinda.framework.jsapi;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.autogen.events.KindaJSInvokeEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.hi;
import dl.ii;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mq4.l;
import mq4.p;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0010\u0010\u0011J$\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J2\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00042\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000bR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/kinda/framework/jsapi/WalletJsapiUtil;", "", "Lcom/tencent/mm/autogen/events/KindaJSInvokeEvent;", "event", "", "result", "", "closeWindow", "Loh5/f0;", "doCallbackForLiteApp", "liteAppNotifyName", "", "paramLiteapp", "doNotifyLiteApp", "TAG", "Ljava/lang/String;", "<init>", "()V", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes15.dex */
public final class WalletJsapiUtil {
    public static final WalletJsapiUtil INSTANCE = new WalletJsapiUtil();
    private static final String TAG = "MicroMsg.WalletJsapiUtil";

    private WalletJsapiUtil() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doCallbackForLiteApp(KindaJSInvokeEvent kindaJSInvokeEvent, String str, int i16) {
        hi hiVar;
        Runnable runnable;
        ii iiVar;
        Bundle bundle;
        ii iiVar2;
        Bundle bundle2;
        if (kindaJSInvokeEvent != null && (iiVar2 = kindaJSInvokeEvent.f51805h) != null && (bundle2 = iiVar2.f213153a) != null) {
            bundle2.putString("ret", str);
        }
        if (kindaJSInvokeEvent != null && (iiVar = kindaJSInvokeEvent.f51805h) != null && (bundle = iiVar.f213153a) != null) {
            bundle.putInt("closeWindow", i16);
        }
        if (kindaJSInvokeEvent == null || (hiVar = kindaJSInvokeEvent.f51804g) == null || (runnable = hiVar.f213039d) == null) {
            return;
        }
        runnable.run();
    }

    public final void doNotifyLiteApp(final KindaJSInvokeEvent kindaJSInvokeEvent, final String str, Map<String, Object> map) {
        hi hiVar;
        Bundle bundle = null;
        m2.j(TAG, "[doNotifyLiteApp] liteAppNotifyName:" + str, null);
        if ((kindaJSInvokeEvent != null ? kindaJSInvokeEvent.f51804g : null) != null) {
            if (kindaJSInvokeEvent != null && (hiVar = kindaJSInvokeEvent.f51804g) != null) {
                bundle = hiVar.f213037b;
            }
            if (bundle == null) {
                return;
            }
            ((p) n0.c(p.class)).notifyAllLiteAppForPay(str, map);
            ((p) n0.c(p.class)).registerLiteAppModuleEventForPay(str, new l() { // from class: com.tencent.kinda.framework.jsapi.WalletJsapiUtil.doNotifyLiteApp.1
                @Override // mq4.l
                public void onEventResponse(String str2, String str3, Bundle bundle2, int i16) {
                    m2.j(WalletJsapiUtil.TAG, "[doNotifyLiteApp] onEventResponse appId:" + str2 + " , businessEventName: " + str3 + ' ', null);
                    if (!o.b(str, str3)) {
                        m2.e(WalletJsapiUtil.TAG, "businessEventName not match", null);
                        return;
                    }
                    if (kindaJSInvokeEvent.f51805h == null) {
                        m2.e(WalletJsapiUtil.TAG, "event.result == null", null);
                        return;
                    }
                    ((p) n0.c(p.class)).unregisterLiteAppModuleEventForPay(str, i16);
                    ii iiVar = kindaJSInvokeEvent.f51805h;
                    if ((iiVar != null ? iiVar.f213153a : null) == null && iiVar != null) {
                        iiVar.f213153a = new Bundle();
                    }
                    if (bundle2 == null) {
                        m2.e(WalletJsapiUtil.TAG, "[doNotifyLiteApp] data is null, invoke fail!", null);
                        WalletJsapiUtil.INSTANCE.doCallbackForLiteApp(kindaJSInvokeEvent, "fail", 1);
                        return;
                    }
                    int i17 = bundle2.getInt("errCode", -1);
                    boolean z16 = bundle2.getBoolean("notCloseBankPage", false);
                    m2.j(WalletJsapiUtil.TAG, "liteapp callback data, errCode: " + i17 + ", notCloseBankPage: " + z16, null);
                    int i18 = 1 ^ (z16 ? 1 : 0);
                    if (i17 == -1) {
                        WalletJsapiUtil.INSTANCE.doCallbackForLiteApp(kindaJSInvokeEvent, "cancel", i18);
                    } else if (i17 != 0) {
                        WalletJsapiUtil.INSTANCE.doCallbackForLiteApp(kindaJSInvokeEvent, "fail", i18);
                    } else {
                        WalletJsapiUtil.INSTANCE.doCallbackForLiteApp(kindaJSInvokeEvent, "ok", i18);
                    }
                }
            });
        }
    }
}
