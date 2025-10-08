package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileEvent;
import dl.dq;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;

/* loaded from: classes12.dex */
public class c4 implements MethodChannel.Result {

    /* renamed from: a */
    public final /* synthetic */ LiteAppJsApiRecognizeQRCode f135015a;

    public c4(LiteAppJsApiRecognizeQRCode liteAppJsApiRecognizeQRCode) {
        this.f135015a = liteAppJsApiRecognizeQRCode;
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public void error(String str, String str2, Object obj) throws JSONException {
        this.f135015a.f134946e.b(String.format("invoke getImageLocalInfo failed. code: %s, message: %s", str, str2));
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public void notImplemented() throws JSONException {
        this.f135015a.f134946e.b("getImageLocalInfo notImplemented");
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public void success(Object obj) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiRecognizeQRCode", obj.toString(), null);
        boolean z16 = obj instanceof ArrayList;
        LiteAppJsApiRecognizeQRCode liteAppJsApiRecognizeQRCode = this.f135015a;
        if (z16) {
            ArrayList arrayList = (ArrayList) obj;
            if (arrayList.size() == 1) {
                String str = (String) ((HashMap) arrayList.get(0)).get(ConstantsKinda.INTENT_LITEAPP_PATH);
                RecogQBarOfImageFileEvent recogQBarOfImageFileEvent = new RecogQBarOfImageFileEvent();
                liteAppJsApiRecognizeQRCode.f134987g.alive();
                liteAppJsApiRecognizeQRCode.f134988h.alive();
                long jNanoTime = System.nanoTime();
                dq dqVar = recogQBarOfImageFileEvent.f52008g;
                dqVar.f212627a = jNanoTime;
                dqVar.f212628b = str;
                recogQBarOfImageFileEvent.e();
                return;
            }
        }
        liteAppJsApiRecognizeQRCode.f134946e.b("invoke getImageLocalInfo failed");
    }
}
