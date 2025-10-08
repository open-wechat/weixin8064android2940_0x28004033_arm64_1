package com.tencent.kinda.framework.kindalite;

import android.os.Bundle;
import bv4.n0;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.KJSEvent;
import com.tencent.kinda.gen.VoidCallback;
import com.tencent.mm.plugin.lite.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import i40.g0;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kc.c;
import kc.d;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import mq4.l;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\t\b\u0012\u00a2\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J.\u0010\f\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\nH\u0016R\"\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/PayLiteAppNotify;", "Lmq4/l;", "", "data", "Loh5/f0;", "notifyAllUseCase", "", "appId", "businessEventName", "Landroid/os/Bundle;", "", "callbackId", "onEventResponse", "", "Lcom/tencent/kinda/gen/ITransmitKvData;", "payNotifyMap", "Ljava/util/Map;", "<init>", "()V", "Companion", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class PayLiteAppNotify implements l {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile PayLiteAppNotify INSTANCE = null;
    private static final String PayLiteAppNotifyCallback = "pay.kindaNotify.callback";
    private static final String TAG = "PayLiteAppNotify";
    private static final String WxPayCashierStoreActionJSEventCloseWebView = "jsEventCloseWebView";
    private static final String WxPayCashierStoreActionJSEventEndWithResult = "jsEventEndWithResult";
    private Map<String, ITransmitKvData> payNotifyMap;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\n\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/PayLiteAppNotify$Companion;", "", "()V", "INSTANCE", "Lcom/tencent/kinda/framework/kindalite/PayLiteAppNotify;", "PayLiteAppNotifyCallback", "", "TAG", "WxPayCashierStoreActionJSEventCloseWebView", "WxPayCashierStoreActionJSEventEndWithResult", "getInstance", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final PayLiteAppNotify getInstance() {
            PayLiteAppNotify payLiteAppNotify = PayLiteAppNotify.INSTANCE;
            if (payLiteAppNotify == null) {
                synchronized (this) {
                    payLiteAppNotify = PayLiteAppNotify.INSTANCE;
                    if (payLiteAppNotify == null) {
                        payLiteAppNotify = new PayLiteAppNotify(null);
                        PayLiteAppNotify.INSTANCE = payLiteAppNotify;
                    }
                }
            }
            return payLiteAppNotify;
        }
    }

    public /* synthetic */ PayLiteAppNotify(i iVar) {
        this();
    }

    public final void notifyAllUseCase(Object obj) {
        m2.j(TAG, "start common notifyAllUseCase", null);
        if (!(obj instanceof ITransmitKvData)) {
            m2.e(TAG, "notifyAllUseCase fail data is not ITransmitKvData", null);
            return;
        }
        m2.j(TAG, "start common notifyAllUseCase: %s", ((ITransmitKvData) obj).toJson());
        try {
            JSONObject jSONObject = new JSONObject(((ITransmitKvData) obj).toJson());
            String string = UUID.randomUUID().toString();
            o.f(string, "toString(...)");
            jSONObject.putOpt("notifyCallbackId", string);
            this.payNotifyMap.put(string, obj);
            ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).getClass();
            w.l("pay.kindaNotify", jSONObject);
        } catch (JSONException e16) {
            m2.e(TAG, "notifyAllUseCase json parse error: %s", e16.toString());
        }
    }

    @Override // mq4.l
    public void onEventResponse(String str, String str2, Bundle bundle, int i16) throws JSONException {
        String string = bundle != null ? bundle.getString("notifyCallbackId") : null;
        m2.j(TAG, "notifyAllUseCase onEventResponse: " + str + ' ' + str2 + ' ' + bundle, null);
        if (string != null) {
            if (!(string.length() == 0)) {
                ITransmitKvData iTransmitKvData = this.payNotifyMap.get(string);
                if (iTransmitKvData == null) {
                    m2.e(TAG, "notifyData == null", null);
                    return;
                }
                String string2 = bundle.getString("action");
                if (string2 != null) {
                    if (!(string2.length() == 0)) {
                        KJSEvent jSEvent = iTransmitKvData.getJSEvent("jsEvent");
                        if (x8.D0(string2, WxPayCashierStoreActionJSEventEndWithResult) && jSEvent != null) {
                            String string3 = bundle.getString("result");
                            c cVar = d.f288290a;
                            JSONObject jSONObjectA = cVar.a(bundle.getBundle(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO));
                            HashMap mapC = jSONObjectA != null ? cVar.c(jSONObjectA) : new HashMap();
                            jSEvent.kindaEndWithResult(string3, mapC);
                            m2.j(TAG, "notifyAllUseCase callback kindaEndWithResult: " + string3 + ' ' + mapC, null);
                        }
                        if (!x8.D0(string2, WxPayCashierStoreActionJSEventCloseWebView) || jSEvent == null) {
                            return;
                        }
                        boolean z16 = bundle.getBoolean("animated");
                        jSEvent.kindaCloseWebViewImpl(z16, new VoidCallback() { // from class: com.tencent.kinda.framework.kindalite.PayLiteAppNotify.onEventResponse.1
                            @Override // com.tencent.kinda.gen.VoidCallback
                            public void call() {
                                m2.j(PayLiteAppNotify.TAG, "webView closed", null);
                            }
                        });
                        m2.j(TAG, "notifyAllUseCase callback kindaCloseWebViewImpl: " + z16, null);
                        return;
                    }
                }
                m2.e(TAG, "action == null", null);
                return;
            }
        }
        m2.e(TAG, "notifyCallbackId == null", null);
    }

    private PayLiteAppNotify() {
        this.payNotifyMap = new HashMap();
        pc.d.f326507c.a().b(PayLiteAppNotifyCallback, this);
    }
}
