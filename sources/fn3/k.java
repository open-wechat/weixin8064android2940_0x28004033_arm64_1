package fn3;

import android.util.Base64;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import com.tenpay.ndk.WxSmCryptoUtil;
import java.util.HashMap;
import org.json.JSONObject;
import zc1.n0;
import zc1.o0;

/* loaded from: classes8.dex */
public final class k {

    /* renamed from: a */
    public final String f232222a;

    /* renamed from: b */
    public final byte[][] f232223b;

    /* renamed from: c */
    public JSONObject f232224c;

    /* renamed from: d */
    public JSONObject f232225d;

    /* renamed from: e */
    public final m f232226e;

    /* renamed from: f */
    public final j f232227f;

    public k(int i16, int i17, String session, byte[] image, int i18, String certPem, String baseRequest, j callback) {
        kotlin.jvm.internal.o.g(session, "session");
        kotlin.jvm.internal.o.g(image, "image");
        kotlin.jvm.internal.o.g(certPem, "certPem");
        kotlin.jvm.internal.o.g(baseRequest, "baseRequest");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f232222a = "MicroMsg.HttpSceneBizScanImage";
        this.f232224c = new JSONObject();
        this.f232225d = new JSONObject();
        this.f232226e = new m(null, new a(null, null, null, null, 0), null);
        byte[][] bArrSm2GenKeyPair = WxSmCryptoUtil.getInstance().sm2GenKeyPair();
        kotlin.jvm.internal.o.f(bArrSm2GenKeyPair, "sm2GenKeyPair(...)");
        this.f232223b = bArrSm2GenKeyPair;
        this.f232227f = callback;
        HashMap map = new HashMap();
        CronetLogic.CronetRequestParams cronetRequestParams = new CronetLogic.CronetRequestParams();
        i iVar = new i(this);
        m2.j("MicroMsg.HttpSceneBizScanImage", "startHttpOcr", null);
        if (2 > bArrSm2GenKeyPair.length || bArrSm2GenKeyPair[0] == null || bArrSm2GenKeyPair[1] == null) {
            m2.e("MicroMsg.HttpSceneBizScanImage", "Sm2GenKeyPair.operate,keyPair is illegal", null);
            ((gn3.a) callback).a(3, CdnLogic.kMediaTypeFavoriteBigFile, "Sm2GenKeyPair.operate,KeyPair is illegal");
            return;
        }
        cronetRequestParams.url = "https://pay.wechatpay.cn/userinformation/wechatregv2/ocrgetbankcardinfo";
        cronetRequestParams.method = "POST";
        cronetRequestParams.taskType = 1;
        map.put("img_data", Base64.encodeToString(WxSmCryptoUtil.getInstance().sm2Encrypt(image, x8.h(certPem)), 2));
        map.put("ocr_type", Integer.valueOf(i16));
        map.put(oa.b.SOURCE, Integer.valueOf(i17));
        map.put("seq_num", Integer.valueOf(i18));
        map.put("session_key", session);
        map.put("client_pub_key", x8.l(bArrSm2GenKeyPair[1]));
        map.put("base_request", new JSONObject(baseRequest));
        String string = new JSONObject(map).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        byte[] bytes = string.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        cronetRequestParams.bodyData = bytes;
        HashMap map2 = new HashMap();
        map2.put("Accept-Encoding", "gzip,compress,br,deflate");
        map2.put("charset", ProtocolPackage.ServerEncoding);
        map2.put("User-Agent", o0.a(a3.f181960a, "", (n0) uc.f.a(n0.class)));
        map2.put("Content-Length", String.valueOf(cronetRequestParams.bodyData.length));
        cronetRequestParams.makeRequestHeader(map2);
        h hVar = new h(cronetRequestParams, iVar);
        g gVar = new g(hVar, System.currentTimeMillis());
        CronetLogic.CronetRequestParams cronetRequestParams2 = hVar.f232220c;
        CronetLogic.CronetHttpsCreateResult cronetHttpsCreateResultStartCronetHttpTask = CronetLogic.startCronetHttpTask(cronetRequestParams2, gVar);
        String str = hVar.f232218a;
        if (cronetHttpsCreateResultStartCronetHttpTask == null) {
            m2.e(str, "Http Request,CornetHttpsCreateResult is null", null);
        } else {
            if (cronetHttpsCreateResultStartCronetHttpTask.createRet != 0) {
                return;
            }
            m2.j(str, "sendCronetRequest prepare to send https request success,requestid:%s,url:%s", cronetHttpsCreateResultStartCronetHttpTask.taskId, cronetRequestParams2.url);
        }
    }
}
