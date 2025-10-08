package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;

/* loaded from: classes6.dex */
public class ad implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ bd f74291d;

    public ad(bd bdVar) {
        this.f74291d = bdVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        final JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult = (JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult) obj;
        if (jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiShowImageOperateSheet", "processRecognizeQRCodeLogic data null", null);
        } else {
            if (com.tencent.mm.sdk.platformtools.x8.K0(jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult.f74219d)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiShowImageOperateSheet", "processRecognizeQRCodeLogic result nil", null);
                return;
            }
            ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.jsapi.ad$$a
                @Override // java.lang.Runnable
                public final void run() {
                    wc wcVar = this.f74292d.f74291d.f75393g;
                    JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult2 = jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult;
                    wcVar.f78792a = jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult2;
                    com.tencent.mm.ui.widget.dialog.i1 i1Var = wcVar.f78793b;
                    if (i1Var != null && i1Var.i()) {
                        wcVar.d();
                    }
                    int i16 = jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult2.f74221f;
                    String str = jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult2.f74219d;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowImageOperateSheet", "processGetCodeInfo", null);
                    ((v80.z1) ((w80.c2) bv4.n0.c(w80.c2.class))).getClass();
                    if (!com.tencent.mm.plugin.scanner.y0.e(i16, str)) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiShowImageOperateSheet", "processGetCodeInfo is not customCode, return, codeType:" + i16, null);
                        return;
                    }
                    w80.g2 g2Var = wcVar.f78798g;
                    if (g2Var == null) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiShowImageOperateSheet", "processGetCodeInfo sheetItemLogic == null , return", null);
                        return;
                    }
                    String appId = wcVar.f78794c.getAppId();
                    w80.x1 x1Var = new w80.x1(str);
                    x1Var.f389784b = 5;
                    x1Var.f389785c = appId;
                    ((ScanCodeSheetItemLogic) g2Var).i(i16, x1Var);
                }
            });
        }
    }
}
