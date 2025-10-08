package p41;

import android.util.Base64;
import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.qbar.QbarNative$QBarPoint;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public abstract class e0 extends m5 {
    private static final int CTRL_INDEX = 455;
    public static final String NAME = "onCameraScanCode";

    public static void u(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, String str, int i17, String str2, byte[] bArr, QbarNative$QBarPoint qbarNative$QBarPoint) {
        HashMap map = new HashMap();
        map.put("cameraId", Integer.valueOf(i16));
        map.put("type", str);
        map.put("result", str2);
        map.put("codeVersion", Integer.valueOf(i17));
        if (qbarNative$QBarPoint != null) {
            map.put("scanArea", new float[]{qbarNative$QBarPoint.f201847x0 / zc1.z.f(), qbarNative$QBarPoint.f201851y0 / zc1.z.f(), (qbarNative$QBarPoint.f201848x1 - qbarNative$QBarPoint.f201847x0) / zc1.z.f(), (qbarNative$QBarPoint.f201854y3 - qbarNative$QBarPoint.f201851y0) / zc1.z.f()});
        }
        if (bArr != null && bArr.length > 0) {
            String strEncodeToString = Base64.encodeToString(bArr, 2);
            map.put("charSet", ProtocolPackage.ServerEncoding);
            map.put("rawData", strEncodeToString);
        }
        lVar.d(NAME, new JSONObject(map).toString(), null);
    }
}
