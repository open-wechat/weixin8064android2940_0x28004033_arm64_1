package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Bundle;
import com.tencent.mm.autogen.events.DealQBarStrEvent;
import com.tencent.mm.autogen.events.NotifyDealQBarStrResultEvent;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import wq4.yb4;

/* loaded from: classes6.dex */
final class JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultTask extends com.tencent.mm.plugin.appbrand.ipc.v {
    private JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultTask() {
    }

    private void d(DealQBarStrEvent dealQBarStrEvent, JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest) {
        yb4 yb4Var = new yb4();
        yb4Var.f415084d = jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest.f74196e;
        yb4Var.f415085e = jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest.f74198g;
        ((v80.d2) ((w80.i2) bv4.n0.c(w80.i2.class))).da(dealQBarStrEvent, 0, yb4Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        if (!(appBrandProxyUIProcessTask$ProcessRequest instanceof JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShowImageOperateSheet", "IPCProcessQRCodeResultTask request instance not valid", null);
            return;
        }
        new IListener<NotifyDealQBarStrResultEvent>(getActivityContext()) { // from class: com.tencent.mm.plugin.appbrand.jsapi.JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultTask.1
            {
                this.__eventId = 1280295539;
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r7) {
                /*
                    r6 = this;
                    com.tencent.mm.autogen.events.NotifyDealQBarStrResultEvent r7 = (com.tencent.mm.autogen.events.NotifyDealQBarStrResultEvent) r7
                    com.tencent.mm.plugin.appbrand.jsapi.JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultTask r0 = com.tencent.mm.plugin.appbrand.jsapi.JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultTask.this
                    com.tencent.mm.ui.MMActivity r1 = com.tencent.mm.plugin.appbrand.jsapi.JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultTask.a(r0)
                    dl.kl r7 = r7.f51885g
                    android.app.Activity r2 = r7.f213422b
                    r3 = 0
                    if (r1 != r2) goto L3b
                    int r1 = r7.f213423c
                    r2 = 0
                    if (r1 == 0) goto L35
                    r4 = 1
                    if (r1 == r4) goto L35
                    r5 = 2
                    if (r1 == r5) goto L35
                    r5 = 3
                    if (r1 == r5) goto L1e
                    goto L3b
                L1e:
                    android.os.Bundle r7 = r7.f213424d
                    if (r7 == 0) goto L2b
                    java.lang.String r1 = "key_scan_qr_code_result"
                    boolean r7 = r7.getBoolean(r1)
                    if (r7 == 0) goto L2b
                    goto L2c
                L2b:
                    r4 = r3
                L2c:
                    if (r4 != 0) goto L3b
                    com.tencent.mm.plugin.appbrand.jsapi.JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultTask.c(r0, r2)
                    r6.dead()
                    goto L3b
                L35:
                    com.tencent.mm.plugin.appbrand.jsapi.JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultTask.b(r0, r2)
                    r6.dead()
                L3b:
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultTask.AnonymousClass1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        }.alive();
        JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest = (JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest) appBrandProxyUIProcessTask$ProcessRequest;
        DealQBarStrEvent dealQBarStrEvent = new DealQBarStrEvent();
        MMActivity activityContext = getActivityContext();
        dl.s3 s3Var = dealQBarStrEvent.f51426g;
        s3Var.f214054b = activityContext;
        s3Var.f214053a = jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest.f74195d.f74219d;
        s3Var.f214055c = jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest.f74195d.f74221f;
        s3Var.f214056d = jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest.f74195d.f74222g;
        s3Var.f214061i = 44;
        s3Var.f214065m = jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest.f74195d.f74220e;
        s3Var.f214067o = true;
        Bundle bundle = new Bundle();
        bundle.putInt("stat_scene", 6);
        bundle.putString("stat_app_id", jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest.f74196e);
        bundle.putString("stat_url", jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest.f74197f);
        bundle.putInt("stat_geta8key_msg_scene", jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest.f74201m);
        bundle.putString("stat_send_msg_user", jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest.f74199h);
        bundle.putString("stat_chat_talker_username", jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest.f74200i);
        bundle.putString("stat_msg_id", jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest.f74202n);
        bundle.putInt("stat_scene", jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest.f74203o);
        bundle.putString("stat_scene_note", jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest.f74204p);
        bundle.putString("weapp_username", jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest.f74205q);
        s3Var.f214064l = bundle;
        d(dealQBarStrEvent, jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest);
        dealQBarStrEvent.e();
    }
}
