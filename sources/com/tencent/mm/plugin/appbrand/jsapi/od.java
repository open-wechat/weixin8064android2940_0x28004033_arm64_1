package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.autogen.events.RecogQBarOfImageFileEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileFailedEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.dq;

@ve0.a
/* loaded from: classes6.dex */
final class od implements com.tencent.mm.ipcinvoker.i<JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeParam, JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult> {

    /* renamed from: d */
    public boolean f77593d = false;

    private od() {
    }

    public final void a(final JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeParam jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeParam, final com.tencent.mm.ipcinvoker.r rVar, boolean z16) {
        String str = z16 ? jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeParam.f74218e : jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeParam.f74217d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowImageOperateSheet", "doRecognizeLogic mIsBakPathUsed:%b useBak:%b path:%s", Boolean.valueOf(this.f77593d), Boolean.valueOf(z16), str);
        this.f77593d = z16;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            if (rVar != null) {
                rVar.a(null);
                return;
            }
            return;
        }
        final zc1.e0 e0Var = new zc1.e0();
        final zc1.e0 e0Var2 = new zc1.e0();
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        final String str2 = str;
        IListener<RecogQBarOfImageFileResultEvent> iListener = new IListener<RecogQBarOfImageFileResultEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.appbrand.jsapi.JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognize$1
            {
                this.__eventId = 812146647;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = (RecogQBarOfImageFileResultEvent) iEvent;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowImageOperateSheet", "IPCQRCodeRecognize callback", null);
                if (e0Var.f443487a != null) {
                    ((IListener) e0Var.f443487a).dead();
                }
                if (e0Var2.f443487a != null) {
                    ((IListener) e0Var2.f443487a).dead();
                }
                if (!str2.equals(recogQBarOfImageFileResultEvent.f52010g.f212846a)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiShowImageOperateSheet", "IPCQRCodeRecognize file path no same recognizeFilePath:%s filePath:%s", str2, recogQBarOfImageFileResultEvent.f52010g.f212846a);
                    return false;
                }
                com.tencent.mm.pluginsdk.ui.tools.i6 i6Var = com.tencent.mm.pluginsdk.ui.tools.i6.f181266a;
                String strD = i6Var.d(recogQBarOfImageFileResultEvent);
                int iB = i6Var.b(recogQBarOfImageFileResultEvent);
                int iC = i6Var.c(recogQBarOfImageFileResultEvent);
                com.tencent.mm.ipcinvoker.r rVar2 = rVar;
                if (rVar2 == null) {
                    return false;
                }
                JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult = new JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult();
                jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult.f74219d = strD;
                jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult.f74220e = recogQBarOfImageFileResultEvent.f52010g.f212846a;
                jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult.f74221f = iB;
                jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult.f74222g = iC;
                rVar2.a(jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult);
                return false;
            }
        };
        e0Var.f443487a = iListener;
        IListener<RecogQBarOfImageFileFailedEvent> iListener2 = new IListener<RecogQBarOfImageFileFailedEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.jsapi.JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognize$2
            {
                this.__eventId = 1700407223;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RecogQBarOfImageFileFailedEvent recogQBarOfImageFileFailedEvent = (RecogQBarOfImageFileFailedEvent) iEvent;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowImageOperateSheet", "IPCQRCodeRecognize failed : mIsBakPathUsed:%b", Boolean.valueOf(this.f74216i.f77593d));
                if (e0Var.f443487a != null) {
                    ((IListener) e0Var.f443487a).dead();
                }
                if (e0Var2.f443487a != null) {
                    ((IListener) e0Var2.f443487a).dead();
                }
                if (!str2.equals(recogQBarOfImageFileFailedEvent.f52009g.f212733a)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiShowImageOperateSheet", "IPCQRCodeRecognize failed : file path no same recognizeFilePath:%s filePath:%s", str2, recogQBarOfImageFileFailedEvent.f52009g.f212733a);
                    return false;
                }
                od odVar = this.f74216i;
                if (odVar.f77593d) {
                    return false;
                }
                odVar.a(jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeParam, rVar, true);
                return false;
            }
        };
        e0Var2.f443487a = iListener2;
        iListener.alive();
        iListener2.alive();
        RecogQBarOfImageFileEvent recogQBarOfImageFileEvent = new RecogQBarOfImageFileEvent();
        recogQBarOfImageFileEvent.f52008g.f212627a = System.currentTimeMillis();
        dq dqVar = recogQBarOfImageFileEvent.f52008g;
        dqVar.f212628b = str;
        dqVar.f212630d = wc.f78791j;
        recogQBarOfImageFileEvent.e();
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeParam jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeParam = (JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeParam) obj;
        if (jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeParam == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShowImageOperateSheet", "IPCQRCodeRecognize data null", null);
        } else {
            a(jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeParam, rVar, false);
        }
    }
}
