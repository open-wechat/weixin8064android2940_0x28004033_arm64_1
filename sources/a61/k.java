package a61;

import android.content.ComponentName;
import android.content.Context;
import android.nfc.NfcAdapter;
import android.nfc.cardemulation.CardEmulation;
import com.tencent.mm.plugin.appbrand.jsapi.nfc.hce.HCEService;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public abstract class k {

    /* renamed from: a */
    public i f1394a;

    public static /* synthetic */ JSONObject e(k kVar, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: makeSuccJson");
        }
        if ((i16 & 1) != 0) {
            str = "ok";
        }
        return kVar.d(str);
    }

    public final List a(Context mContext, z51.a mCallback) {
        List<String> aidsForService;
        kotlin.jvm.internal.o.g(mContext, "mContext");
        kotlin.jvm.internal.o.g(mCallback, "mCallback");
        NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(mContext);
        if (defaultAdapter != null) {
            CardEmulation cardEmulation = CardEmulation.getInstance(defaultAdapter);
            return (cardEmulation == null || (aidsForService = cardEmulation.getAidsForService(new ComponentName(mContext, (Class<?>) HCEService.class), "payment")) == null) ? new ArrayList() : aidsForService;
        }
        m2.e("HceApiBaseService", "NfcAdapter is null when register aids", null);
        mCallback.b(b("NfcAdapter is null when register aids"));
        return new ArrayList();
    }

    public final JSONObject b(String errMsg) throws JSONException {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errCode", -1);
        jSONObject.put("errMsg", errMsg);
        return jSONObject;
    }

    public final JSONObject c(int i16, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errCode", i16);
        jSONObject.put("errMsg", str);
        return jSONObject;
    }

    public final JSONObject d(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errCode", (Object) 0);
        jSONObject.put("errMsg", str);
        return jSONObject;
    }
}
