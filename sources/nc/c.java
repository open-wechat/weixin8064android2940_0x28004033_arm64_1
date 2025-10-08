package nc;

import android.content.Intent;
import android.util.Base64;
import com.tencent.kinda.framework.module.impl.KindaScanWidgetImpl;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class c implements KindaScanWidgetImpl.ScanWidgetLiteAppCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f309769a;

    public c(a aVar) {
        this.f309769a = aVar;
    }

    @Override // com.tencent.kinda.framework.module.impl.KindaScanWidgetImpl.ScanWidgetLiteAppCallback
    public final void onScanCallback(Intent intent) throws JSONException {
        m2.j("MicroMsg.WXPLiteAppBankCardOcrService", "get scan result and callback", null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("cardNumber", intent.getStringExtra("cardNumber"));
        jSONObject.putOpt("scanResult", intent.getStringExtra("scanResult"));
        byte[] byteArrayExtra = intent.getByteArrayExtra("imageData");
        if (byteArrayExtra != null) {
            jSONObject.putOpt("cardImgData", Base64.encodeToString(byteArrayExtra, 2));
        }
        this.f309769a.onScan(jSONObject);
    }
}
